package com.example.baitaptuan04_thuchanh02.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.baitaptuan04_thuchanh02.R
import com.example.baitaptuan04_thuchanh02.model.OnboardPage

@Composable
fun OnboardScreen(navController: NavController) {
    val pages = listOf(
        OnboardPage(
            R.drawable.img_1,
            "Easy Time Management",
            "With management based on priority and daily tasks, it will give you convenience in managing and determining the tasks that must be done first."
        ),
        OnboardPage(
            R.drawable.img_2,
            "Increase Work Effectiveness",
            "Time management and the determination of more important tasks will give your job statistics better and always improve."
        ),
        OnboardPage(
            R.drawable.img_3,
            "Reminder Notification",
            "The advantage of this application is that it also provides reminders for you so you don't forget to keep doing your assignments well and according to the time you have set."
        )
    )

    var pageIndex by remember { mutableStateOf(0) }
    val current = pages[pageIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(id = current.imageRes),
            contentDescription = current.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(8.dp)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = current.title,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = current.description,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        if (pageIndex == 0) {
            Button(
                onClick = { pageIndex++ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Next")
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { pageIndex-- },
                    modifier = Modifier.width(100.dp)
                ) {
                    Text("Back")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (pageIndex < pages.lastIndex) pageIndex++
                        else navController.navigate("home")
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (pageIndex == pages.lastIndex) "Get Started" else "Next")
                }
            }
        }
    }
}
