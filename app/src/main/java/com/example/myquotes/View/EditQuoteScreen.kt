package com.example.myquotes.View

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myquotes.Model.Repository.FirebaseRepository
import com.example.myquotes.Model.data.Quote

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditQuoteScreen(navController: NavController,quote: Quote) {

    var editQuote by remember { mutableStateOf(quote.quote) }
    var book by remember { mutableStateOf(quote.book) }
    var author by remember { mutableStateOf(quote.author) }
    var page by remember { mutableStateOf(quote.page) }
    val context = LocalContext.current

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Edit Note") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6200EE), titleContentColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .padding(horizontal = 14.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {

            OutlinedTextField(
                value = editQuote,
                onValueChange = { editQuote = it },
                shape = RoundedCornerShape(12.dp),
                label = { Text("Enter Your Note") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = book,
                onValueChange = { book = it },
                shape = RoundedCornerShape(12.dp),
                label = { Text("Enter the Title") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = author,
                onValueChange = { author = it },
                shape = RoundedCornerShape(12.dp),
                label = { Text("Enter A Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = page,
                onValueChange = { page = it },
                shape = RoundedCornerShape(12.dp),
                label = { Text("Enter the Date") },
                modifier = Modifier.fillMaxWidth()
            )





            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                FirebaseRepository.updateQuote(Quote(quote.id, editQuote, book, author, page))
                navController.popBackStack()
                Toast.makeText(context, "Notes Updated ", Toast.LENGTH_SHORT).show()
            }, modifier = Modifier.fillMaxWidth()) {
                Text("Update")
            }
        }

    }

}