package ru.otus.composestate

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel @JvmOverloads constructor(
    private val initial: Int = 0,
    private val min: Int = -10,
    private val max: Int = 10
) : ViewModel() {
    /**
     * Current count
     */
    val count: State<Int> field = mutableStateOf(initial)

    fun minus() {
        count.value = (count.value - 1).coerceAtLeast(min)
    }

    fun plus() {
        count.value = (count.value + 1).coerceAtMost(max)
    }

    fun reset() {
        count.value = initial
    }
}