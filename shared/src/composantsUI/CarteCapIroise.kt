package composantsUI

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.awt.SwingPanel
import org.jxmapviewer.JXMapViewer
import org.jxmapviewer.OSMTileFactoryInfo
import org.jxmapviewer.cache.FileBasedLocalCache
import org.jxmapviewer.input.PanMouseInputListener
import org.jxmapviewer.input.ZoomMouseWheelListenerCursor
import org.jxmapviewer.painter.CompoundPainter
import org.jxmapviewer.painter.Painter
import org.jxmapviewer.viewer.DefaultTileFactory
import org.jxmapviewer.viewer.DefaultWaypoint
import org.jxmapviewer.viewer.GeoPosition
import org.jxmapviewer.viewer.WaypointPainter
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.io.File

@Composable
fun CarteCapIroise(
    listeParcours: List<Parcours> = emptyList(),
    parcoursSelectionne: Parcours? = null,
    modifier: Modifier = Modifier
) {
    // On lit explicitement parcoursSelectionne ici pour garantir la recomposition de SwingPanel
    val nomActif = parcoursSelectionne?.nom

    val mapViewer = remember {
        System.setProperty("http.agent", "CapIroiseDesktop/1.0 (https://capiroise.example.org)")

        JXMapViewer().apply {
            val info = OSMTileFactoryInfo("OpenStreetMap", "https://tile.openstreetmap.org")
            val tileFactory = DefaultTileFactory(info).apply {
                setThreadPoolSize(4)
                val cacheDir = File(System.getProperty("java.io.tmpdir"), "jxmapviewer2_cache_v2")
                setLocalCache(FileBasedLocalCache(cacheDir, false))
            }
            this.tileFactory = tileFactory

            zoom = 8
            centerPosition = GeoPosition(48.35, -4.60)

            val panListener = PanMouseInputListener(this)
            addMouseListener(panListener)
            addMouseMotionListener(panListener)
            addMouseWheelListener(ZoomMouseWheelListenerCursor(this))
        }
    }

    SwingPanel(
        factory = { mapViewer },
        modifier = modifier.fillMaxSize(),
        update = { viewer ->
            val painters = mutableListOf<Painter<JXMapViewer>>()

            // 1. Tracé de l'itinéraire sélectionné
            if (parcoursSelectionne != null && parcoursSelectionne.pointsTrace.size >= 2) {
                val geoPoints = parcoursSelectionne.pointsTrace.map { (lat, lon) ->
                    GeoPosition(lat, lon)
                }

                val routePainter = Painter<JXMapViewer> { g: Graphics2D, map: JXMapViewer, _, _ ->
                    val g2d = g.create() as Graphics2D
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)

                    val viewport = map.viewportBounds
                    g2d.color = Color(0x00, 0x66, 0x99) // Bleu Iroise
                    g2d.stroke = BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)

                    for (i in 0 until geoPoints.size - 1) {
                        val p1 = map.tileFactory.geoToPixel(geoPoints[i], map.zoom)
                        val p2 = map.tileFactory.geoToPixel(geoPoints[i + 1], map.zoom)
                        g2d.drawLine(
                            (p1.x - viewport.x).toInt(),
                            (p1.y - viewport.y).toInt(),
                            (p2.x - viewport.x).toInt(),
                            (p2.y - viewport.y).toInt()
                        )
                    }
                    g2d.dispose()
                }
                painters.add(routePainter)
            }

            // 2. Marqueurs (départ + arrivée du parcours sélectionné, ou départs de tous les parcours)
            val waypoints = if (parcoursSelectionne != null && parcoursSelectionne.pointsTrace.isNotEmpty()) {
                val debut = parcoursSelectionne.pointsTrace.first()
                val fin = parcoursSelectionne.pointsTrace.last()
                setOf(
                    DefaultWaypoint(GeoPosition(debut.first, debut.second)),
                    DefaultWaypoint(GeoPosition(fin.first, fin.second))
                )
            } else {
                listeParcours.mapNotNull { parcours ->
                    parcours.pointsTrace.firstOrNull()?.let { (lat, lon) ->
                        DefaultWaypoint(GeoPosition(lat, lon))
                    }
                }.toSet()
            }

            val waypointPainter = WaypointPainter<DefaultWaypoint>().apply {
                setWaypoints(waypoints)
            }
            painters.add(waypointPainter)

            viewer.overlayPainter = CompoundPainter(painters)

            // 3. Centrage et zoom
            if (parcoursSelectionne != null && parcoursSelectionne.pointsTrace.isNotEmpty()) {
                val points = parcoursSelectionne.pointsTrace
                val latMoyenne = points.map { it.first }.average()
                val lonMoyenne = points.map { it.second }.average()
                viewer.zoom = 6
                viewer.centerPosition = GeoPosition(latMoyenne, lonMoyenne)
            } else {
                viewer.zoom = 8
                viewer.centerPosition = GeoPosition(48.35, -4.60)
            }

            viewer.revalidate()
            viewer.repaint()
        }
    )
}