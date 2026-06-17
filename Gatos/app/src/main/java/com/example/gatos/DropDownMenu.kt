package com.example.gatos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.gatos.API.ImagenEntidad


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaGatos(
    modifier: Modifier = Modifier,
    model: ViewModelGato = hiltViewModel()
) {
    val uiState by model.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        model.obtenerRazas()
    }

    var expanded by remember { mutableStateOf(false) }
    var selection by remember { mutableStateOf("Selecciona una opcion") }
    var limitText by rememberSaveable { mutableStateOf("8") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ---- DROPDOWN (mitad izquierda)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.weight(1f)
            ) {
                TextField(
                    value = selection,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Raza") },
                    // Si no te reconoce TrailingIcon, usa el icono manual como te pasé antes.
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    uiState.razas.forEach { raza ->
                        DropdownMenuItem(
                            text = { Text(raza.name) },
                            onClick = {
                                selection = raza.name
                                expanded = false

                                val limit = limitText.toIntOrNull()?.coerceIn(1, 20) ?: 8
                                model.onSelected(raza.id, limit)
                            }
                        )
                    }
                }
            }

            // ---- LIMITE (mitad derecha)
            OutlinedTextField(
                value = limitText,
                onValueChange = { newValue ->
                    // deja solo dígitos
                    limitText = newValue.filter { it.isDigit() }.take(2) // ej: máximo 2 dígitos
                },
                label = { Text("Límite") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(16.dp))

        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = uiState.imagenes,
                key = { it.id }
            ) { imagen ->
                ImagenItem(imagen)
            }
        }

    }
}

@Composable
fun ImagenItem(imagen: ImagenEntidad) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {

        Column {

            AsyncImage(
                model = imagen.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(
                        (imagen.width.takeIf { it > 0 } ?: 1).toFloat() /
                                (imagen.height.takeIf { it > 0 } ?: 1).toFloat()
                    ),
                contentScale = ContentScale.Fit
            )

            /*Text(
                text = "ID: ${imagen.id}",
                modifier = Modifier.padding(12.dp)
            )*/
        }
    }
}


/*
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownMenu(modifier: Modifier ,model: ViewModelGato = hiltViewModel()) {

    val uiState by model.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        model.obtenerRazas()
    }

    Box(modifier = modifier.fillMaxWidth()) {
        var expanded by remember { mutableStateOf(false) }
        var selection by remember { mutableStateOf("Selecciona una opcion") }
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
            TextField(
                value = selection,
                onValueChange = {},
                readOnly = true,
                label = { Text("Razas de gatos") },
                modifier = modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {

                uiState.razas.forEach { raza ->
                    DropdownMenuItem(
                        text = { Text(raza.name) },
                        onClick = {
                            selection = raza.name
                            expanded = false
                            model.onSelected(raza.id)
                        }
                    )
                }

            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = uiState.imagenes
            ) { imagen ->
                ImagenItem(imagen)
            }
        }
    }
}

@Composable
fun ImagenItem(imagen: ImagenEntidad) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {

        Column {

            AsyncImage(
                model = imagen.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "ID: ${imagen.id}",
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}*/