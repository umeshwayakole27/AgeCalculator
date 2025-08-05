package com.uw.age_calculator

//noinspection SuspiciousImport
import android.R
import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.uw.age_calculator.ui.theme.AgeCalculatorTheme
import java.util.Calendar

class MainActivity : ComponentActivity() {
    private var dateText: String = ""
    private val datePicker : DatePickerDialog by lazy {
        DatePickerDialog(this, R.style.Theme_DeviceDefault_Dialog, {_,year,month,day ->
            dateText = "$day-${month + 1}-$year"
        }, getCurrentDate(Calendar.YEAR), getCurrentDate(Calendar.MONTH), getCurrentDate(Calendar.DAY_OF_MONTH))
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgeCalculatorTheme {
                var dateText :String by remember { mutableStateOf("DD-MM-YYYY") }
                datePicker.setOnDismissListener { dateText = this@MainActivity.dateText }

                val navController = rememberNavController()
                NavHost(
                    navController = navController, startDestination = "homepage",
                    enterTransition = { slideInHorizontally(initialOffsetX = {it}) },
                    exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) },
                    popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) },
                    popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) },
                    ) {
                    composable(route = "homepage") {
                        HomePage(dateText = dateText, onClick = {
                            datePicker.show()
                        },
                        onClickCalc = {
                            navController.navigate("resultpage/${dateText}")
                        })
                    }
                    composable(route = "resultpage/{dateText}") {
                        ResultPage(
                            dateText = it.arguments?.getString("dateText").toString(),
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    private fun getCurrentDate(type: Int): Int {
        return Calendar.getInstance().get(type)
    }
}
