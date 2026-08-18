package com.mvlchain.presentation.updateName

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.mvlchain.R
import com.mvlchain.presentation.sharedViewmodel.MapViewModel

@Composable
fun UpdateNameScreen(
    viewModel: MapViewModel = hiltViewModel(), navController: NavController, type: String
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    var nickname by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 20.dp, vertical = 16.dp
                )
        ) {

            // Back Button
            IconButton(
                onClick = {
                    navController.popBackStack()
                }) {

                Icon(
                    imageVector = Icons.Default.ArrowBack, contentDescription = "Back"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Top Section
            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top
            ) {

                Text(
                    text = type, fontSize = 24.sp, fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(24.dp))

                Column {

                    Text(
                        text = viewModel.getPointDisplayName(type),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row {

                        Text(
                            text = stringResource(R.string.aqi),
                            fontSize = 18.sp,
                            color = Color(0xFF67696A),
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.width(80.dp))

                        Text(
                            text = if (type == "A") state.selectedPoints.pointA?.aqi.toString() else state.selectedPoints.pointB?.aqi.toString(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Nickname Input
            OutlinedTextField(
                value = nickname, onValueChange = { input ->

                val filtered = input.filter { it.isLetter() || it.isWhitespace() }

                if (filtered.length <= 20) {
                    nickname = filtered
                }
            }, modifier = Modifier.fillMaxWidth(), placeholder = {
                Text(
                    text = stringResource(R.string.nickname),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }, shape = RoundedCornerShape(12.dp), singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Button
            Button(
                onClick = {
                    if(nickname.isEmpty().not()) {
                        viewModel.updateNickname(type = type, nickname = nickname)
                    }
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFCC00)
                )
            ) {

                Text(
                    text = stringResource(R.string.common_Button),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }
    }
}