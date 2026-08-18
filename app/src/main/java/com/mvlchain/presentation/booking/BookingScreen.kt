package com.mvlchain.presentation.booking


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.mvlchain.presentation.sharedViewmodel.MapViewModel
import com.mvlchain.R
import com.mvlchain.presentation.booking.viewmodel.BookingViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun BookingScreen(
    navController: NavController,
    viewModel: MapViewModel = hiltViewModel(),
    bookingViewModel: BookingViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val price by bookingViewModel.price.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        bookingViewModel.generatePriceOnce()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(16.dp)
        ) {

            IconButton(
                onClick = {
                    viewModel.resetToInitialSetUp()
                    navController.popBackStack()
                }) {

                Icon(
                    imageVector = Icons.Default.ArrowBack, contentDescription = "Back"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LocationCard(
                type = "A",
                locationName = viewModel.getPointDisplayName("A"),
                aqi = state.selectedPoints.pointA?.aqi.toString(),
                nickname = state.selectedPoints.pointA?.nickName.toString()
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 16.dp),
                thickness = 1.dp,
                color = Color.LightGray
            )

            // B Section
            LocationCard(
                type = "B",
                locationName = viewModel.getPointDisplayName("B"),
                aqi = state.selectedPoints.pointB?.aqi.toString(),
                nickname = state.selectedPoints.pointB?.nickName.toString()
            )

            Spacer(modifier = Modifier.weight(1f))

            // Price Row
            Row(
                modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = stringResource(R.string.price),
                    fontSize = 24.sp,
                    color = Color(0xFF67696A),
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = NumberFormat.getCurrencyInstance(Locale("en", "IN")).format(price),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Bottom Button
            Button(
                onClick = {
                    viewModel.addBookingItems(bookingViewModel, navController)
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

@Composable
fun LocationCard(
    type: String, locationName: String, aqi: String, nickname: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top
    ) {

        Text(
            text = type, fontSize = 24.sp, fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.width(20.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            // Location Name
            Text(
                text = locationName, fontSize = 24.sp, fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(14.dp))

            // AQI Row
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "aqi", color = Color(0xFF67696A), fontSize = 18.sp,fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(120.dp))

                Text(
                    text = aqi, fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Nickname Row
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "nickname", color = Color(0xFF67696A), fontSize = 18.sp,fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(56.dp))

                Text(
                    text = nickname, fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
