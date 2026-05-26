package com.example.goaltracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.goaltracker.ui.theme.bg
import com.example.goaltracker.ui.theme.signin

class Dashboard : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Dashboardbody()
        }
    }
}

@Composable
fun Dashboardbody() {
    Column(modifier = Modifier.background(bg)) {
    Column(modifier = Modifier.fillMaxSize().padding(10.dp)) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                verticalAlignment = Alignment.CenterVertically

            ) {
                Text(
                    text = "My Goals", style = TextStyle(
                        color = Color(246, 250, 253),
                        textAlign = TextAlign.Left,
                        fontWeight = FontWeight.W600,
                        fontSize = 30.sp

                    )
                )
                Spacer(modifier = Modifier.width(100.dp))
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Spacer(modifier = Modifier.width(20.dp))
                    Icon(
                        painter = painterResource(R.drawable.baseline_search_24),
                        contentDescription = null,
                        tint = signin,
                        modifier = Modifier.size(36.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(20.dp))

                    Icon(
                        painter = painterResource(R.drawable.baseline_notifications_none_24),
                        contentDescription = null,
                        tint = signin,
                        modifier = Modifier.size(36.dp)

                    )
                }
            }
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(74, 127, 167)
                    ),
                    modifier = Modifier
                        .height(100.dp)
                        .width(200.dp)
                        .weight(1f)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "59%", style = TextStyle(
                                fontSize = 20.sp
                            )
                        )
                        Text(
                            text = "Total Progress", style = TextStyle(
                                fontSize = 20.sp
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.width(20.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(74, 127, 167)
                    ),
                    modifier = Modifier
                        .height(100.dp)
                        .width(200.dp)
                        .weight(1f),
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(10.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "5 days", style = TextStyle(
                                fontSize = 20.sp
                            )
                        )
                        Text(
                            text = "Current Streak", style = TextStyle(
                                fontSize = 20.sp
                            )
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(15.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Active Goals", style = TextStyle(
                        fontSize = 30.sp,
                        color = Color(246, 250, 253),
                        fontWeight = FontWeight.W600
                    )
                )
            }
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(74, 127, 167)
                ),
                modifier = Modifier.fillMaxWidth()
                    .padding(10.dp)
                    .height(500.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                }
            }
        }
    }
    }
}
@Preview
@Composable
fun DashboardPreview(){
    Dashboardbody()
}
