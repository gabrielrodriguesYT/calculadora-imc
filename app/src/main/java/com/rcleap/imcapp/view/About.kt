package com.rcleap.imcapp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rcleap.imcapp.navigation.Screen
import com.rcleap.imcapp.ui.theme.blue
import com.rcleap.imcapp.ui.theme.white

@Composable
fun About(
    backStack: SnapshotStateList<Screen>
){
    Column(
        modifier = Modifier.fillMaxSize().background(blue).padding(50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sobre o app",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold

        )

        Text(
            text = "APP desenvolvido apenas para aprendizado nao custa nada esse app",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(0.dp,200.dp,0.dp,0.dp),
            textAlign = TextAlign.Center
        )

        Button(
            onClick = {
                backStack.remove(Screen.About)
            },
            modifier = Modifier.padding(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = white)
        ) {
            Text(
                text = "Voltar",
                color = Color.Black
            )
        }
    }
}

@Preview
@Composable
fun AbaoutPreview(){
    val backStack = rememberSaveable {
        mutableStateListOf<Screen>()
    }

    About(backStack = backStack)
}
