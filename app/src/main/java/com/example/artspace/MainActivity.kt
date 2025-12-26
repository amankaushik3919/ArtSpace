package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                ArtSpaceLayOut()
            }
        }
    }
}

@Composable
fun PicturesArts(
    image: Int,
){
    Surface(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp)
        .shadow(elevation = 10.dp,
            ambientColor = Color.Magenta,
            spotColor = Color.Magenta),
        color = Color.White,
        shape = RoundedCornerShape(12.dp)){
        Image(
            modifier = Modifier.fillMaxWidth().aspectRatio(1f).padding(all = 16.dp),
            painter = painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun TextLayOut(
    imageName: Int,
    imageMaker: Int,
    imageDate: Int,
) {
    Surface(modifier = Modifier
        .fillMaxWidth()
        .padding(all = 16.dp),
        color = colorResource(R.color.coolerGray),
        shape = RoundedCornerShape(8.dp)){
        Column(modifier = Modifier){
            Text(
                modifier = Modifier.padding(12.dp),
                text = stringResource(imageName),
                fontSize = 22.sp
            )
            Row(modifier = Modifier.padding(8.dp)){
                Text(
                    modifier = Modifier,
                    text = stringResource(imageMaker),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    modifier = Modifier,
                    text = stringResource(imageDate),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun ButtonForPreviousAndNextImage(onClickPrevious: () -> Unit, onClickNext: () -> Unit){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(4.dp)){
        Button(onClick = onClickPrevious, colors = ButtonDefaults.buttonColors(colorResource(R.color.teal_700))) {
            Text(
                text = stringResource(R.string.previous)
            )
        }
        Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
        Button(onClick = onClickNext, colors = ButtonDefaults.buttonColors(colorResource(R.color.teal_700))) {
            Text(
                text = stringResource(R.string.next)
            )
        }
    }
}

@Composable
fun ArtSpaceLayOut(modifier: Modifier = Modifier) {

    var a by remember { mutableStateOf(1) }

    val resImage = when(a) {
        1 -> R.drawable.the_opening_of_the_fifth_and_sixth_seals_albrecht_durer_1417_1528
        2 -> R.drawable.van_gogh_the_starry_night_1889
        3 -> R.drawable.pablo_picasso_guernica__1937_
        4 -> R.drawable.marc_chagall_la_mari_e__1950_
        5 -> R.drawable.jan_lievens_still_life_with_books__16271628_
        6 -> R.drawable.gustav_klimt_the_kiss__19071908_
        else -> R.drawable.grigoriy_myasoyedov_harvest_time__mowers___1887_
    }
    val resString = when(a){
        1 -> R.string.the_opening_of_the_fifth_and_sixth_seals_albrecht_durer_1417_1528
        2 -> R.string.van_gogh_the_starry_night_1889
        3 -> R.string.pablo_picasso_guernica__1937_
        4 -> R.string.marc_chagall_la_mari_e__1950_
        5 -> R.string.jan_lievens_still_life_with_books__16271628_
        6 -> R.string.gustav_klimt_the_kiss__19071908_
        else -> R.string.grigoriy_myasoyedov_harvest_time__mowers___1887_
    }
    val resMaker = when(a) {
        1 -> R.string.maker_of_the_opening_of_the_fifth_and_sixth_seals_albrecht_durer_1417_1528
        2 -> R.string.maker_of_van_gogh_the_starry_night_1889
        3 -> R.string.maker_of_pablo_picasso_guernica__1937_
        4 -> R.string.maker_of_marc_chagall_la_mari_e__1950_
        5 -> R.string.maker_jan_lievens_still_life_with_books__16271628_
        6 -> R.string.maker_of_gustav_klimt_the_kiss__19071908_
        else -> R.string.maker_of_grigoriy_myasoyedov_harvest_time__mowers___1887_
    }
    val resDate = when(a) {
        1 -> R.string.date_for_the_opening_of_the_fifth_and_sixth_seals_albrecht_durer_1417_1528
        2 -> R.string.date_for_van_gogh_the_starry_night_1889
        3 -> R.string.date_for_pablo_picasso_guernica__1937_
        4 -> R.string.date_for_marc_chagall_la_mari_e__1950_
        5 -> R.string.date_for_jan_lievens_still_life_with_books__16271628_
        6 -> R.string.date_for_gustav_klimt_the_kiss__19071908_
        else -> R.string.date_for_grigoriy_myasoyedov_harvest_time__mowers___1887_
    }

    Column (
        modifier = modifier
            .fillMaxSize().statusBarsPadding()
            .verticalScroll(state=rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        PicturesArts(
            image = resImage,
        )
        TextLayOut(
            imageName = resString,
            imageMaker = resMaker,
            imageDate = resDate,
        )
        ButtonForPreviousAndNextImage(
            onClickPrevious = {
                if (a > 1) {
                    a--
                }
            },
            onClickNext = {
                if (a < 7) {
                    a++
                } else {
                    a = 1
                }
            }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceLayOut()
    }
}
