package com.uw.age_calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uw.age_calculator.ui.theme.DarkBackgroundColor
import com.uw.age_calculator.ui.theme.DarkContentColor
import com.uw.age_calculator.ui.theme.DarkTextColor
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit


private const val shortDescription = "Here’s your exact age broken down into years, months, and days. Scroll down to see additional details like your next birthday and total days lived."

@Composable
fun ResultPage(dateText:String="DD-MM-YYYY", onBack: (() -> Unit)? = null) {
    val calculatedAge: List<String> by remember { mutableStateOf(CalculateAge(dateText)) }
    if (calculatedAge.isEmpty()) {
        return
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = DarkBackgroundColor)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "So you are ${calculatedAge[0]} years old",
            color = Color.White,
            modifier = Modifier.padding(top = 32.dp, bottom = 16.dp),
            style = MaterialTheme.typography.headlineSmall,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Light
        )
        BodyOfResult(modifier = Modifier, calculatedAge = calculatedAge)
        Spacer(modifier = Modifier.height(16.dp))
        if (onBack != null) {
            CalculateButton(modifier = Modifier, enabled = true, onClick = { onBack() })
        }
    }
}

private fun CalculateAge(dateOfBirth: String): List<String>{
    if (dateOfBirth.isBlank() || dateOfBirth == "DD-MM-YYYY"){
        return emptyList()
    }
    val dateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
    val dob = dateFormat.parse(dateOfBirth) ?: return listOf()
    val dobCal = java.util.Calendar.getInstance().apply { time = dob }
    val nowCal = java.util.Calendar.getInstance()

    var years = nowCal.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR)
    var months = nowCal.get(Calendar.MONTH) - dobCal.get(Calendar.MONTH)
    var days = nowCal.get(Calendar.DAY_OF_MONTH) - dobCal.get(Calendar.DAY_OF_MONTH)

    if (days < 0) {
        months--
        val prevMonth = (nowCal.get(Calendar.MONTH) - 1 + 12) % 12
        val tempCal = java.util.Calendar.getInstance()
        tempCal.set(Calendar.MONTH, prevMonth)
        days += tempCal.getActualMaximum(Calendar.DAY_OF_MONTH)
    }
    if (months < 0) {
        years--
        months += 12
    }
    return listOf(years.toString(), months.toString(), days.toString())
}


@Composable
fun BodyOfResult(modifier: Modifier = Modifier,calculatedAge:List<String>) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
        .clip(RoundedCornerShape(30.dp))

        .background(color = DarkContentColor),
        horizontalAlignment = Alignment.CenterHorizontally){

        Spacer(modifier = Modifier.height(30.dp))

        Text (
            text  = "Details".uppercase(),
            color = DarkTextColor,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Light,
            textDecoration = TextDecoration.Underline
        )

        Spacer(modifier = Modifier.height(30.dp))
        Column {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Years",
                    color = Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = calculatedAge[0],
                    color = Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Months",
                    color = Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = calculatedAge[1],
                    color = Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Days",
                    color = Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = calculatedAge[2],
                    color = Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        Text(
            modifier = Modifier.padding(35.dp),
            text = shortDescription,
            color = Color.White,
            fontSize = 13.sp,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
