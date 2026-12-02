package com.example.hostemanager.screens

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import com.example.hostemanager.viewmodel.HostelViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllocateRoomScreen(
    viewModel: HostelViewModel,
    onAllocateSuccess: () -> Unit
) {
    val context = LocalContext.current

    var roomNumber by remember { mutableStateOf("") }
    var residentName by remember { mutableStateOf("") }
    var monthlyRentText by remember { mutableStateOf("") }
    var selectedRoomType by remember { mutableStateOf("Single") }
    var attemptedSubmit by remember { mutableStateOf(false) }

    val roomTypes = listOf("Single", "Double", "Dorm")

    val roomNumberError = attemptedSubmit && roomNumber.isBlank()
    val residentNameError = attemptedSubmit && (residentName.trim().length < 3)
    val parsedRent = monthlyRentText.toDoubleOrNull()
    val rentError = attemptedSubmit && (parsedRent == null || parsedRent <= 0)

    fun resetForm() {
        roomNumber = ""
        residentName = ""
        monthlyRentText = ""
        selectedRoomType = "Single"
        attemptedSubmit = false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Allocate New Room",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Room Number Field
            OutlinedTextField(
                value = roomNumber,
                onValueChange = { roomNumber = it },
                label = { Text("Room Number") },
                placeholder = { Text("e.g., 101-A") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.MeetingRoom, contentDescription = null)
                },
                isError = roomNumberError,
                supportingText = {
                    if (roomNumberError) {
                        Text("Room number cannot be empty", color = MaterialTheme.colorScheme.error)
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Resident Name Field
            OutlinedTextField(
                value = residentName,
                onValueChange = { residentName = it },
                label = { Text("Resident Name") },
                placeholder = { Text("e.g., John Doe") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Person, contentDescription = null)
                },
                isError = residentNameError,
                supportingText = {
                    if (residentNameError) {
                        Text("Resident name must be at least 3 characters", color = MaterialTheme.colorScheme.error)
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Monthly Rent Field
            OutlinedTextField(
                value = monthlyRentText,
                onValueChange = { monthlyRentText = it },
                label = { Text("Monthly Rent ($)") },
                placeholder = { Text("e.g., 500.00") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.AttachMoney, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                isError = rentError,
                supportingText = {
                    if (rentError) {
                        Text("Monthly rent must be a positive number", color = MaterialTheme.colorScheme.error)
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Room Type Section
            Text(
                text = "Room Type",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                roomTypes.forEach { type ->
                    val isSelected = (selectedRoomType == type)
                    Row(
                        modifier = Modifier
                            .selectable(
                                selected = isSelected,
                                onClick = { selectedRoomType = type },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = null
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = type,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { resetForm() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Reset")
                }

                Button(
                    onClick = {
                        attemptedSubmit = true
                        val isRoomValid = roomNumber.isNotBlank()
                        val isNameValid = residentName.trim().length >= 3
                        val rentVal = monthlyRentText.toDoubleOrNull()

                        if (isRoomValid && isNameValid && rentVal != null && rentVal > 0) {
                            viewModel.addRoom(
                                roomNumber = roomNumber.trim(),
                                residentName = residentName.trim(),
                                monthlyRent = rentVal,
                                roomType = selectedRoomType
                            )
                            Toast.makeText(
                                context,
                                "Room ${roomNumber.trim()} allocated successfully!",
                                Toast.LENGTH_SHORT
                            ).show()
                            resetForm()
                            onAllocateSuccess()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Allocate Room")
                }
            }
        }
    }
}
