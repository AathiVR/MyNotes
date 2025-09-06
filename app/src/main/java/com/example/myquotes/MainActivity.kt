package com.example.myquotes

import android.R.attr.delay
import  android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myquotes.Model.data.Quote
import com.example.myquotes.View.AddQuoteScreen
import com.example.myquotes.View.DisplayScreen
import com.example.myquotes.View.EditQuoteScreen
import com.example.myquotes.ui.theme.MyQuotesTheme
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.delay
import kotlinx.coroutines.time.delay
import kotlin.concurrent.thread
import kotlin.reflect.typeOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

   //     installSplashScreen()

        FirebaseApp.initializeApp(this)
        setContent {
            MyQuotesTheme {

                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "display") {

        composable("display") {
            DisplayScreen(navController)
        }
        composable("add") {
            AddQuoteScreen(navController)
        }
        composable(
            route = "edit/{id}/{quote}/{book}/{author}/{page}",
            arguments = listOf(
                navArgument("id") { type = NavType.StringType },
                navArgument("quote") { type = NavType.StringType },
                navArgument("book") { type = NavType.StringType },
                navArgument("author") { type = NavType.StringType },
                navArgument("page") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val args = backStackEntry.arguments!!
            EditQuoteScreen(
                navController, Quote(
                    id = args.getString("id") ?: "",
                    quote = args.getString("quote") ?: "",
                    book = args.getString("book") ?: "",
                    author = args.getString("author") ?: "",
                    page = args.getString("page") ?: ""

                )
            )

        }
    }

}
