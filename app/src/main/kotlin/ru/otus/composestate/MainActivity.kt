package ru.otus.composestate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.flow.StateFlow
import ru.otus.composestate.ui.CounterView
import ru.otus.composestate.ui.theme.ComposeStateTheme

class MainActivity : ComponentActivity() {
    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeStateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val countFlow: StateFlow<Int> = viewModel.count
                    val countState: State<Int> = countFlow.collectAsState()
                    val count: Int = countState.value

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        CounterView(
                            // Passing as "VALUE"
                            count = count,
                            onMinus = viewModel::minus,
                            onPlus = viewModel::plus
                        )
                    }
                }
            }
        }
    }
}
