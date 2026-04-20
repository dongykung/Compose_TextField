@file:JvmName("SignUpViewModelKt")

package com.dkkim.composetextfield.text

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    viewModel: SignUpViewModel = viewModel(factory = SignUpViewModel.FACTORY)
) {
    val userNameHasError by viewModel.userNameHasError.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = viewModel.username,
            onValueChange = viewModel::updateUsername
        )
        AnimatedVisibility(userNameHasError) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "That username is already taken",
                textAlign = TextAlign.End
            )
        }
        AnimatedVisibility(viewModel.userNameHasLocalError) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Username must be at least 10 characters",
                textAlign = TextAlign.End
            )
        }
    }
}