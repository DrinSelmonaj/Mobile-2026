package com.example.ushtrimi_2

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ushtrimi_2.navigation.AppNavigation
import com.example.ushtrimi_2.reusableCoomposable.ReusableInputFiled
import com.example.ushtrimi_2.ui.theme.Ushtrimi_2Theme
import com.example.ushtrimi_2.utlis.validateUser
import java.time.format.TextStyle

class MainActivity : ComponentActivity() {

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val action = intent?.action
        val category = intent?.categories?.firstOrNull()?:""
        val data = intent?.getStringExtra(Intent.EXTRA_TEXT)

        //receviging Image from other apps

        //val imageUri = IntentCompat.getParcelableExtra(intent, Intent.EXTRA_STREAM, Uri::class.java)
        val imageContent   = intent.getParcelableExtra<Uri>(Intent.EXTRA_STREAM)


        Log.d(TAG,"action: "+ action + "\n" +
                "Category: "+category +"\n" +
                "data: " + imageContent)
        setContent {
            Ushtrimi_2Theme {
                AppNavigation()
            }
        }
    }


    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG, "onSaveInstanceState called.....")
    }


    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "OnDestroy called")

    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "OnStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "OnResume called")

    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "OnPause called")

    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "OnStop called")
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
    )

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Ushtrimi_2Theme {
        Greeting("Android")
    }
}

/** Stateful wrapper: owns the Login state and passes it down to the stateless [LoginScreen]. */
@Composable
fun LoginRoute(
    innerPadding: PaddingValues,
    onLoginSuccessfully: () -> Unit,
    onSignUpClick: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }
    var showErrorAlert by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LoginScreen(
        innerPadding = innerPadding,
        email = email,
        password = password,
        showPassword = showPassword,
        onEmailChange = { email = it },
        onPasswordChange = { password = it },
        onShowPasswordChange = { showPassword = it },
        onLoginClick = {
            if (validateUser(email = email, password = password)) {
                Toast.makeText(
                    context, "Email and password from user are correct", Toast.LENGTH_LONG
                ).show()
                onLoginSuccessfully()
            } else {
                showErrorAlert = true
            }
        },
        onSignUpClick = onSignUpClick
    )

    if (showErrorAlert) {
        AlertDialog(
            title = { Text(text = "Something went wrong") },
            text = { Text(text = "Please check your email  or password ") },
            onDismissRequest = { showErrorAlert = false },
            confirmButton = {
                TextButton(onClick = { showErrorAlert = false }) { Text(text = "Ok") }
            },
            dismissButton = {
                TextButton(onClick = { showErrorAlert = false }) { Text(text = "Cancel") }
            }
        )
    }
}

/** Stateless: everything comes in as parameters, events go out as lambdas. */
@Composable
fun LoginScreen(
    innerPadding: PaddingValues,
    email: String,
    password: String,
    showPassword: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onShowPasswordChange: (Boolean) -> Unit,
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensionResource(R.dimen.default_padding))
        ) {
            Image(
                painter = painterResource(R.drawable.ic_lock),
                contentDescription = "",
                modifier = Modifier.size(100.dp)
            )

            Text(
                text = stringResource(R.string.welcome_back),
                style = MaterialTheme.typography.headlineLarge
            )

            ReusableInputFiled(
                value = email,
                event = onEmailChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                label = stringResource(R.string.email)
            )

            ReusableInputFiled(
                value = password,
                event = onPasswordChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = if (showPassword) VisualTransformation.None
                else PasswordVisualTransformation(),
                label = stringResource(R.string.password)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(checked = showPassword, onCheckedChange = onShowPasswordChange)
                Text(text = "Show password")
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = onLoginClick,
                    modifier = Modifier.weight(1f),
                    enabled = email.isNotBlank() && password.isNotBlank()
                ) {
                    Text(text = stringResource(R.string.login))
                }
                OutlinedButton(
                    onClick = onSignUpClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "Sign Up")
                }
            }
        }
    }
}
