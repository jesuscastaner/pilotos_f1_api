package com.jesuscastaner.actividad2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Composable que muestra la lista de pilotos de Formula 1.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriversScreen(viewModel: DriverViewModel) {

    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(
                    text = "PMDM - Actividad 2",
                    fontSize = 22.sp
                )
            })
        },
        bottomBar = {
            BottomAppBar {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Alumno: Jesús Castañer Moreno",
                        fontSize = 18.sp
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(16.dp)
                            .align(Alignment.Center)
                    )
                }

                uiState.isError -> {
                    Text(
                        text = "Error al cargar pilotos",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(uiState.drivers) { driver ->
                            DriverCard(driver)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Data class que representa el estado de la pantalla.
 */
data class DriverScreenUiState(
    val drivers: List<Driver> = emptyList(),
    val isLoading: Boolean = false,
    val isError: Boolean = false
)

/**
 * ViewModel que gestiona el estado de la pantalla.
 */
class DriverViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DriverScreenUiState())
    val uiState: StateFlow<DriverScreenUiState> = _uiState.asStateFlow()

    fun update(action: DriverScreenUiState.() -> DriverScreenUiState) {
        _uiState.update(action)
    }

    private val repository = DriverRepository()

    init {
        fetchDrivers()
    }

    private fun fetchDrivers() {
        update { copy(isLoading = true, isError = false) }

        viewModelScope.launch {
            try {
                val response = repository.getDrivers()
                if (response.isSuccessful) {
                    update { copy(drivers = response.body().orEmpty()) }
                } else {
                    update { copy(isError = true) }
                }

            } catch (e: Exception) {
                update { copy(isError = true) }
                e.printStackTrace()

            } finally {
                update { copy(isLoading = false) }
            }
        }
    }
}
