package com.suresh.hansvahini.bachatmandal.features.login.presentaion.model

data class LoginUiState(
    val userId: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: Int? = null,
    val isSuccess: Boolean = false
)