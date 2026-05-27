package br.com.github.augustotomaselli.GS

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import br.com.github.augustotomaselli.GS.navigation.GlobalSolutionApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GlobalSolutionApp()
        }
    }
}