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
import org.jxmapviewer.viewer.DefaultTileFactory
import org.jxmapviewer.viewer.GeoPosition
import java.io.File

@Composable
fun CarteCapIroise(
    modifier: Modifier = Modifier,
    latitude: Double = 48.3904,
    longitude: Double = -4.4861,
    zoom: Int = 7
) {
    val mapViewer = remember {
        // Obligatoire pour qu'OpenStreetMap accepte de livrer les tuiles (évite HTTP 403)
        System.setProperty("http.agent", "CapIroiseDesktop/1.0 (https://capiroise.example.org)")

        JXMapViewer().apply {
            val info = OSMTileFactoryInfo("OpenStreetMap", "https://tile.openstreetmap.org")
            val tileFactory = DefaultTileFactory(info).apply {
                setThreadPoolSize(4)
                val cacheDir = File(System.getProperty("java.io.tmpdir"), "jxmapviewer2_cache_v2")
                setLocalCache(FileBasedLocalCache(cacheDir, false))
            }
            this.tileFactory = tileFactory

            addressLocation = GeoPosition(latitude, longitude)
            this.zoom = zoom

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
            viewer.addressLocation = GeoPosition(latitude, longitude)
            viewer.zoom = zoom
        }
    )
}