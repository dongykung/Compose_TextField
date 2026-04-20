package com.dkkim.composetextfield.text

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.dkkim.composetextfield.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignUpViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    // DO NOT DO THIS. ANTI-PATTERN - using a reactive stream for TextField state
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun updateUsername(input: String) {
        viewModelScope.launch {
            val isUsernameAvailable = userRepository.isUsernameAvailable(input)

            _uiState.update { it.copy(usernameInvalidation = !isUsernameAvailable) }

            _uiState.update { it.copy(username = input) }
        }
    }

    companion object {
        val FACTORY = viewModelFactory {
            initializer {
                SignUpViewModel(UserRepository())
            }
        }
    }
}

data class LoginUiState(
    val username: String = "",
    val usernameInvalidation: Boolean = false
)