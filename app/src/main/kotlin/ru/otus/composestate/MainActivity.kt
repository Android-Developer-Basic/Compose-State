package ru.otus.composestate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.otus.composestate.ui.CounterSection
import ru.otus.composestate.ui.theme.ComposeStateTheme

class MainActivity : ComponentActivity() {
    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeStateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)
                    ) {

                        // Model state
                        val modelCount: Int by viewModel.count

                        CounterSection(
                            title = stringResource(R.string.lbl_from_model),
                            count = modelCount,
                            onMinus = viewModel::minus,
                            onPlus = viewModel::plus,
                            onReset = viewModel::reset
                        )

                        // Local state
                        val localState: MutableState<Int> = rememberSaveable {
                            mutableIntStateOf(0)
                        }

                        CounterSection(
                            title = stringResource(R.string.lbl_from_local),
                            count = localState.value,
                            onMinus = { localState.value-- },
                            onPlus = { localState.value++ },
                            onReset = { localState.value = 0 }
                        )
                    }
                }
            }
        }
    }
}
