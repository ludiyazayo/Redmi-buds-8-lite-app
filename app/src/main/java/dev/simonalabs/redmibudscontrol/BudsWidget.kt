package dev.simonalabs.redmibudscontrol

import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.*
import androidx.glance.appwidget.*
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class BudsWidget : GlanceAppWidget() {
    @Composable
    override fun Content() {
        Column(
            modifier = GlanceModifier.fillMaxSize().background(ColorProvider(Color.rgb(32, 33, 36)))
                .cornerRadius(20.dp).padding(14.dp),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            Text("REDMI BUDS", style = TextStyle(color = ColorProvider(Color.WHITE)))
            Text("Buds 8 Lite • Not connected", style = TextStyle(color = ColorProvider(Color.LTGRAY)))
            Spacer(GlanceModifier.height(8.dp))
            Row {
                Text("ANC", modifier = GlanceModifier.defaultWeight().background(ColorProvider(Color.rgb(60, 90, 75)))
                    .cornerRadius(12.dp).padding(8.dp), style = TextStyle(color = ColorProvider(Color.WHITE)))
                Spacer(GlanceModifier.width(6.dp))
                Text("OPEN APP", modifier = GlanceModifier.defaultWeight().background(ColorProvider(Color.rgb(65, 65, 75)))
                    .cornerRadius(12.dp).padding(8.dp), style = TextStyle(color = ColorProvider(Color.WHITE)))
            }
        }
    }
}
