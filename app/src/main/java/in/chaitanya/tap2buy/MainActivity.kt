package `in`.chaitanya.tap2buy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import `in`.chaitanya.tap2buy.data.UserListViewModel
import `in`.chaitanya.tap2buy.presentation.FetchUsers
import `in`.chaitanya.tap2buy.presentation.HomeScreen
import `in`.chaitanya.tap2buy.ui.theme.Tap2BuyTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Must precede enableEdgeToEdge(): that touches window.decorView, which inflates the
        // decor under the splash theme before postSplashScreenTheme can be applied.
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            Tap2BuyTheme {
                val navController = rememberNavController()
                val userListViewModel:UserListViewModel = hiltViewModel()
                NavHost(navController,startDestination ="fetchUsers"){
                    composable("fetchUsers"){
                        HomeScreen(userListViewModel)
                    //FetchUsers(userListViewModel)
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
        val userListViewModel:UserListViewModel = hiltViewModel()
        NavHost(navController,startDestination ="fetchUsers"){
            composable("fetchUsers"){
                FetchUsers(userListViewModel)
            }
        }
    }
}