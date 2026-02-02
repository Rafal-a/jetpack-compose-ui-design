package com.example.learningandroid



import android.os.Bundle
import android.widget.Toast

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningandroid.ui.theme.BlueoColor
import com.example.learningandroid.ui.theme.LearningAndroidTheme
import com.example.learningandroid.ui.theme.Typography
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(paddingValues = innerPadding)

                }
            }
        }
    }
}


@Composable
fun LoginScreen(paddingValues: PaddingValues) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwrodVisibility by remember { mutableStateOf(false) }

    val context = LocalContext.current.applicationContext

    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }

    Column( modifier = Modifier.fillMaxSize()
        .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Login", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold)

        Spacer(modifier = Modifier.padding(16.dp))

        Image(painter = painterResource(R.drawable.potatoe), contentDescription = "logo",)

        Spacer(modifier = Modifier.padding(16.dp))
        TextField(value = email,
            onValueChange = { email = it },
            label = { Text(emailError.ifEmpty { "Email" },
                    color = if (emailError.isNotEmpty()) Color.Red else Color.Black)
                    },
            leadingIcon = {
                Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Email")
            },
            shape = RoundedCornerShape(16.dp,),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,

            )
)
        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(passwordError.ifEmpty { "Password" },
            color = if (passwordError.isNotEmpty()) Color.Red else Color.Black) },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = "Password")
            },
            visualTransformation = if(passwrodVisibility) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
               val image = if(passwrodVisibility) Icons.Default.Visibility else Icons.Default.VisibilityOff

                Icon(imageVector = image, contentDescription = "Password Visibility",
                modifier = Modifier.clickable { passwrodVisibility = !passwrodVisibility })


            },
            shape = RoundedCornerShape(16.dp,),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            )


        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            emailError = if (email.isBlank()) "Email is required" else ""
            passwordError = if (password.isBlank()) "Password is required" else ""
            if (emailError.isEmpty() && passwordError.isEmpty()){
                Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
            }
        },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
            colors= ButtonDefaults.buttonColors(
                containerColor = BlueoColor,
                contentColor = Color.White
            )
            ) {
            Text("Login")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(text="Forgot Password",
            color = Color.Gray,
            modifier = Modifier.clickable {
                // handle forgot password
                Toast.makeText(context, "Forgot Password", Toast.LENGTH_SHORT).show()

            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row() {
            Text(text="Not a member?",
                color = Color.Gray,
            )
            Text(text="sign up",
                color = Color.Blue,
                modifier = Modifier.clickable {
                    // handle forgot password
                    Toast.makeText(context, "signing up", Toast.LENGTH_SHORT).show()

                }
            )
        }



    }// column

}
