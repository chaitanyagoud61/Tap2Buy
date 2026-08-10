package `in`.chaitanya.tap2buy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import `in`.chaitanya.tap2buy.presentation.CurvedPathInColumn
import `in`.chaitanya.tap2buy.presentation.CustomExpand
import `in`.chaitanya.tap2buy.presentation.CustomView
import `in`.chaitanya.tap2buy.presentation.CustomsubmitButton
import `in`.chaitanya.tap2buy.presentation.ExpandableCardDemo
import `in`.chaitanya.tap2buy.presentation.Login
import `in`.chaitanya.tap2buy.ui.theme.Tap2BuyTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            Tap2BuyTheme {
                val navController = rememberNavController()

                NavHost(navController,startDestination ="login"){
                    composable("login"){
                        Login()
                        //CurvedPathInColumn()
                        //CustomExpand()
                        //CustomsubmitButton()
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Tap2BuyTheme {
        val navController = rememberNavController()
        NavHost(navController,startDestination ="fetchUsers"){
            composable("fetchUsers"){

            }
        }
    }
}