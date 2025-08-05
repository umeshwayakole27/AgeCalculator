package com.uw.age_calculator

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uw.age_calculator.ui.theme.AccentColor
import com.uw.age_calculator.ui.theme.DarkBackgroundColor
import com.uw.age_calculator.ui.theme.DarkContentColor
import com.uw.age_calculator.ui.theme.DarkForegroundColor
import com.uw.age_calculator.ui.theme.DarkTextColor


private val shortDescription = "Quickly and accurately calculate your age in years, months, and days. Just enter your birth date and get instant results. Simple, fast, and easy to use!"

@Composable
fun HomePage(dateText:String="DD-MM-YYYY", onClick: () -> Unit, onClickCalc : () -> Unit) {
    val isDateValid = remember(dateText) {
        val dateFormat = java.text.SimpleDateFormat("dd-MM-yyyy", java.util.Locale.getDefault())
        try {
            val date = dateFormat.parse(dateText)
            date != null && date.before(java.util.Date())
        } catch (e: Exception) {
            false
        }
    }
    var showFutureWarning by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = DarkBackgroundColor)
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Let's Find Out Your Real Age",
                color = Color.White,
                modifier = Modifier.padding(top = 32.dp, bottom = 16.dp),
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Light
            )
            BodySection(
                modifier = Modifier,
                dateText = dateText,
                onClick = { onClick() }
            )
            if (showFutureWarning) {
                Text(
                    text = "Please select a date from the past.",
                    color = Color.Red,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            CalculateButton(
                modifier = Modifier.padding(bottom = 16.dp),
                enabled = isDateValid
            ) {
                if (isDateValid) {
                    onClickCalc()
                } else {
                    showFutureWarning = true
                }
            }
        }
    }
}
@Composable
fun BodySection(modifier: Modifier = Modifier,dateText:String,onClick: () -> Unit) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
        .clip(RoundedCornerShape(30.dp))

        .background(color = DarkContentColor),
        horizontalAlignment = Alignment.CenterHorizontally){

        Spacer(modifier = Modifier.height(30.dp))

        Text (
            text  = "date of birth".uppercase(),
            color = DarkTextColor,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Light
        )

        Spacer(modifier = Modifier.height(30.dp))

        DatePickerButton(onClick = {
            onClick()
        }, dateText = dateText)

        Text(
            modifier = Modifier.padding(35.dp),
            text = shortDescription,
            color = Color.White,
            fontSize = 13.sp,
            style = MaterialTheme.typography.bodySmall
        )
    }
}


@Composable
fun DatePickerButton( onClick : () -> Unit,dateText:String ) {
    val context = LocalContext.current
    Row(modifier = Modifier
        .clip(RoundedCornerShape(18.dp))
        .background(color = DarkForegroundColor)
        .clickable(interactionSource = remember{MutableInteractionSource()},
            indication = ripple()){
            // Handle the click event for date picker
            onClick()
        },
        verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = dateText,
            color = Color.White,
            style = MaterialTheme.typography.bodyMedium,
        )
        Image(painter = painterResource(id = com.uw.age_calculator.R.drawable.event),
            contentDescription = "Pick Your Birth Date")

        Spacer(modifier = Modifier.width(18.dp))
    }
}

@Composable
fun CalculateButton(modifier:Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit){
    Button(
        modifier = modifier, onClick = {
            onClick()
        },
        enabled = enabled,
        colors = ButtonColors(
            contentColor = Color.White, containerColor = AccentColor, disabledContentColor = DarkForegroundColor, disabledContainerColor = DarkContentColor)) {
            Icon(
                painter = painterResource(id = com.uw.age_calculator.R.drawable.arrow_forward_24px),
                contentDescription = "Calculate Age"
            )

        }
}