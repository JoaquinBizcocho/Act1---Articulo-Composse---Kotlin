package com.example.holamundonuevo


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.holamundonuevo.ui.theme.HolaMundoNuevoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolaMundoNuevoTheme {

        }


    }
}
}

//--------------------------------------------------------------------------

//Hola mundo conectar dispositivo android
/*
@Composable
fun GreetingText(message: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Yellow),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(id = R.drawable.imagen_mundo),
                contentDeDscription = "Mundo",
                modifier = Modifier.size(250.dp)

            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = message,
                fontSize = 55.sp,
                lineHeight = 55.sp,
                color = Color.Blue
            )
        }
    }
}
*/
//---------------------------------------------------------------------------------------------

//Actividad Articulo de Compose


/*
* Utilizamos un column para que el contenido que vaya creando se me organize verticalmente
* utilizamos fillMaxSize para que ocupe toda la pantalla
* */
@Composable
fun ArticuloComposse(){
    Column(
        modifier = Modifier
            .fillMaxSize()

    ){
        /*
        * Imagen en encabezad
        * lo cargamos desde los recursos (id = R.drawable.imagen_mundo)
        * usamos fillMaxWidth para que ocupe todo el ancho
        * usamos height aunque es opcional para darle la altura de la imagen que queremos
        * usamos contentScale = ContentScale.Crop lo que hace es que recorta la imagen proporcionalmente
        * para que se vea mejor y pueda ocupar el ancho de la pantalla sin problemas
        * */
        Image(
            painter = painterResource(id = R.drawable.imagen_mundo),
            contentDescription = "Mundo",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop

        )

        /*
        * Primer apartado de texto
        * queremos que el tamaños de la fuente sea 24sp para eso usamos fontSize
        * y queremos que tenga un padding de 16dp en los 4 lados
        * */
        Text(
            text = "Joaquin Bizcocho",
            fontSize = 24.sp,
            modifier = Modifier
                .padding(16.dp)
        )

        /*s
        * Segundo texto
        * Aqui no indicamos el tamaño de la letra
        * nos pide padding en el inicio y en el final de 16dp
        * */
        Text(
            text = "Tarea Composse",
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp)
        )

        /*
        *  tercer Texto
        * Nos indica que debemos poner un textAlign justificado
        * y que tenga un padding de 16dp por todos los lados
        * */
        Text(
            text = "fin de la tarea",
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(16.dp)
        )
    }
}

/*

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HolaMundoNuevoTheme {
        GreetingText("Hola Mundo")
    }
}

 */
/*
 Funcion que ejecuta el programa en vista previa sin tener que ejecutar el emulador
 */

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArticuloComposse()
}


//-----------------------------------------------------------------------------------------------------

















