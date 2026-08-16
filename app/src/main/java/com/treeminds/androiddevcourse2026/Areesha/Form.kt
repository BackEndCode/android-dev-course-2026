package com.treeminds.androiddevcourse2026.Areesha


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Form() {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    var submittedMessage by remember { mutableStateOf<String?>(null) }

    val isEmailValid =
        email.isNotBlank() &&
                email.contains("@")

    val passwordsMatch =
        password == confirmPassword

    val isFormValid =
        name.isNotBlank() &&
                isEmailValid &&
                phone.isNotBlank() &&
                password.isNotBlank() &&
                confirmPassword.isNotBlank() &&
                passwordsMatch

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Registration Form",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // Name

                OutlinedTextField(
                    value = name,

                    onValueChange = {
                        name = it
                        submittedMessage = null
                    },

                    label = {
                        Text(text = "Name")
                    },

                    singleLine = true,

                    isError =
                        name.isNotEmpty() &&
                                name.isBlank(),

                    supportingText = {

                        if (
                            name.isNotEmpty() &&
                            name.isBlank()
                        ) {

                            Text(
                                text = "Name is required"
                            )
                        }
                    },

                    modifier = Modifier.fillMaxWidth()
                )


                // Email

                OutlinedTextField(
                    value = email,

                    onValueChange = {
                        email = it
                        submittedMessage = null
                    },

                    label = {
                        Text(text = "Email")
                    },

                    singleLine = true,

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),

                    isError =
                        email.isNotEmpty() &&
                                !isEmailValid,

                    supportingText = {

                        if (
                            email.isNotEmpty() &&
                            !isEmailValid
                        ) {

                            Text(
                                text = "Enter a valid email"
                            )
                        }
                    },

                    modifier = Modifier.fillMaxWidth()
                )


                // Phone

                OutlinedTextField(
                    value = phone,

                    onValueChange = {

                        if (it.all { character -> character.isDigit() }) {
                            phone = it
                        }

                        submittedMessage = null
                    },

                    label = {
                        Text("Phone")
                    },

                    singleLine = true,

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    ),

                    modifier = Modifier.fillMaxWidth()
                )


                // Password

                OutlinedTextField(
                    value = password,

                    onValueChange = {
                        password = it
                        submittedMessage = null
                    },

                    label = {
                        Text(text = "Password")
                    },

                    singleLine = true,

                    visualTransformation =
                        if (passwordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),

                    trailingIcon = {

                        TextButton(
                            onClick = {
                                passwordVisible =
                                    !passwordVisible
                            }
                        ) {

                            Text(
                                text =
                                    if (passwordVisible) {
                                        "Hide"
                                    } else {
                                        "Show"
                                    }
                            )
                        }
                    },

                    modifier = Modifier.fillMaxWidth()
                )


                // Confirm Password

                OutlinedTextField(
                    value = confirmPassword,

                    onValueChange = {
                        confirmPassword = it
                        submittedMessage = null
                    },

                    label = {
                        Text(text = "Confirm Password")
                    },

                    singleLine = true,

                    visualTransformation =
                        if (confirmPasswordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),

                    trailingIcon = {

                        TextButton(
                            onClick = {
                                confirmPasswordVisible =
                                    !confirmPasswordVisible
                            }
                        ) {

                            Text(
                                text =
                                    if (confirmPasswordVisible) {
                                        "Hide"
                                    } else {
                                        "Show"
                                    }
                            )
                        }
                    },

                    isError =
                        confirmPassword.isNotEmpty() &&
                                !passwordsMatch,

                    supportingText = {

                        if (
                            confirmPassword.isNotEmpty() &&
                            !passwordsMatch
                        ) {

                            Text(
                                text = "Passwords do not match"
                            )
                        }
                    },

                    modifier = Modifier.fillMaxWidth()
                )


                // Submit Button

                Button(
                    onClick = {

                        name = name.trim()
                        email = email.trim()
                        phone = phone.trim()

                        submittedMessage =
                            "Form submitted successfully"
                    },

                    enabled = isFormValid,

                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "Submit"
                    )
                }


                // Message after submitting

                submittedMessage?.let { message ->

                    Text(
                        text = message,

                        style =
                            MaterialTheme.typography.bodyMedium,

                        color =
                            MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FormPreview() {

    Form()
}