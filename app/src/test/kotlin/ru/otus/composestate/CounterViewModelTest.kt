package ru.otus.composestate

import org.junit.Test
import kotlin.test.assertEquals

class CounterViewModelTest {

    @Test
    fun initialValueDefaultsToZero() {
        val viewModel = CounterViewModel()
        assertEquals(0, viewModel.count.value)
    }

    @Test
    fun customInitialValueIsPreserved() {
        val viewModel = CounterViewModel(initial = 5)
        assertEquals(5, viewModel.count.value)
    }

    @Test
    fun plusIncrementsCount() {
        val viewModel = CounterViewModel(initial = 0)
        viewModel.plus()
        assertEquals(1, viewModel.count.value)
    }

    @Test
    fun minusDecrementsCount() {
        val viewModel = CounterViewModel(initial = 0)
        viewModel.minus()
        assertEquals(-1, viewModel.count.value)
    }

    @Test
    fun plusClampsToMax() {
        val viewModel = CounterViewModel(initial = 9, min = -10, max = 10)
        viewModel.plus()
        assertEquals(10, viewModel.count.value)
        viewModel.plus()
        assertEquals(10, viewModel.count.value)
    }

    @Test
    fun minusClampsToMin() {
        val viewModel = CounterViewModel(initial = -9, min = -10, max = 10)
        viewModel.minus()
        assertEquals(-10, viewModel.count.value)
        viewModel.minus()
        assertEquals(-10, viewModel.count.value)
    }

    @Test
    fun resetRestoresInitialValue() {
        val viewModel = CounterViewModel(initial = 0)
        viewModel.plus()
        viewModel.plus()
        assertEquals(2, viewModel.count.value)
        viewModel.reset()
        assertEquals(0, viewModel.count.value)
    }
}
