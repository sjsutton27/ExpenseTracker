package com.example.expensetracker.data.model.dashboard

import com.example.expensetracker.data.model.Frequency
import com.example.expensetracker.data.model.expense.ExpenseCategory

data class RecurringExpense(
    val id: String = "",
    val title: String = "",
    val amount: Double = 0.0,
    val category: ExpenseCategory = ExpenseCategory.OTHER,
    val frequency: Frequency = Frequency.MONTHLY,
    val startDate: Long = System.currentTimeMillis(),
    val endDate: Long? = null,
    val isActive: Boolean = true
)
