package udg.cuvalles.navegaciondemo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AzulOscuro = Color(0xFF1E3A5F)
private val AzulPrincipal = Color(0xFF3674B5)
private val AzulClaro = Color(0xFFDCEBFA)
private val GrisFondo = Color(0xFFEFF3F8)
private val GrisTexto = Color(0xFF64748B)
private val Blanco = Color(0xFFFFFFFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(
    onContinuar: (String, String) -> Unit
) {

    var nombre by rememberSaveable {
        mutableStateOf("")
    }

    var carrera by rememberSaveable {
        mutableStateOf("")
    }

    Scaffold(
        containerColor = GrisFondo,
        topBar = {
            TopAppBar(
                title = {
                    Text("Registro escolar")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulOscuro,
                    titleContentColor = Blanco
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Bienvenido",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = AzulOscuro
            )

            Text(
                text = "Ingresa tus datos para continuar",
                fontSize = 16.sp,
                color = GrisTexto
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Blanco
                ),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = carrera,
                        onValueChange = { carrera = it },
                        label = { Text("Carrera") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            onContinuar(
                                nombre.trim(),
                                carrera.trim()
                            )
                        },
                        enabled = nombre.isNotBlank() &&
                                carrera.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AzulPrincipal
                        )
                    ) {

                        Text(
                            text = "Continuar",
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDatos(
    nombre: String,
    carrera: String,
    onRegresar: () -> Unit,
    onConfirmar: () -> Unit
) {

    Scaffold(
        containerColor = GrisFondo,
        topBar = {
            TopAppBar(
                title = {
                    Text("Datos del estudiante")
                },
                navigationIcon = {
                    TextButton(onClick = onRegresar) {
                        Text(
                            text = "←",
                            fontSize = 25.sp,
                            color = Blanco
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulOscuro,
                    titleContentColor = Blanco
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Datos recibidos",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = AzulOscuro
            )

            Text(
                text = "Verifica que tu información sea correcta",
                fontSize = 15.sp,
                color = GrisTexto
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Blanco
                ),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Nombre del estudiante",
                        color = GrisTexto,
                        fontSize = 14.sp
                    )

                    Text(
                        text = nombre,
                        color = AzulOscuro,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider(color = AzulClaro)

                    Text(
                        text = "Carrera",
                        color = GrisTexto,
                        fontSize = 14.sp
                    )

                    Text(
                        text = carrera,
                        color = AzulOscuro,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Button(
                onClick = onConfirmar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AzulPrincipal
                )
            ) {

                Text(
                    text = "Confirmar",
                    fontSize = 16.sp
                )
            }

            OutlinedButton(
                onClick = onRegresar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {

                Text(
                    text = "Regresar",
                    color = AzulPrincipal,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaConfirmacion(
    nombre: String,
    onInicio: () -> Unit
) {

    Scaffold(
        containerColor = GrisFondo,
        topBar = {
            TopAppBar(
                title = {
                    Text("Confirmación")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulOscuro,
                    titleContentColor = Blanco
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Blanco
                ),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = AzulClaro
                    ) {

                        Text(
                            text = "✓",
                            fontSize = 45.sp,
                            color = AzulPrincipal,
                            modifier = Modifier.padding(20.dp)
                        )
                    }

                    Text(
                        text = "¡Registro exitoso!",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = AzulOscuro,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "$nombre, tus datos han sido recibidos correctamente.",
                        fontSize = 16.sp,
                        color = GrisTexto,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Button(
                onClick = onInicio,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AzulPrincipal
                )
            ) {

                Text(
                    text = "Volver al inicio",
                    fontSize = 16.sp
                )
            }
        }
    }
}