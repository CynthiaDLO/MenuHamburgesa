package com.example.practica2

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ContentValues.TAG
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.provider.ContactsContract
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.practica2.ui.theme.Practica2Theme
import java.util.Locale

val FondoSuperior = Color(0xFF0F172A)
val FondoMedio = Color(0xFF1E293B)
val FondoClaro = Color(0xFFE2E8F0)
val AzulPrincipal = Color(0xFF2563EB)
val Celeste = Color(0xFF38BDF8)
val Verde = Color(0xFF22C55E)
val Amarillo = Color(0xFFF59E0B)
val Blanco = Color.White
val GrisTexto = Color(0xFFCBD5E1)
val TarjetaOscura = Color(0xFF1E293B)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Log.d(TAG, "onCreate ejecutado")
        Toast.makeText(this, "onCreate ejecutado", Toast.LENGTH_SHORT).show()

        setContent {
            Practica2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = FondoSuperior
                ) {
                    PantallaPrincipalOriginal()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart ejecutado")
        Toast.makeText(this, "onStart ejecutado", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume ejecutado")
        Toast.makeText(this, "onResume ejecutado", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause ejecutado")
        Toast.makeText(this, "onPause ejecutado", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop ejecutado")
        Toast.makeText(this, "onStop ejecutado", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy ejecutado")
        Toast.makeText(this, "onDestroy ejecutado", Toast.LENGTH_SHORT).show()
    }
}

private fun setAppLocale(context: Context, languageCode: String) {
    val locale = Locale(languageCode)
    Locale.setDefault(locale)
    val config = Configuration(context.resources.configuration)
    config.setLocale(locale)
    context.resources.updateConfiguration(config, context.resources.displayMetrics)
}

private fun Correo(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:franklindroosevelt@altostrat.com")
        putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.email_subject))
        putExtra(Intent.EXTRA_TEXT, context.getString(R.string.email_body))
    }

    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            context,
            context.getString(R.string.toast_no_email_app),
            Toast.LENGTH_LONG
        ).show()
    }
}

private fun Navegador(context: Context) {
    val intent = Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse("https://www.youtube.com")
    }

    try {
        ContextCompat.startActivity(context, intent, null)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            context,
            context.getString(R.string.toast_no_browser),
            Toast.LENGTH_LONG
        ).show()
    }
}

private fun Contactos(context: Context) {
    val intent = Intent(ContactsContract.Intents.Insert.ACTION).apply {
        type = ContactsContract.RawContacts.CONTENT_TYPE
        putExtra(ContactsContract.Intents.Insert.NAME, "Diego Preciado")
        putExtra(ContactsContract.Intents.Insert.PHONE, "4499910468")
        putExtra(ContactsContract.Intents.Insert.EMAIL, "saucedopalosa@gmail.com")
    }

    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            context,
            context.getString(R.string.toast_no_contacts),
            Toast.LENGTH_LONG
        ).show()
    }
}

private fun openSettings(context: Context) {
    val intent = Intent(Settings.ACTION_SETTINGS)
    try {
        ContextCompat.startActivity(context, intent, null)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            context,
            context.getString(R.string.toast_no_settings),
            Toast.LENGTH_LONG
        ).show()
    }
}

