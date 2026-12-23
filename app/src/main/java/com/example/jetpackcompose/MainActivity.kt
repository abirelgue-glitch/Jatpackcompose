package com.example.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.ui.theme.JetpackcomposeTheme
import com.example.jetpackcompose.composantes.Text
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackcomposeTheme {
                Compteur()
                Row(Modifier.padding(top = 20.dp)) {
                Text( "Hello Everyone" , size=20)}
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }*/
            }
        }
    }
}


@Composable
fun PerCompose(nom: String = "", age: Int = 18) {
    Text(
        text = "Hello $nom",
        color = Color.Red ,
        modifier = Modifier.padding(50.dp)

    )

}


@Composable
fun Compteur() {
    /*var res = ""
    for (i in 0..100){
        res +=i.toString()

    }*/
    var listN = arrayListOf<String>("asmae" , "wissal" , "sabrina")
    Text(
        text = " $listN[0]",
        color = Color.Blue ,
        modifier = Modifier.padding(50.dp)

    )
}





