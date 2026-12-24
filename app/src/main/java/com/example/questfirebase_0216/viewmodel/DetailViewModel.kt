@file:OptIn(InternalSerializationApi::class)

package com.example.questfirebase_0216.viewmodel

import com.example.questfirebase_0216.modeldata.Siswa
import kotlinx.serialization.InternalSerializationApi

sealed interface StatusUIDetail {
    data class Success(val satusiswa: Siswa?) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}