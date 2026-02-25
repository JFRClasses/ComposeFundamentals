package com.pjasoft.composefundamentals.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pjasoft.composefundamentals.ui.theme.ComposeFundamentalsTheme
import com.pjasoft.composefundamentals.ui.theme.primaryColor
import com.pjasoft.composefundamentals.ui.theme.superLightGray

@Composable
fun ProductItem(
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(top = 15.dp)
            .clip(RoundedCornerShape(20.dp))
    )
    {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(Color.Red)
        ) {}
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(2f)
                .background(superLightGray)
                .padding(start = 10.dp),
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "Chicken Tikke Massala",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Descripcion muy larga",
                color = Color.Black,
                fontSize = 10.sp
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 15.dp)
            ) {
                Text(
                    text = "$6.55",
                    fontWeight = FontWeight.Bold,
                    color = primaryColor,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "rating",
                    tint = primaryColor
                )
                Text(
                    text = "4.4"
                )

            }
        }
    }
}

@Preview()
@Composable
fun ProductItemPreview(){
    ComposeFundamentalsTheme() {
        ProductItem()
    }
}