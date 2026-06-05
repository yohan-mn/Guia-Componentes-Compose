package com.example.componentes

//  IMPORTACIONES
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview


//  1. Componente Text
@Preview(showSystemUi = true)
@Composable
fun MiTexto() {
    Text(text = "Hola EPIS - UNAP")
}


//  2. Componente TextField
@Preview(showSystemUi = true)
@Composable
fun MiTextField() {
    var texto by remember { mutableStateOf("") }
    TextField(
        value = texto,
        onValueChange = { texto = it }
    )
}


//  3. Componente OutlinedTextField
@Preview(showSystemUi = true)
@Composable
fun MiOutlinedTextField() {
    var texto by remember { mutableStateOf("") }
    OutlinedTextField(
        value = texto,
        onValueChange = { texto = it }
    )
}


//  4. Componente Button
@Preview(showSystemUi = true)
@Composable
fun MiButton() {
    Button(onClick = {}) {
        Text("Aceptar")
    }
}


//  5. Componente OutlinedButton
@Preview(showSystemUi = true)
@Composable
fun MiOutlinedButton() {
    OutlinedButton(onClick = {}) {
        Text("Cancelar")
    }
}


//  6. Componente TextButton
@Preview(showSystemUi = true)
@Composable
fun MiTextButton() {
    TextButton(onClick = {}) {
        Text("Ver más")
    }
}


//  7. Componente Image
@Preview(showSystemUi = true)
@Composable
fun MiImagen() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "Imagen"
    )
}


//  8. Componente Icon
@Preview(showSystemUi = true)
@Composable
fun MiIcono() {
    Icon(
        imageVector = Icons.Default.Home,
        contentDescription = "Inicio"
    )
}


//  9. Componente ProgressBar (indeterminado)
@Preview(showSystemUi = true)
@Composable
fun MiProgressBar() {
    LinearProgressIndicator()
}


//  10. Componente ProgressBar Avanzado (determinado)
@Preview(showSystemUi = true)
@Composable
fun MiProgressBarAvanzado() {
    LinearProgressIndicator(
        progress = { 0.5f }
    )
}


//  11. Componente Switch
@Preview(showSystemUi = true)
@Composable
fun MiSwitch() {
    var estado by remember { mutableStateOf(false) }
    Switch(
        checked = estado,
        onCheckedChange = { estado = it }
    )
}


//  12. Componente CheckBox
@Preview(showSystemUi = true)
@Composable
fun MiCheckBox() {
    var marcado by remember { mutableStateOf(false) }
    Checkbox(
        checked = marcado,
        onCheckedChange = { marcado = it }
    )
}


//  13. Componente CheckBox con texto
@Preview(showSystemUi = true)
@Composable
fun MiCheckBoxTexto() {
    var marcado by remember { mutableStateOf(false) }
    Row {
        Checkbox(
            checked = marcado,
            onCheckedChange = { marcado = it }
        )
        Text("Acepto")
    }
}


//  14. Componente Card
@Preview(showSystemUi = true)
@Composable
fun MiCard() {
    Card {
        Text("Contenido")
    }
}


//  15. Componente Surface
@Preview(showSystemUi = true)
@Composable
fun MiSurface() {
    Surface {
        Text("Hola")
    }
}


//  16. Componente BadgeBox
@Preview(showSystemUi = true)
@Composable
fun MiBadgeBox() {
    BadgedBox(
        badge = { Badge { Text("3") } }
    ) {
        Text("Mensajes")
    }
}


//  17. Componente Divider
@Preview(showSystemUi = true)
@Composable
fun MiDivider() {
    HorizontalDivider()
}


//  18. Componente DropdownMenu
@Preview(showSystemUi = true)
@Composable
fun MiDropdownMenu() {
    DropdownMenu(
        expanded = true,
        onDismissRequest = {}
    ) {
        DropdownMenuItem(
            text = { Text("Opción 1") },
            onClick = {}
        )
    }
}


//  19. Componente Slider
@Preview(showSystemUi = true)
@Composable
fun MiSlider() {
    var valor by remember { mutableStateOf(0f) }
    Slider(
        value = valor,
        onValueChange = { valor = it }
    )
}


//  20. Componente Section Slider (con pasos)
@Preview(showSystemUi = true)
@Composable
fun MiSectionSlider() {
    var valor by remember { mutableStateOf(0f) }
    Slider(
        value = valor,
        onValueChange = { valor = it },
        valueRange = 0f..10f,
        steps = 9
    )
}


//  21. Componente AlertDialog
@Preview(showSystemUi = true)
@Composable
fun MiAlertDialog() {
    AlertDialog(
        onDismissRequest = {},
        confirmButton = {
            TextButton(onClick = {}) {
                Text("Aceptar")
            }
        },
        text = {
            Text("Hola")
        }
    )
}


//  22. Componente Scaffold
@Preview(showSystemUi = true)
@Composable
fun MiScaffold() {
    Scaffold { padding ->
        Text("Contenido")
    }
}


//  23. Componente TopAppBar
@Preview(showSystemUi = true)
@Composable
fun MiTopAppBar() {
    TopAppBar(
        title = {
            Text("Inicio")
        }
    )
}


//  24. Componente SnackBar
@Preview(showSystemUi = true)
@Composable
fun MiSnackBar() {
    Snackbar {
        Text("Guardado correctamente")
    }
}


//  25. Componente BottomBar
@Preview(showSystemUi = true)
@Composable
fun MiBottomBar() {
    BottomAppBar {
        Text("Menú")
    }
}


//  26. Componente FloatingActionButton
@Preview(showSystemUi = true)
@Composable
fun MiFloatingActionButton() {
    FloatingActionButton(
        onClick = {}
    ) {
        Text("+")
    }
}


//  27. Componente ModalDrawer
@Preview(showSystemUi = true)
@Composable
fun MiModalDrawer() {
    ModalNavigationDrawer(
        drawerContent = {
            Text("Menú")
        }
    ) {
        Text("Contenido")
    }
}