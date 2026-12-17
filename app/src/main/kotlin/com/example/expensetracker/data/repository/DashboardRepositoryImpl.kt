package com.example.expensetracker.data.repository

import com.example.expensetracker.common.Resource.Success
import com.example.expensetracker.data.model.dashboard.DashboardData
import com.example.expensetracker.domain.repository.DashboardRepository
import com.example.expensetracker.domain.repository.ExpenseRepository
import com.example.expensetracker.domain.repository.IncomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull

class DashboardRepositoryImpl(
    private val incomeRepository: IncomeRepository,
    private val expenseRepository: ExpenseRepository
) : DashboardRepository {

    override fun getDashboardData(): Flow<DashboardData> =
        combine(
            incomeRepository.getIncome(),
            expenseRepository.getExpenses()
        ) { incomeResult, expenseResult ->

            DashboardData(
                income = incomeResult.data.orEmpty(),
                expenses = expenseResult.data.orEmpty()
            ).takeIf {
                incomeResult is Success &&
                        expenseResult is Success
            }

        }.filterNotNull()
}
