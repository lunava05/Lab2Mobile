package com.example.lab2mobile.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2mobile.R
import com.example.lab2mobile.Artwork
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.dimensionResource
import com.example.lab2mobile.ui.theme.Background

val artworks = listOf(
    Artwork(
        imageID = R.drawable.rembrandt_pohishhenie_evropy,
        titleID = R.string.title1,
        authorID = R.string.author1
    ),
    Artwork(
        imageID = R.drawable.mark_shagal_nad_gorodom,
        titleID = R.string.title2,
        authorID = R.string.author2
    ),
    Artwork(
        imageID = R.drawable.dzhon_uoterhaus_ledi_iz_shalot,
        titleID = R.string.title3,
        authorID = R.string.author3
    )
)
@Preview
@Composable
fun ArtSpaceScreen(){

    val configuration = LocalConfiguration.current

    var currentIndex by rememberSaveable{
        mutableStateOf(0)
    }
    val artwork = artworks[currentIndex]

    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE){
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.SpaceBetween) {
            Row(modifier = Modifier
                .weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically

            ) {
                Image(
                    painter = painterResource(artwork.imageID),
                    contentDescription = stringResource(artwork.titleID),
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f),
                    contentScale = ContentScale.Fit
                )

                ArtworkText(artwork, modifier = Modifier.weight(0.7f))
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_medium)))
            ArtworkButtons(
                currentIndex,
                artworks.size,
                onPrevious = {currentIndex--},
                onNext = {currentIndex++}
            )
        }
    }
    else {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(dimensionResource(R.dimen.padding_medium)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(artwork.imageID),
                contentDescription = stringResource(artwork.titleID),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(dimensionResource(R.dimen.padding_medium)),
                contentScale = ContentScale.Fit


            )
            ArtworkText(artwork)
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_medium)))

            ArtworkButtons(
                currentIndex,
                artworks.size,
                onPrevious = {currentIndex--},
                onNext = {currentIndex++}
            )
        }
    }
}

@Composable
fun ArtworkText(artwork: Artwork, modifier: Modifier= Modifier){
    Column(modifier = Modifier.background(Background), horizontalAlignment = Alignment.CenterHorizontally,) {
        Text(
            text = stringResource(artwork.titleID),
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_small)))
        Text(
            text = stringResource(artwork.authorID),
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Composable
fun ArtworkButtons(
    currentIndex: Int,
    artworksSize: Int,
    onPrevious: ()->Unit,
    onNext: ()->Unit
){

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = onPrevious,
            enabled = currentIndex > 0
        ) {
            Text(text = stringResource(R.string.previous))
        }
        Button(
            onClick = onNext,
            enabled = currentIndex < artworksSize-1
        ) {
            Text(text = stringResource(R.string.next))
        }
    }
}
