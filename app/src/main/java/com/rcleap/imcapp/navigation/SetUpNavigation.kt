package com.rcleap.imcapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.rcleap.imcapp.view.About
import com.rcleap.imcapp.view.Home

@Composable
fun SetUpNavigation(){
    val backSTack = rememberSaveable{ mutableStateListOf<Screen>(Screen.Home) }

    NavDisplay(
        backStack = backSTack,
        onBack = {backSTack.removeLastOrNull()},
        entryProvider = entryProvider {
            entry<Screen.Home>(){
                Home(backStack = backSTack)
            }

            entry<Screen.About>{
                About(backStack= backSTack)
            }
        }
    )
}