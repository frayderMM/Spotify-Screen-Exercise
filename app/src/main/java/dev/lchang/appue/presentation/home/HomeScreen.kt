package dev.lchang.appue.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter
import dev.lchang.appue.data.model.CountryModel
import dev.lchang.appue.data.model.MusicModel

val mockCountries = listOf(
    CountryModel("Colombia", 8,"https://flagcdn.com/w320/co.png"),
    CountryModel("Argentina", 1,"https://flagcdn.com/w320/ar.png"),
    CountryModel("Francia", 4,"https://flagcdn.com/w320/fr.png"),
    CountryModel("Brasil", 3,"https://flagcdn.com/w320/br.png"),
    CountryModel("Perú", 62,"https://flagcdn.com/w320/pe.png"),
    CountryModel("Uruguay", 9,"https://flagcdn.com/w320/uy.png")
)

val mockPlayList = listOf(
    MusicModel("Please Please Please", "sabrina", "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcRFqCH9YMpIizgoBSj6h0NFc6SsQlxHYjE_s5OYNK4SvwUtIXv0"),
    MusicModel("U My Everything", "drake", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQIELOtI2M2F28XeUG7G3PbgU-9slLOKv20sxrfboJGNO5nakdyFPFM7ZomuqKEn_fiHRo&usqp=CAU"),
    MusicModel("Messy", "Lola Young", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSTXQxc2eZY1u-YTloiEsLq4y7xcoEs4nAS7gIyeZxGMKe81sUExIlLfnkjSH5qLGbSBwI&usqp=CAU"),
    MusicModel("Morena", "peso pluma & neton vega", "https://pbs.twimg.com/media/GjulFEkX0AAySPk.jpg:large"),
    MusicModel("Morena", "peso pluma & neton vega", "https://pbs.twimg.com/media/GjulFEkX0AAySPk.jpg:large"),

)

@Composable
fun HomeScreen()
{

    val a = "https://img.freepik.com/fotos-premium/patron-logotipo-spotify-brillante_1379-4919.jpg"

    Spacer(modifier = Modifier.height(200.dp))
    Column(
        modifier = Modifier.fillMaxSize().padding(0.dp).background(Color.Black),

    )
    {
        //Bienvenido a la pantalla principal
        Image(
            painter = rememberAsyncImagePainter(a),
            contentDescription = "PlayList",
            modifier = Modifier.fillMaxWidth().height(200.dp),
            contentScale = ContentScale.Crop
        )

        Text(text = "TODAY'S TOP HITS", modifier = Modifier.padding(bottom = 8.dp),
            color = Color.White,
            fontSize = 30.sp,
            )


        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn (
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Black,          // arriba
                            Color.White // abajo, un gris oscuro
                        )
                    )
                )
        ) {
            items(mockPlayList){ music ->

                Card(
                    modifier = Modifier.fillMaxSize().padding(vertical =8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    ),
                ){
                    Row(modifier = Modifier.padding(12.dp), ) {
                        Image(
                            contentDescription = music.name,
                            modifier = Modifier.size(64.dp)
                                .clip(MaterialTheme.shapes.medium),
                            contentScale = ContentScale.Crop,
                            painter = rememberAsyncImagePainter(music.imageUrl)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)){
                            Text(text = music.name, style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text(text = "Artist: ${music.artist}", color = Color.White)
                        }

                        IconButton( onClick = {}) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "More",
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }

    }
}