package ru.otus.composestate.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.otus.composestate.R
import ru.otus.composestate.ui.theme.ComposeStateTheme

@Composable
fun CounterSection(
    title: String,
    count: Int,
    modifier: Modifier = Modifier,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
    onReset: () -> Unit
) {
    // Justified local UI state: only controls whether this confirmation dialog is visible
    var showResetDialog by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current
    val isMax = count == 10

    // ✅ Good: LaunchedEffect runs after commit only when isMax changes
    LaunchedEffect(isMax) {
        if (isMax) {
            Toast.makeText(
                /* context = */ context,
                /* text = */ "Max reached!",
                /* duration = */ Toast.LENGTH_SHORT
            ).show()
        }
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )

        CounterView(
            count = count,
            onMinus = onMinus,
            onPlus = onPlus
        )

        TextButton(
            onClick = { showResetDialog = true },
            enabled = count != 0
        ) {
            Text(text = stringResource(R.string.btn_reset))
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(text = stringResource(R.string.dlg_reset_title)) },
            text = { Text(text = stringResource(R.string.dlg_reset_message, count)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onReset()
                        showResetDialog = false
                    }
                ) {
                    Text(text = stringResource(R.string.btn_reset))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(text = stringResource(R.string.btn_cancel))
                }
            }
        )
    }
}

@Composable
@Preview(showBackground = true)
fun CounterSectionPreview() {
    ComposeStateTheme {
        CounterSection(
            title = "From model",
            count = 5,
            onMinus = { },
            onPlus = { },
            onReset = { }
        )
    }
}
