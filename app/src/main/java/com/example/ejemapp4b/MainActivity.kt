package com.example.ejemapp4b

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ejemapp4b.ui.theme.EjemApp4BTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjemApp4BTheme {
                Surface {
                    MessageCard(
                        msg = Message("Lexi", "Hey, take a look at Jetpack Compose, it`s great")
                    )
                }
            }

        }
        }
    }

data class Message(val author: String, val body: String)

@Composable
fun MessageCard (msg : Message){

Row (modifier = Modifier.padding(all = 20.dp)){//Padding separa los componentes hacia adentro a diferencia
    //Del margin(que ya casi no se usa) que lo separa hacia afuera
    Image(
        painter = painterResource(R.drawable.coca),
        contentDescription = "coca",
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .border(3.dp, MaterialTheme.colorScheme.error, CircleShape)
    )

    Spacer(modifier = Modifier.width(15.dp))
    Column{
        Spacer(modifier = Modifier.height(10.dp))
        Text(
             msg.author,
            color = MaterialTheme.colorScheme.secondary,// la coma es ahuevo para separar las modificaciones
            style = MaterialTheme.typography.titleLarge
        )
        // animateContentSize cambiará el tamaño de la superficie gradualmente

        Spacer(modifier = Modifier.height(10.dp))
        Surface(shape = MaterialTheme.shapes.medium, shadowElevation = 5.dp){
            Text(text = msg.body,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(all = 4.dp))
            // style = MaterialTheme.typography.bodyMedium )
            // animateContentSize cambiará el tamaño de la superficie gradualmente

        }
    }
}
}

//El preview solo se puede aplicar a funciones con el composable
//Y solo se puede con funciones que no reciban parametros
//El preview no se ejecuta en el telefono o el codigo principal como tal
//Esto del light mode no hace nada ahprita, ya q el cambio de color lo hace autom. el cel dependiendo del modo que tienes

@Composable
fun PreviewMessageCard() {
    EjemApp4BTheme {
        Surface {
            MessageCard(
                msg = Message("Lexi", "Hey, take a look at Jetpack Compose, it`s great")
            )
        }
    }
}

/*
@Preview(name = "Light Mode")
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)

 */

    @Preview()
    @Composable
    fun PreviewMessageCard2() {
        EjemApp4BTheme {
            Surface {
                MessageCard(
                    msg = Message("Lexi", "Hey, take a look at Jetpack Compose, it`s great")
                )
            }
        }
    }




