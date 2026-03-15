import androidx.compose.material.MaterialTheme
import androidx.compose.material.Button
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.calculator.FuelCalculator
import com.example.calculator.FuelComposition
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Fuel Calculator"
    ) {
        MaterialTheme {
            FuelCalculatorApp()
        }
    }
}

@Composable
fun FuelCalculatorApp() {

    var h by remember { mutableStateOf("") }
    var c by remember { mutableStateOf("") }
    var s by remember { mutableStateOf("") }
    var n by remember { mutableStateOf("") }
    var o by remember { mutableStateOf("") }
    var w by remember { mutableStateOf("") }
    var a by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    val calculator = FuelCalculator()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Fuel Calculator", style = MaterialTheme.typography.h5)

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(h, { h = it }, label = { Text("H") })
        OutlinedTextField(c, { c = it }, label = { Text("C") })
        OutlinedTextField(s, { s = it }, label = { Text("S") })
        OutlinedTextField(n, { n = it }, label = { Text("N") })
        OutlinedTextField(o, { o = it }, label = { Text("O") })
        OutlinedTextField(w, { w = it }, label = { Text("W") })
        OutlinedTextField(a, { a = it }, label = { Text("A") })

        Spacer(Modifier.height(20.dp))

        Button(onClick = {

            val H = h.toDoubleOrNull() ?: 0.0
            val C = c.toDoubleOrNull() ?: 0.0
            val S = s.toDoubleOrNull() ?: 0.0
            val N = n.toDoubleOrNull() ?: 0.0
            val O = o.toDoubleOrNull() ?: 0.0
            val W = w.toDoubleOrNull() ?: 0.0
            val A = a.toDoubleOrNull() ?: 0.0

            val comp = FuelComposition(H, C, S, N, O, W, A)

            val qr = calculator.calcQWorking(comp)
            val qd = calculator.calcQDry(qr, W)
            val qdaf = calculator.calcQCombustible(qr, W, A)

            result =
                "Q (working) = %.3f MJ/kg\nQ (dry) = %.3f MJ/kg\nQ (combustible) = %.3f MJ/kg"
                    .format(qr, qd, qdaf)

        }) {
            Text("Calculate")
        }

        Spacer(Modifier.height(20.dp))

        Text(result)
    }
}