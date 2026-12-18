package ru.otus.composestate

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel @JvmOverloads constructor(
    initial: Int = 0,
    private val min: Int = -10,
    private val max: Int = 10
) : ViewModel() {
    /**
     * Current count
     */
    val count: StateFlow<Int> field = MutableStateFlow(initial)

    fun minus() {
        count.update { (it - 1).coerceAtLeast(min) }
    }

    fun plus() {
        count.update { (it + 1).coerceAtMost(max) }
    }
}