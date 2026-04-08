package com.naufalabdullah0109.assesment1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.Role
import com.naufalabdullah0109.assesment1.R
import com.naufalabdullah0109.assesment1.data.DataProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileTop(navController: NavHostController){
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {navController.popBackStack()}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.app_name),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                title = {Text(text = stringResource(R.string.app_name))},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        userInput(Modifier
            .padding(innerPadding)
            .fillMaxWidth())
    }
}
@Composable
fun userInput( modifier: Modifier = Modifier){
    var date by remember { mutableStateOf("") }
    var bulan by remember { mutableStateOf("") }
    val radioOption1 = listOf(stringResource(R.string.january),stringResource(R.string.february), stringResource(R.string.march))
    val radioOption2 = listOf(stringResource(R.string.april),stringResource(R.string.may), stringResource(R.string.june))
    val radioOption3 = listOf(stringResource(R.string.july),stringResource(R.string.august), stringResource(R.string.september))
    val radioOption4 = listOf(stringResource(R.string.october),stringResource(R.string.november), stringResource(R.string.december))
    var textError by remember { mutableStateOf(false) }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Row() {
            OutlinedTextField(
                value = date,
                onValueChange = {date = it},
                label = {Text(text = "tanggal")},
                supportingText = {if (textError) stringResource(R.string.input_invalid)},
                isError = textError,
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
            )
        }
        Row() {
            radioOption1.forEach { text ->
                monthOption(
                    label = text,
                    isSelected = bulan == text,
                    modifier = Modifier.selectable(
                        selected = bulan == text,
                        onClick = { bulan = text},
                        role = Role.RadioButton
                    )
                )
            }
        }
        Row() {
            radioOption2.forEach { text ->
                monthOption(
                    label = text,
                    isSelected = bulan == text,
                    modifier = Modifier.selectable(
                        selected = bulan == text,
                        onClick = { bulan = text},
                        role = Role.RadioButton
                    )
                )
            }
        }
        Row() {
            radioOption3.forEach { text ->
                monthOption(
                    label = text,
                    isSelected = bulan == text,
                    modifier = Modifier.selectable(
                        selected = bulan == text,
                        onClick = { bulan = text},
                        role = Role.RadioButton
                    )
                )
            }
        }
        Row() {
            radioOption4.forEach { text ->
                monthOption(
                    label = text,
                    isSelected = bulan == text,
                    modifier = Modifier.selectable(
                        selected = bulan == text,
                        onClick = { bulan = text},
                        role = Role.RadioButton
                    )
                )
            }
        }
        Row() { }
        Button(onClick = {
            if(date == "" || date.toInt() <= 0) {
                textError = true
                return@Button
            }
            if(date.toInt() > 30 && (bulan == "april" || bulan == "juni" || bulan == "september" || bulan == "november"))return@Button
            if(date.toInt() > 29 && bulan == "februari")return@Button
            if(date.toInt() > 31 && (bulan == "januari" || bulan == "maret" || bulan == "mei" || bulan == "juli" || bulan == "agustus" || bulan == "oktober" || bulan == "desember")) return@Button
            DataProfile.bulan = bulan
            DataProfile.date = date.toInt()
        }) {
            Text(
                text = "Done"
            )
        }
    }
}

@Composable
fun monthOption(label:String, isSelected: Boolean, modifier: Modifier){
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = isSelected, onClick = null)
        Text(text = label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(8.dp))
    }
}