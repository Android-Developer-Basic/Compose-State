package ru.otus.composestate.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.otus.composestate.ui.theme.ComposeStateTheme

@Composable
fun TextBox(
    header: String,
    text: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = header,
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
@Preview(showBackground = true)
fun TextBoxPreview() {
    ComposeStateTheme {
        TextBox(
            header = "Header",
            text = "Preview text"
        )
    }
}