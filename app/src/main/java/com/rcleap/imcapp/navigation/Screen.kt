package com.rcleap.imcapp.navigation

sealed  class Screen {
    data object Home: Screen()
    data object About: Screen()

}