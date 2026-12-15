package com.example.todolist

import com.example.todolist.module2.CartViewModel
import com.example.todolist.module2.nextStreak
import org.junit.Assert.*
import org.junit.Test

class RulesTest {
    @Test
    fun streakIncludesTheGoalAndResetsBelowIt() {
        assertEquals(0, nextStreak(1499, 4))
        assertEquals(5, nextStreak(1500, 4))
        assertEquals(5, nextStreak(1750, 4))
        assertEquals(0, nextStreak(0, 4))
    }

    @Test
    fun deliveryAppearsOnlyWhenCrossingTheLimit() {
        val cart = CartViewModel()
        assertEquals(306, cart.total)
        assertFalse(cart.add(97))
        assertFalse(cart.add(97))
        assertEquals(500, cart.total)
        assertTrue(cart.add(1))
        assertFalse(cart.add(20))
        cart.removeLast()
        cart.removeLast()
        assertEquals(500, cart.total)
        assertTrue(cart.add(1))
    }

    @Test
    fun removingTheLastItemRestoresPreviousTotal() {
        val cart = CartViewModel()
        val before = cart.products
        cart.add(44)
        assertEquals(350, cart.total)
        assertEquals(350, cart.total) // Повторное чтение суммы ничего не прибавляет.
        cart.removeLast()
        assertEquals(before, cart.products)
        repeat(4) { cart.removeLast() }
        assertTrue(cart.products.isEmpty())
        assertEquals(0, cart.total)
    }
}
