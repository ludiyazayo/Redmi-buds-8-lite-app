package dev.simonalabs.redmibudscontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("REDMI BUDS", style = MaterialTheme.typography.headlineMedium)
                        Text("CONTROL CENTER • v0.1.0")
                        Card(shape = RoundedCornerShape(24.dp)) {
                            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Redmi Buds 8 Lite", style = MaterialTheme.typography.titleLarge)
                                Text("Not connected", color = MaterialTheme.colorScheme.secondary)
                                Text("Bluetooth integration is being implemented.")
                            }
                        }
                        Text("Noise control", style = MaterialTheme.typography.titleMedium)
                        Text("OFF • ANC • TRANSPARENCY")
                        Text("Gesture editor", style = MaterialTheme.typography.titleMedium)
                        Text("Left and right earbud mappings will appear here after protocol discovery.")
                        Spacer(Modifier.weight(1f))
                        Text("Developer preview. Device controls are not active yet.", style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}
