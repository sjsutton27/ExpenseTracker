package com.example.expensetracker.domain.repository

import com.example.expensetracker.data.model.dashboard.DashboardData
import kotlinx.coroutines.flow.Flow

interface DashboardRepository {

    fun getDashboardData(): Flow<DashboardData>
}