private fun CerrarApp(context: Context) {
    (context as? Activity)?.finishAndRemoveTask()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipalOriginal() {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    var counter by rememberSaveable { mutableStateOf(0) }
    var showMenu by remember { mutableStateOf(false) }

    val carrusel = listOf(
        R.drawable.img1,
        R.drawable.img2,
        R.drawable.img3,
        R.drawable.img4,
        R.drawable.img5
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = stringResource(R.string.app_name),
                            color = Blanco,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = stringResource(R.string.panel_interactivo),
                            color = GrisTexto,
                            fontSize = 12.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FondoSuperior
                ),
                actions = {
                    Box {
                        IconButton(
                            onClick = { showMenu = true },
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .background(AzulPrincipal, RoundedCornerShape(12.dp))
                        ) {
                            Text(
                                text = "☰",
                                color = Blanco,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.language_spanish)) },
                                onClick = {
                                    setAppLocale(context, "es")
                                    (context as? MainActivity)?.recreate()
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.language_english)) },
                                onClick = {
                                    setAppLocale(context, "en")
                                    (context as? MainActivity)?.recreate()
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.language_albanian)) },
                                onClick = {
                                    setAppLocale(context, "sq")
                                    (context as? MainActivity)?.recreate()
                                    showMenu = false
                                }
                            )

                            HorizontalDivider()

                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.menu_open_browser)) },
                                onClick = {
                                    Navegador(context)
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.menu_send_email)) },
                                onClick = {
                                    Correo(context)
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.menu_add_contact)) },
                                onClick = {
                                    Contactos(context)
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.menu_settings)) },
                                onClick = {
                                    openSettings(context)
                                    showMenu = false
                                }
                            )

                            HorizontalDivider()

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        stringResource(R.string.menu_close_app),
                                        color = Color.Red,
                                        fontWeight = FontWeight.Bold
                                    )
                                },
                                onClick = {
                                    showMenu = false
                                    CerrarApp(context)
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(FondoSuperior, FondoMedio, Color(0xFF334155))
                    )
                )
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = AzulPrincipal),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.bienvenido),
                                color = Blanco,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = stringResource(R.string.mensaje_principal),
                                color = Blanco,
                                fontSize = if (isLandscape) 20.sp else 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.explora_funciones),
                                color = FondoClaro,
                                fontSize = 13.sp
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .background(Blanco.copy(alpha = 0.2f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "★",
                                color = Blanco,
                                fontSize = 28.sp
                            )
                        }
                    }
                }
            }

            item {
                Image(
                    painter = painterResource(id = R.drawable.broly),
                    contentDescription = stringResource(R.string.descripcion_imagen),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (isLandscape) 200.dp else 240.dp)
                        .clip(RoundedCornerShape(24.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MiniCard(
                        titulo = stringResource(R.string.correo),
                        subtitulo = stringResource(R.string.contacto_rapido),
                        colorFondo = Verde,
                        modifier = Modifier.weight(1f)
                    ) {
                        Correo(context)
                    }

                    MiniCard(
                        titulo = stringResource(R.string.web),
                        subtitulo = stringResource(R.string.abrir_pagina),
                        colorFondo = Celeste,
                        modifier = Modifier.weight(1f)
                    ) {
                        Navegador(context)
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MiniCard(
                        titulo = stringResource(R.string.contacto),
                        subtitulo = stringResource(R.string.guardar_datos),
                        colorFondo = Amarillo,
                        modifier = Modifier.weight(1f)
                    ) {
                        Contactos(context)
                    }

                    MiniCard(
                        titulo = stringResource(R.string.ajustes),
                        subtitulo = stringResource(R.string.configuracion),
                        colorFondo = Color(0xFF8B5CF6),
                        modifier = Modifier.weight(1f)
                    ) {
                        openSettings(context)
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = TarjetaOscura)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = stringResource(R.string.indicador_actividad),
                            color = Celeste,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { counter++ }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(Verde.copy(alpha = 0.2f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "❤",
                                    fontSize = 24.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.toques_registrados),
                                    color = GrisTexto,
                                    fontSize = 13.sp
                                )
                                Text(
                                    text = counter.toString(),
                                    color = Blanco,
                                    fontSize = 30.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = stringResource(R.string.tocar),
                                color = Celeste,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            item {
                Column {
                    Text(
                        text = stringResource(R.string.Carrusel),
                        color = Blanco,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.galeria_horizontal),
                        color = GrisTexto,
                        fontSize = 13.sp
                    )
                }
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(carrusel) { imagen ->
                        Card(
                            modifier = Modifier
                                .width(if (isLandscape) 220.dp else 260.dp)
                                .height(if (isLandscape) 140.dp else 170.dp),
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = TarjetaOscura)
                        ) {
                            Image(
                                painter = painterResource(id = imagen),
                                contentDescription = stringResource(R.string.descripcion_carrusel),
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = TarjetaOscura)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = stringResource(R.string.informacion),
                            color = Amarillo,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = stringResource(R.string.mensaje_secundario),
                            color = Blanco,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MiniCard(
    titulo: String,
    subtitulo: String,
    colorFondo: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = colorFondo)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = titulo,
                color = Blanco,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = subtitulo,
                color = Blanco.copy(alpha = 0.9f),
                fontSize = 13.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaPrincipalOriginal() {
    Practica2Theme {
        PantallaPrincipalOriginal()
    }
}