package com.example.goaltracker.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.goaltracker.R
import com.example.goaltracker.repo.UserRepoImplementation
import com.example.goaltracker.ui.theme.bg
import com.example.goaltracker.ui.theme.signin
import com.example.goaltracker.viewModel.UserViewModel

class ForgotPassword : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ForgotPasswordBody()
        }
    }
}

@Composable
fun ForgotPasswordBody() {

    val userViewModel = remember {
        UserViewModel(UserRepoImplementation())
    }

    var email by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current
    val activity = context as Activity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {

        Spacer(modifier = Modifier.height(100.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(50.dp),
                alignment = Alignment.Center
            )
        }

        Text(
            text = "Forgot Password",
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            style = TextStyle(
                color = signin,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Enter your registered email address.",
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            style = TextStyle(
                color = Color.White,
                textAlign = TextAlign.Center
            )
        )

        Spacer(modifier = Modifier.height(25.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            placeholder = {
                Text("abc@gmail.com")
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                unfocusedIndicatorColor = Color.Transparent,
                unfocusedContainerColor = Color.White.copy(alpha = 0.5f),
                focusedContainerColor = Color.White.copy(alpha = 0.5f),
                focusedIndicatorColor = Color.Blue,
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        ElevatedButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = Color(0, 144, 255),
                contentColor = Color.White
            ),
            onClick = {

                if (email.isBlank()) {
                    Toast.makeText(
                        context,
                        "Please enter your email",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@ElevatedButton
                }

                userViewModel.forgetPassword(email) { success, msg ->

                    Toast.makeText(
                        context,
                        msg,
                        Toast.LENGTH_LONG
                    ).show()

                    if (success) {
                        val intent = Intent(context, Login::class.java)
                        context.startActivity(intent)
                        activity.finish()
                    }
                }
            }
        ) {
            Text("Send Reset Link")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Row(
            modifier = Modifier.padding(10.dp)
        ) {

            Text(
                text = "Remember your password? ",
                style = TextStyle(
                    color = Color.White
                )
            )

            Text(
                text = "Sign In",
                modifier = Modifier.clickable {

                    val intent = Intent(context, Login::class.java)
                    context.startActivity(intent)
                    activity.finish()
                },
                style = TextStyle(
                    color = signin,
                    textDecoration = TextDecoration.Underline
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ForgotPasswordPreview() {
    ForgotPasswordBody()
}