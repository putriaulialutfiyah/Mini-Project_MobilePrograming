package com.putri0010.miniproject.ui.theme.screen

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.putri0010.miniproject.R
import com.putri0010.miniproject.navigation.Screen
import com.putri0010.miniproject.navigation.SharedData
import com.putri0010.miniproject.ui.theme.theme.MiniProjectTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.app_name))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.About.route)
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = "AboutScreen"
                        )
                    }
                }
            )
        }
    ) { padding ->

        ScreenContent(
            modifier = Modifier.padding(padding),
            navController = navController
        )
    }
}

@Composable
fun ScreenContent(modifier: Modifier = Modifier, navController: NavHostController) {

    var weight by rememberSaveable { mutableStateOf("") }
    var weightError by rememberSaveable { mutableStateOf(false) }

    val activityOptions = listOf(
        stringResource(R.string.activity_light),
        stringResource(R.string.activity_moderate),
        stringResource(R.string.activity_heavy)
    )

    var selectedActivity by rememberSaveable { mutableStateOf(activityOptions[0]) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.water_glass),
            contentDescription = stringResource(R.string.image_water_desc),
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = stringResource(R.string.subtitle),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text(stringResource(R.string.label_weight)) },
            placeholder = { Text(stringResource(R.string.hint_weight)) },
            isError = weightError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        if (weightError) {
            Text(
                text = "Input tidak valid",
                color = MaterialTheme.colorScheme.error,
            )
        }

        Text(
            text = stringResource(R.string.label_activity),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.Gray, RoundedCornerShape(6.dp))
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            activityOptions.forEach { activity ->
                Row(
                    modifier = Modifier
                        .selectable(
                            selected = selectedActivity == activity,
                            onClick = { selectedActivity = activity }
                        )
                        .weight(1f)
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedActivity == activity,
                        onClick = null
                    )
                    Text(
                        text = activity.split(" ")[0],
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }

        Button(
            onClick = {

                val inputWeight = weight.toIntOrNull()
                if (inputWeight == null || inputWeight == 0) {
                    weightError = true
                } else {
                    weightError = false
                    val factor = when (selectedActivity) {
                        activityOptions[0] -> 30
                        activityOptions[1] -> 35
                        else -> 40
                    }

                    SharedData.air = inputWeight * factor
                    navController.navigate(Screen.Result.route)
                }
            }
        ) {
            Text(stringResource(R.string.btn_calculate))
        }
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun MainScreenPreview() {
    MiniProjectTheme {
        MainScreen(rememberNavController())
    }
}
