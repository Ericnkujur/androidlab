package com.example.gymtracker.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.gymtracker.viewmodel.MemberViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnrollMemberScreen(
    viewModel: MemberViewModel
) {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var feePaid by remember { mutableStateOf("") }

    val plans = listOf("Monthly", "Quarterly", "Annual")
    var selectedPlan by remember { mutableStateOf(plans[0]) }

    var nameError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var feeError by remember { mutableStateOf<String?>(null) }

    fun validateInputs(): Boolean {
        var isValid = true

        if (name.trim().length < 3) {
            nameError = "Name must be at least 3 characters"
            isValid = false
        } else {
            nameError = null
        }

        val cleanedPhone = phone.trim()
        if (cleanedPhone.length != 10 || !cleanedPhone.all { it.isDigit() }) {
            phoneError = "Phone number must be 10 digits"
            isValid = false
        } else {
            phoneError = null
        }

        val feeVal = feePaid.trim().toDoubleOrNull()
        if (feeVal == null || feeVal <= 0.0) {
            feeError = "Fee must be a valid number greater than 0"
            isValid = false
        } else {
            feeError = null
        }

        return isValid
    }

    fun clearForm() {
        name = ""
        phone = ""
        feePaid = ""
        selectedPlan = plans[0]
        nameError = null
        phoneError = null
        feeError = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Enroll New Member", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Member Name Input
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    if (nameError != null) nameError = null
                },
                label = { Text("Member Name") },
                isError = nameError != null,
                supportingText = {
                    nameError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Phone Input
            OutlinedTextField(
                value = phone,
                onValueChange = {
                    phone = it
                    if (phoneError != null) phoneError = null
                },
                label = { Text("Phone Number (10 digits)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = phoneError != null,
                supportingText = {
                    phoneError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Fee Paid Input
            OutlinedTextField(
                value = feePaid,
                onValueChange = {
                    feePaid = it
                    if (feeError != null) feeError = null
                },
                label = { Text("Fee Paid ($)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = feeError != null,
                supportingText = {
                    feeError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Plan Type Selection (RadioButton group)
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Plan Type",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Column(modifier = Modifier.selectableGroup()) {
                    plans.forEach { plan ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .selectable(
                                    selected = (plan == selectedPlan),
                                    onClick = { selectedPlan = plan },
                                    role = Role.RadioButton
                                )
                                .padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (plan == selectedPlan),
                                onClick = null
                            )
                            Text(
                                text = plan,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(start = 16.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Buttons: Reset & Enroll Member
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(
                    onClick = { clearForm() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Reset")
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = {
                        if (validateInputs()) {
                            val feeVal = feePaid.trim().toDouble()
                            viewModel.addMember(
                                memberName = name.trim(),
                                phone = phone.trim(),
                                feePaid = feeVal,
                                planType = selectedPlan
                            )
                            Toast.makeText(context, "Member Enrolled Successfully", Toast.LENGTH_SHORT).show()
                            clearForm()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Enroll Member")
                }
            }
        }
    }
}
