package com.example.compose2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.os.MessageCompat
import com.example.compose2.ui.theme.Compose2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

//            Text("Hello Android")
//            MessageCard(Message("Android", "Jetpack Compose"))
//            CounterCard()
        }
    }
}

data class Message(val author: String, val body: String)






@Composable
fun MessageCard(msg: Message) {

    Row(modifier = Modifier.padding(all = 8.dp)) {
        Image(
            painter = painterResource(R.drawable.logogoogle),
            contentDescription = "Google Logo",
            modifier = Modifier.size(40.dp).clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))




        Column {
            Text(
                text = "Hello ${msg.author}!"
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = msg.body
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMessageCard(){
    MessageCard(Message("Android", "Jetpack Compose"))
}

@Composable
fun CounterCard(){
//    var count = remember { mutableStateOf(0) }
    var counter by remember { mutableStateOf(0) }
    Column (modifier = Modifier.fillMaxSize()
    , horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
    Text(text = "$counter", fontSize = 172.sp)
        Button(onClick = { counter++ }) {
            Text(text = "Add")

        }

        Button(onClick = { counter-- }) {
            Text(text = "Remove")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterCardPreview(){
    CounterCard()
}






//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Compose2Theme {
//        Greeting("Android")
//    }
//}