package com.pjasoft.composefundamentals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pjasoft.composefundamentals.components.ProductItem
import com.pjasoft.composefundamentals.models.productList
import com.pjasoft.composefundamentals.ui.theme.ComposeFundamentalsTheme
import com.pjasoft.composefundamentals.ui.theme.primaryColor

// 1 . ACtivity: Cualquier pantalla 1 XML Fragments
// Ciclo de Vida onCreate, onStart, onResume, onStop,
// Base de datos local
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Lambdas
        setContent {
            ComposeFundamentalsTheme{
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyComplexLayout(innerPadding)
                }
            }
        }
    }
}

// Componentes --- FUNCIONES
// COmponente -- Funcion EN COMPONENTES!!! MAYUSCULA

@Composable
fun MyColumn(){
    // 1. Column Opt + Enter Alt + Enter
    // Modifier -> Agregar estilos
    // Sobrecarga de metodos??
    /*
    *
    * class Persona{
    *
    *   fun hablar(){
    *       println("Hola")
    *   }
    *
    *   fun hablar(name:String){
    *       println("Hola soy $name")
    *   }
    *
    *   persona.hablar("Juan")
    * }
    *   sp
    * */
    // Patron de Diseño Builder ---> Construir objetos complejos a traves de metodos
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Magenta)
            .padding(vertical = 30.dp, horizontal = 15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Hola mundo 1",
            modifier = Modifier
                .padding(top = 30.dp)
                .background(Color.DarkGray)
                .padding(30.dp),
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Hola mundo 2",
            modifier = Modifier
                .padding(top = 30.dp)
                .background(Color.LightGray)
                .padding(30.dp),
            color = Color.Black,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Hola mundo 3",
            modifier = Modifier
                .padding(top = 30.dp)
                .background(Color.Black)
                .padding(30.dp),
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun MyRow(){
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Magenta),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ){
        Text(
            text = "Hola mundo 1",
            modifier = Modifier
                .padding(top = 30.dp)
                .background(Color.DarkGray)
                .padding(30.dp),
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

    }
}

//SOLO FUNCIONA EN LOS BOX
@Composable
fun MyBox(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Hola mundo",
            modifier = Modifier.align(Alignment.TopCenter)
        )
        Text(
            text = "asdasfasf",
            modifier = Modifier.align(Alignment.BottomEnd)
        )
        Text(
            text = "ssss",
            modifier = Modifier.align(Alignment.CenterStart)
        )
    }
}

@Composable
fun MyComplexLayout(innerPadding : PaddingValues){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(innerPadding)
            .padding(horizontal = 15.dp, vertical = 30.dp)
    ) {
        // 1. Header
        // Regla en Compose: UTILIZA LA MENOR CANTIDAD DE LAYOUTS QUE PUEDAS
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Foody",
                modifier = Modifier
                    .weight(1f)
            ) //Tamaños de pantalla
            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(30.dp)
                    .background(Color.Red)

            ) { }
            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(30.dp)
                    .background(Color.Red)
            ) { }
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .background(Color.Red)
            ) { }
        }

        OutlinedTextField(
            value = "",
            onValueChange = {

            },
            modifier = Modifier
                .padding(top = 30.dp)
                .fillMaxWidth()
                .height(50.dp)
                .clip(CircleShape)
                .background(Color.White),
            placeholder = {
                Text(
                    text = "Busca un producto..."
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar"
                )
            }
        )

        Box(
            modifier = Modifier
                .padding(top=30.dp)
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Hola como estan todos",
                color = Color.White,
            )
        }

        val categories = listOf("Todas","Mexicana","Americana","Italiana","Francesa")
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 30.dp)
        ) {
            items(categories){ category ->
                Text(
                    category,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .clip(CircleShape)
                        .background(Color.Yellow)
                        .padding(10.dp)
                )
            }
        }

        // Product Item
        LazyVerticalGrid(
            columns = GridCells.Fixed(2)
        )  {
            items(productList){ product ->
                ProductItem(product)
            }
        }
    }
}


// React, Vue, Angular, Flutter, React Native, Jetpack Compose, SwiftUI
// Programar utilizando componentes!!!!!!
// Programacion Imperativa --> Linea por linea
// Programacion Declarativa --> Declarando lo que necesitas!!
@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun GreetingPreview() {
    ComposeFundamentalsTheme {
        MyComplexLayout(
            innerPadding = PaddingValues(10.dp)
        )
    }
}