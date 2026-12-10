package com.example.proyectov2.ui.componentes

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectov2.R
import com.example.proyectov2.camara.FotoGuardada
import com.example.proyectov2.model.Estados
import com.example.proyectov2.navegacion.Rutas
import com.example.proyectov2.ui.theme.AmarilloFondo
import com.example.proyectov2.ui.theme.AmarilloTexto
import com.example.proyectov2.ui.theme.AzulPetroleo
import com.example.proyectov2.ui.theme.Blanco
import com.example.proyectov2.ui.theme.BordeGris
import com.example.proyectov2.ui.theme.RojoFondo
import com.example.proyectov2.ui.theme.RojoTexto
import com.example.proyectov2.ui.theme.TextoPrincipal
import com.example.proyectov2.ui.theme.TextoSecundario
import com.example.proyectov2.ui.theme.VerdeAzulado
import com.example.proyectov2.ui.theme.VerdeClaro
import com.example.proyectov2.ui.theme.VerdeFondo
import com.example.proyectov2.ui.theme.VerdeTexto

@Composable
fun Encabezado(subtitulo: String, titulo: String, onVolver: (() -> Unit)? = null) {
    val formaInferior = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 6.dp, shape = formaInferior)
            .background(Brush.horizontalGradient(listOf(AzulPetroleo, VerdeAzulado)))
            .statusBarsPadding()
            .padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 20.dp)
    ) {
        Text(text = subtitulo, color = Blanco.copy(alpha = 0.8f), fontSize = 12.sp, letterSpacing = 0.5.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (onVolver != null) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Blanco.copy(alpha = 0.18f))
                        .clickable { onVolver() }
                ) {
                    Text(text = "‹", color = Blanco, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
            }
            Text(text = titulo, color = Blanco, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun CampoFormulario(
    etiqueta: String,
    valor: String,
    onValorCambia: (String) -> Unit,
    error: String?,
    modifier: Modifier = Modifier,
    esContrasena: Boolean = false,
    tipoTeclado: KeyboardType = KeyboardType.Text,
    habilitado: Boolean = true
) {
    Column(modifier = modifier.padding(bottom = 12.dp)) {
        Text(text = etiqueta, color = TextoSecundario, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = valor,
            onValueChange = onValorCambia,
            singleLine = true,
            enabled = habilitado,
            isError = error != null,
            shape = RoundedCornerShape(12.dp),
            visualTransformation = if (esContrasena) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(
                keyboardType = if (esContrasena) KeyboardType.Password else tipoTeclado
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Blanco,
                unfocusedContainerColor = Blanco,
                disabledContainerColor = Blanco,
                unfocusedBorderColor = BordeGris,
                focusedBorderColor = VerdeAzulado,
                disabledTextColor = TextoPrincipal
            ),
            modifier = Modifier.fillMaxWidth()
        )
        AnimatedVisibility(
            visible = error != null,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Text(
                text = error ?: "",
                color = RojoTexto,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun BotonPrincipal(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    habilitado: Boolean = true
) {
    val fuenteInteraccion = remember { MutableInteractionSource() }
    val presionado by fuenteInteraccion.collectIsPressedAsState()
    val escala by animateFloatAsState(
        targetValue = if (presionado) 0.97f else 1f,
        label = "escalaBoton"
    )
    Button(
        onClick = onClick,
        enabled = habilitado,
        interactionSource = fuenteInteraccion,
        shape = RoundedCornerShape(14.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp, pressedElevation = 1.dp),
        colors = ButtonDefaults.buttonColors(containerColor = VerdeAzulado),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .graphicsLayer {
                scaleX = escala
                scaleY = escala
            }
    ) {
        Text(text = texto, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
fun BotonSecundario(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    habilitado: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = habilitado,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.5.dp, if (habilitado) VerdeAzulado else BordeGris),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = VerdeAzulado, containerColor = Blanco),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Text(text = texto, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
fun SelectorRol(rolSeleccionado: String, onRolCambia: (String) -> Unit, roles: List<String>) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        roles.forEach { rol ->
            val estaSeleccionado = rol == rolSeleccionado
            val colorFondo by animateColorAsState(
                targetValue = if (estaSeleccionado) VerdeAzulado else Blanco,
                label = "colorFondoRol"
            )
            val colorTexto by animateColorAsState(
                targetValue = if (estaSeleccionado) Blanco else VerdeAzulado,
                label = "colorTextoRol"
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(colorFondo)
                    .border(1.dp, VerdeAzulado, RoundedCornerShape(12.dp))
                    .clickable { onRolCambia(rol) }
            ) {
                Text(text = rol, color = colorTexto, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun EtiquetaEstado(estado: String) {
    val (colorFondoDestino, colorTextoDestino) = when (estado) {
        Estados.APROBADO, Estados.VALIDADO -> VerdeFondo to VerdeTexto
        Estados.OBSERVADO -> RojoFondo to RojoTexto
        else -> AmarilloFondo to AmarilloTexto
    }
    val colorFondo by animateColorAsState(colorFondoDestino, label = "colorFondoEstado")
    val colorTexto by animateColorAsState(colorTextoDestino, label = "colorTextoEstado")

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(colorFondo)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(colorTexto)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = estado,
            color = colorTexto,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun Tarjeta(modifier: Modifier = Modifier, contenido: @Composable ColumnScope.() -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Blanco,
        shadowElevation = 3.dp,
        border = BorderStroke(1.dp, BordeGris.copy(alpha = 0.6f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), content = contenido)
    }
}

@Composable
fun AvatarUsuario(nombre: String, fotoUri: String?, tamano: Dp, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(tamano)
            .shadow(4.dp, CircleShape)
            .clip(CircleShape)
            .background(Brush.linearGradient(listOf(VerdeAzulado, VerdeClaro)))
    ) {
        Text(
            text = obtenerIniciales(nombre),
            color = Blanco,
            fontSize = (tamano.value / 3).sp,
            fontWeight = FontWeight.Bold
        )
        if (fotoUri != null) {
            FotoGuardada(
                fotoUri = fotoUri,
                descripcion = "Foto de perfil",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

fun obtenerIniciales(nombre: String): String {
    return nombre.trim()
        .split(" ")
        .filter { palabra -> palabra.isNotBlank() }
        .take(2)
        .joinToString("") { palabra -> palabra.first().uppercase() }
}

@Composable
fun BarraInferior(rutaActual: String?, onNavegar: (String) -> Unit) {
    val pestanas = listOf(
        Rutas.LEVANTAMIENTOS to "Levantamientos",
        Rutas.PERFIL to "Perfil",
        Rutas.ACERCA_DE to "Acerca de"
    )

    Surface(
        color = Blanco,
        shadowElevation = 12.dp,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            pestanas.forEach { (ruta, titulo) ->
                val estaSeleccionada = ruta == rutaActual
                val colorTexto by animateColorAsState(
                    targetValue = if (estaSeleccionada) VerdeAzulado else TextoSecundario,
                    label = "colorPestana"
                )
                val anchoIndicador by animateDpAsState(
                    targetValue = if (estaSeleccionada) 32.dp else 0.dp,
                    label = "indicadorPestana"
                )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavegar(ruta) }
                        .padding(bottom = 14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .height(4.dp)
                            .width(anchoIndicador)
                            .clip(RoundedCornerShape(bottomStart = 4.dp, bottomEnd = 4.dp))
                            .background(VerdeAzulado)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = titulo,
                        color = colorTexto,
                        fontSize = 13.sp,
                        fontWeight = if (estaSeleccionada) FontWeight.Bold else FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

/** Pantalla vacía amigable: logo atenuado, título y mensaje de ayuda. */
@Composable
fun EstadoVacio(titulo: String, mensaje: String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(88.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(AzulPetroleo, VerdeAzulado)))
        ) {
            Image(
                painter = painterResource(R.drawable.ic_rack),
                contentDescription = null,
                modifier = Modifier.size(52.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = titulo, color = TextoPrincipal, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = mensaje, color = TextoSecundario, fontSize = 13.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun TextoInformativo(texto: String, color: Color = TextoSecundario) {
    Text(
        text = texto,
        color = color,
        fontSize = 12.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}
