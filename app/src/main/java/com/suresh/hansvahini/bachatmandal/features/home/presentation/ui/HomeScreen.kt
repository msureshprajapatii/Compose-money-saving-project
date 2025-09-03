package com.suresh.hansvahini.bachatmandal.features.home.presentation.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource
import com.suresh.hansvahini.bachatmandal.core.utils.DateUtils
import com.suresh.hansvahini.bachatmandal.core.utils.formatAmount
import java.util.Calendar

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            //.background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        TopSummaryCard()
        Spacer(modifier = Modifier.height(16.dp))
        TotalInstalmentsCard()
        Spacer(modifier = Modifier.height(16.dp))
        UpcomingEmiCard()
    }
}

@Composable
fun TotalInstalmentsCard() {
    val cardColor = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onSurface

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = localizedStringResource(R.string.total_installment_paid),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = textColor
                )
            )

            Text(
                text = "(₹10,000 x 12) = ${formatAmount(12000.0)}",
                fontSize = 14.sp,
                color = textColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = localizedStringResource(R.string.total_interest_paid) +
                        " = ${formatAmount(230.0)}",
                fontSize = 14.sp,
                color = textColor
            )

            Text(
                text = localizedStringResource(R.string.total_deposit) +
                        " = ${formatAmount(12230.0)}",
                fontSize = 14.sp,
                color = textColor
            )

            Divider(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = textColor
            )

            Text(
                text = localizedStringResource(R.string.my_total_saving),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = textColor
                )
            )

            Text(
                text = localizedStringResource(R.string.total_saving_hint),
                fontSize = 12.sp,
                color = textColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = formatAmount(12253.0),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

@Composable
fun TopSummaryCard() {
    val cardColor = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onSurface
    //MaterialTheme.colorScheme.onPrimary


    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        shape = RoundedCornerShape(0.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            SummaryItem(
                label = localizedStringResource(R.string.total_fund),
                value = formatAmount(796000.0),
                valueColor = textColor
            )
            HorizontalDivider(
                color = Color.White.copy(alpha = 0.4f),
                thickness = 1.dp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            SummaryItem(
                label = localizedStringResource(R.string.total_interest),
                value = formatAmount(40000.0),
                valueColor = textColor
            )
            HorizontalDivider(
                color = Color.White.copy(alpha = 0.4f),
                thickness = 1.dp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            SummaryItem(
                label = localizedStringResource(R.string.total_corpus),
                value = formatAmount(835000.0),
                valueColor = textColor
            )
        }
    }
}

@Composable
fun SummaryItem(label: String, value: String, valueColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = valueColor, fontSize = 16.sp)
        Text(value, fontWeight = FontWeight.Bold, color = valueColor, fontSize = 20.sp)
    }
}

@Composable
fun UpcomingEmiCard() {
    val cardColor = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onSurface

    val currentDate = remember { DateUtils.getDateFormat() }
    val today = remember { Calendar.getInstance().get(Calendar.DAY_OF_MONTH) }
    val showPayButton = today in 1..30

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    localizedStringResource(R.string.upcoming_emi_details),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.weight(1f),
                    color = textColor
                )
                Text(
                    currentDate,
                    style = MaterialTheme.typography.labelMedium,
                    color = textColor
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "➤ ${localizedStringResource(R.string.regular_emi)} = ${formatAmount(1000.0)}",
                fontSize = 14.sp,
                color = textColor
            )
            Text(
                "➤ ${localizedStringResource(R.string.loan_emi)} = ${formatAmount(15000.0)}",
                fontSize = 14.sp,
                color = textColor
            )
            Text(
                "➤ ${localizedStringResource(R.string.monthly_interest)} = ${formatAmount(210.0)}",
                fontSize = 14.sp,
                color = textColor
            )

            Spacer(modifier = Modifier.height(12.dp))
            Divider(thickness = 1.dp)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "${localizedStringResource(R.string.total_emi)} = ${formatAmount(16210.0)}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )

            if (showPayButton) {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { /* Handle payment */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(
                        localizedStringResource(R.string.pay_now),
                        style = MaterialTheme.typography.titleMedium.copy(color = Color.White)
                    )
                }
            }
        }
    }
}