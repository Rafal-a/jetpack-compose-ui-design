package com.example.learningandroid

sealed class Screens (val screens: String){
    data object Home: Screens("Home")

}