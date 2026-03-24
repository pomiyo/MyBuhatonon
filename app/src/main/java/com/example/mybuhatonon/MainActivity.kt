package com.example.mybuhatonon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mybuhatonon.ui.theme.MyBuhatononTheme
import com.example.mybuhatonon.viewmodel.NoteViewModel
import com.example.mybuhatonon.viewmodel.NoteViewModelFactory
import com.example.mybuhatonon.views.NoteScreen

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            // Access the database instance and DAO
            val database = DatabaseProvider.getDatabase(applicationContext)
            val noteDao = database.noteDao()

            // Create the ViewModel
            val viewModel: NoteViewModel = viewModel(
                factory = NoteViewModelFactory(noteDao)
            )

            MyBuhatononTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(title = { Text("My Buhatons") })
                    },
                    content = { padding ->
                        Column(modifier = Modifier.padding(padding)) {
                            NoteScreen(viewModel = viewModel)
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyBuhatononTheme {
        Greeting("Android")
    }
}