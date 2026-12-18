package ru.otus.composestate.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.otus.composestate.R
import ru.otus.composestate.ui.theme.ComposeStateTheme

@Composable
fun CounterView(
    count: Int,
    modifier: Modifier = Modifier,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(onClick = onMinus) {
            Text(text = stringResource(R.string.btn_decrement))
        }

        Text(
            text = stringResource(R.string.lbl_count, count),
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = onPlus) {
            Text(text = stringResource(R.string.btn_increment))
        }
    }
}

@Composable
@Preview(name = "Fixed data", showBackground = true)
fun CounterPreview() {
    ComposeStateTheme {
        CounterView(
            count = 10,
            onMinus = { },
            onPlus = { }
        )
    }
}