package com.example.expensetracker.data.model.dashboard

import com.example.expensetracker.data.model.expense.ExpenseItem
import com.example.expensetracker.data.model.income.IncomeItem

data class DashboardData(
    val income: List<IncomeItem> = emptyList(),
    val expenses: List<ExpenseItem> = emptyList()
)
