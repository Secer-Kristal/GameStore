package com.example.gamestore.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.example.gamestore.screens.HomeScreen
import org.w3c.dom.Text


@Composable
fun GameStoreNavigation(){
    var selectedTab by remember {
        mutableStateOf("Home")
    }

    val tabs = listOf(
        "Home",
        "Games",
        "Library",
        "Profile"
    )

    val symbols = listOf("⌂", "🎮", "▣", "♙")

    Scaffold(
        containerColor = Color(0xFF15151D),

        bottomBar = {

            NavigationBar(
                containerColor = Color(0xFF20202A)
            ) {
                tabs.forEachIndexed { index, tab ->

                    NavigationBarItem(
                        selected = selectedTab == tab,

                        onClick = {
                            selectedTab = tab
                        },

                        icon = {
                            Text(
                                text = symbols[index],
                                fontSize = 22.sp
                            )
                        },

                        label = {
                            Text(tab)
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF9B72F2),
                            selectedTextColor = Color(0xFF9B72F2),
                            indicatorColor = Color(0xFF39304F),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        )
                    )
                }
            }

        }
    ) {
        innerPadding ->

        Box(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ){

            when(selectedTab){
                "Home" -> HomeScreen()
                "Games" -> Text("Game screen")
                "Library" -> Text("Library screen")
                "Profile" -> Text("Profile screen")
            }
        }
    }


}