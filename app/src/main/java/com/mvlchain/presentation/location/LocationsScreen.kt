package com.mvlchain.presentation.location

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.mvlchain.domain.model.BookingItem
import com.mvlchain.presentation.booking.viewmodel.BookingViewModel
import com.mvlchain.R
import com.mvlchain.presentation.sharedViewmodel.MapViewModel
import com.mvlchain.utils.NavRoutes.MAP
import com.mvlchain.utils.NavRoutes.UPDATE_NAME
import java.text.NumberFormat
import java.util.Locale

@Composable
fun LocationsScreen(
    navController: NavController,
    bookingViewModel: BookingViewModel = hiltViewModel(),
    mapViewModel: MapViewModel = hiltViewModel()
) {

    val bookings by bookingViewModel.bookings.collectAsStateWithLifecycle()
    val summary by bookingViewModel.summary.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .background(Color.White)
        ) {

            // Back Button
            IconButton(
                onClick = {
                    mapViewModel.resetToInitialSetUp()
                    navController.navigate(
                        MAP
                    )
                }) {

                Icon(
                    imageVector = Icons.Default.ArrowBack, contentDescription = "Back"
                )
            }

            // Top Summary Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 24.dp, vertical = 20.dp
                    ), horizontalArrangement = Arrangement.SpaceBetween
            ) {

                SummaryItem(
                    title = stringResource(R.string.total_count),
                    value = summary.totalCount.toString()
                )

                SummaryItem(
                    title = stringResource(R.string.total_price),
                    value = NumberFormat.getCurrencyInstance(
                        Locale("en", "IN")
                    ).format(summary.totalPrice)
                )
            }

            HorizontalDivider(
                thickness = 1.dp, color = Color(0xFFEAEAEA)
            )

            // List
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {

                items(bookings) { item ->

                    LocationRow(item)

                    HorizontalDivider(
                        thickness = 1.dp, color = Color(0xFFF0F0F0)
                    )
                }
            }
        }
    }
}

@Composable
fun SummaryItem(
    title: String, value: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = title, color = Color.Gray, fontSize = 18.sp, fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = value, fontSize = 24.sp, fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun LocationRow(item: BookingItem) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 24.dp, vertical = 18.dp
            ), verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "A", fontSize = 22.sp, fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.width(28.dp))

        (item.pointA.fullAddressWithNickName ?: item.pointA.fullAddress)?.let {
            Text(
                text = it, fontSize = 22.sp, fontWeight = FontWeight.Bold
            )
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 24.dp, vertical = 18.dp
            ), verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "B", fontSize = 22.sp, fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.width(28.dp))

        (item.pointB.fullAddressWithNickName ?: item.pointB.fullAddress)?.let {
            Text(
                text = it, fontSize = 22.sp, fontWeight = FontWeight.Bold
            )
        }
    }
}