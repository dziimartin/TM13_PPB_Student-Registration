package com.example.tm13_studentregistration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.tm13_studentregistration.data.AppDatabase
import com.example.tm13_studentregistration.ui.MainScreen
import com.example.tm13_studentregistration.ui.theme.TM13_studentregistrationTheme
import com.example.tm13_studentregistration.viewmodel.StudentViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AppDatabase
            .getDatabase(applicationContext)
            .siswaDao()

        val viewModel = StudentViewModel(dao)

        setContent {
            TM13_studentregistrationTheme {
                MainScreen(viewModel)
            }
        }
    }
}