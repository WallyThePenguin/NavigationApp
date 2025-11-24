package com.example.navigationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavigation()
            }
        }
    }
}

/* ------------ Navigation ------------ */

enum class AppScreen {
    Home,
    Contact,
    TeamDetail
}

fun getTeamImage(teamName: String): Int {
    return when {
        teamName.contains("1.") -> R.drawable.image1
        teamName.contains("2.") -> R.drawable.image2
        teamName.contains("3.") -> R.drawable.image3
        teamName.contains("4.") -> R.drawable.image4
        teamName.contains("5.") -> R.drawable.image5
        teamName.contains("6.") -> R.drawable.image6
        teamName.contains("7.") -> R.drawable.image7
        teamName.contains("8.") -> R.drawable.image8
        teamName.contains("9.") -> R.drawable.image9
        teamName.contains("10.") -> R.drawable.image10
        else -> R.drawable.profile_pic  // fallback
    }
}


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreen.Home.name
    ) {
        // HOME SCREEN
        composable(AppScreen.Home.name) {
            HomeScreen(
                onContactClick = { navController.navigate(AppScreen.Contact.name) },
                onTeamClick = { teamName ->
                    navController.navigate(AppScreen.TeamDetail.name + "/$teamName")
                }
            )
        }

        // CONTACT PAGE
        composable(AppScreen.Contact.name) {
            ContactScreen(
                onBackClick = { navController.navigateUp() }
            )
        }

        // TEAM DETAIL PAGE (new)
        composable(
            route = AppScreen.TeamDetail.name + "/{teamName}"
        ) { backStackEntry ->
            val teamName = backStackEntry.arguments?.getString("teamName") ?: ""
            TeamDetailScreen(
                teamName = teamName,
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailScreen(
    teamName: String,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(teamName) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = getTeamImage(teamName)),
                contentDescription = teamName,
                modifier = Modifier.size(200.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Team: $teamName",
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}




/* ------------ Home Screen ------------ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onContactClick: () -> Unit,
    onTeamClick: (String) -> Unit
)
{

    val teams = listOf(
        stringResource(R.string.team1),
        stringResource(R.string.team2),
        stringResource(R.string.team3),
        stringResource(R.string.team4),
        stringResource(R.string.team5),
        stringResource(R.string.team6),
        stringResource(R.string.team7),
        stringResource(R.string.team8),
        stringResource(R.string.team9),
        stringResource(R.string.team10),
        stringResource(R.string.team11),
        stringResource(R.string.team12),
        stringResource(R.string.team13),
        stringResource(R.string.team14),
        stringResource(R.string.team15),
        stringResource(R.string.team16)
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("Teams List") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Button(
                onClick = onContactClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Go to Contact Page")
            }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                items(teams) { team ->
                    TeamCard(
                        text = team,
                        onClick = { onTeamClick(team) }
                    )
                }
            }
        }
    }
}

@Composable
fun TeamCard(text: String, onClick: () -> Unit) {
    androidx.compose.material3.Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(16.dp)
        )
    }
}

/* ------------ Contact Screen ------------ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contact") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")

                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.profile_pic),
                contentDescription = "Profile",
                modifier = Modifier.size(160.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text("Waleed Mansour")
            Text("Email: mansourwaleed06@gmail.com")
            Text("Phone: 917-435-8738")
        }
    }
}
