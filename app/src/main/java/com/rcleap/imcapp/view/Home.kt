package com.rcleap.imcapp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rcleap.imcapp.datasource.Calculation
import com.rcleap.imcapp.navigation.Screen
import com.rcleap.imcapp.ui.theme.blue
import com.rcleap.imcapp.ui.theme.white

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    backStack: SnapshotStateList<Screen>
){

    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var resultMessage by remember { mutableStateOf("") }
    var textFieldError by remember { mutableStateOf(false) }


    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Calculadora IMC")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = blue,
                    titleContentColor = white

                )
            )
        }
    ) {paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    color = white
                ).verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Altura(cm)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp,100.dp,0.dp,0.dp)
                )

                Text(
                    text = "Peso(kg)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(0.dp,100.dp,20.dp,0.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = height,
                    onValueChange = {
                        if(it.length <= 3) {
                            height = it
                        }
                    },
                    label = {
                        Text(text = "Ex: 165")
                    },
                    modifier = Modifier
                        .fillMaxWidth(0.4f)
                        .padding(20.dp, 0.dp, 0.dp, 20.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.NumberPassword
                    ),
                    isError = textFieldError,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = blue,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = blue,
                        cursorColor = blue,
                        focusedContainerColor = white,
                        unfocusedContainerColor = white
                    )
                )

                OutlinedTextField(
                    value = weight,
                    onValueChange = {
                        if(it.length <=7) {
                            weight = it
                        }
                    },
                    label = {
                        Text(text = "Ex: 70.50")
                    },
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .padding(20.dp, 0.dp, 20.dp, 20.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    isError = textFieldError,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = blue,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = blue,
                        cursorColor = blue,
                        focusedContainerColor = white,
                        unfocusedContainerColor = white
                    )
                )
            }

            Button(
                onClick = {
                    Calculation.calculateIMC(height = height, weight = weight, response = {result, textFieldState ->
                        resultMessage = result
                        textFieldError = textFieldState
                    })
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = blue
                ),
                modifier = Modifier.fillMaxWidth().height(150.dp).padding(50.dp)
            ) {
                Text(
                    text = "Calcular",
                    fontSize = 18.sp,
                    color = white,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = resultMessage,
                fontSize = 18.sp,
                color = blue,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            )

            Button(
                onClick = {
                    backStack.add(Screen.About)
                },
                colors = ButtonDefaults.buttonColors(containerColor = blue),
                modifier = Modifier.fillMaxWidth().height(150.dp).padding(50.dp)
            ) {
                Text(
                    text = "Sobre o app"
                )
            }
        }
    }
}

@Preview
@Composable
private fun HomePreview(){
    val backStack = rememberSaveable {
        mutableStateListOf<Screen>()
    }

    Home(backStack = backStack)
}