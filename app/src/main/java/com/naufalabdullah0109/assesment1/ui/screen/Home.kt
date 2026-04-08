package com.naufalabdullah0109.assesment1.ui.screen

import android.content.Context
import android.content.Intent
import android.os.Message
import android.text.Layout
import android.text.method.TextKeyListener
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.naufalabdullah0109.assesment1.R
import com.naufalabdullah0109.assesment1.data.Characters
import com.naufalabdullah0109.assesment1.data.DataProfile
import com.naufalabdullah0109.assesment1.data.Zodiak
import com.naufalabdullah0109.assesment1.data.getZodiak
import com.naufalabdullah0109.assesment1.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun homeDetail(navController: NavHostController){
    Scaffold(
        topBar ={
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.app_name))
                },
                actions = {
                    IconButton(onClick = {navController.navigate(Screen.Profile.route)}) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = /*stringResource(R.)*/ "Account",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Habit(Modifier.padding(innerPadding))
    }
}
@Composable
fun Habit(modifier: Modifier = Modifier){
    var personZodiak : Zodiak = getZodiak(DataProfile.date, DataProfile.bulan)
    val context = LocalContext.current
    val message = stringResource(R.string.app_name, personZodiak.name,personZodiak.personality, personZodiak.superiority, personZodiak.defeciency)
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = personZodiak.name.uppercase(),
            modifier = Modifier.fillMaxWidth().padding(16.dp, bottom = 0.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Black
        )
        Image(
            painter = painterResource(personZodiak.image),
            contentDescription = stringResource(R.string.leo_descriptio),
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
        )
        Text(
            text = personZodiak.personality
        )
        Text(
            text = personZodiak.superiority
        )
        Text(
            text = personZodiak.defeciency
        )
        Button(onClick = {shareIt(context, message)}) {
            Text(text = "Kirim", modifier = Modifier.padding(16.dp, 10.dp))
        }
    }

}

private fun shareIt(context: Context, message: String){
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    if (shareIntent.resolveActivity(context.packageManager) != null){
        context.startActivity(shareIntent)
    }
}