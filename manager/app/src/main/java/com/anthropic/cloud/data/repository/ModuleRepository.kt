package com.anthropic.cloud.data.repository

import com.anthropic.cloud.data.model.Module
import com.anthropic.cloud.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
