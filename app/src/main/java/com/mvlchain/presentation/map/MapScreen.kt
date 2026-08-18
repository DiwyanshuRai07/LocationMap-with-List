package com.mvlchain.presentation.map

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mvlchain.presentation.sharedViewmodel.MapViewModel
import androidx.navigation.NavController
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.mvlchain.R
import com.mvlchain.utils.NavRoutes.UPDATE_NAME
import kotlinx.coroutines.launch

@Composable
fun MapScreen(
    navController: NavController, viewModel: MapViewModel = hiltViewModel()
) {

    val context = LocalContext.current
    val state by viewModel.state.collectAsStateWithLifecycle()
    rememberCoroutineScope()

    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    var hasLocationPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            state.selectedLocation ?: LatLng(0.0, 0.0), 16f
        )
    }

    /**
     * Permission launcher
     */
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->

        hasLocationPermission = granted

        if (granted) {

            fusedLocationClient.lastLocation.addOnSuccessListener { location ->

                location?.let {

                    // IMPORTANT FIX
                    if (state.selectedLocation == null) {

                        viewModel.setLocation(
                            LatLng(it.latitude, it.longitude)
                        )
                    }
                }
            }
        }
    }

    /**
     * Ask permission + load current location
     */
    LaunchedEffect(hasLocationPermission) {

        if (hasLocationPermission && state.selectedLocation == null) {

            fusedLocationClient.lastLocation.addOnSuccessListener { location ->

                location?.let {
                    viewModel.initLocation(
                        LatLng(it.latitude, it.longitude)
                    )
                }
            }

        } else if (!hasLocationPermission) {

            permissionLauncher.launch(
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }
    }

    /**
     * Move camera when location changes
     */
    LaunchedEffect(state.selectedLocation) {
        state.selectedLocation?.let {
            cameraPositionState.animate(
                CameraUpdateFactory.newLatLngZoom(it, 16f)
            )
            viewModel.setLocation(it)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {

        if (hasLocationPermission) {

            /**
             * GOOGLE MAP
             */
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(
                    isMyLocationEnabled = true
                ),
                uiSettings = MapUiSettings(
                    myLocationButtonEnabled = true, zoomControlsEnabled = false
                ),
                onMapClick = { latLng ->
                    viewModel.setLocation(latLng)
                }) {

                state.selectedLocation?.let {

                    Marker(
                        state = MarkerState(position = it),
                        title = "Selected Location",
                        snippet = "Lat: ${it.latitude}, Lng: ${it.longitude}",
                        icon = BitmapDescriptorFactory.fromResource(
                            R.drawable.icon_pin
                        )
                    )
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                FloatingActionButton(
                    onClick = {
                        cameraPositionState.move(
                            CameraUpdateFactory.zoomIn()
                        )
                    }, containerColor = Color.White
                ) {
                    Text("+", fontSize = 20.sp)
                }

                FloatingActionButton(
                    onClick = {
                        cameraPositionState.move(
                            CameraUpdateFactory.zoomOut()
                        )
                    }, containerColor = Color.White
                ) {
                    Text("-", fontSize = 20.sp)
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter),
                shape = RectangleShape,
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = stringResource(R.string.aqi),
                                color = Color.Gray,
                                fontSize = 20.sp
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = state.aqi.toString(),
                                color = Color.Black,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            /**
             * BOTTOM CARD (Your UI)
             */
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(60.dp)
                                    .background(Color(0xFFF2F5F7))
                                    .clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }) {
                                        if (state.selectedPoints.pointA != null) {
                                            navController.navigate(
                                                "$UPDATE_NAME/A"
                                            )
                                        }
                                    }, contentAlignment = Alignment.CenterStart
                            ) {
                                val pointA = state.selectedPoints.pointA

                                Text(
                                    text = pointA?.fullAddressWithNickName
                                        ?: stringResource(R.string.point_a),
                                    modifier = Modifier.padding(start = 16.dp),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(60.dp)
                                    .background(Color(0xFFF2F5F7))
                                    .clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }) {
                                        if (state.selectedPoints.pointB != null) {
                                            navController.navigate(
                                                "$UPDATE_NAME/B"
                                            )
                                        }
                                    }, contentAlignment = Alignment.CenterStart
                            ) {
                                val pointB = state.selectedPoints.pointB

                                Text(
                                    text = pointB?.fullAddressWithNickName
                                        ?: stringResource(R.string.point_b),
                                    modifier = Modifier.padding(start = 16.dp),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                )
                            }
                        }

                        Button(
                            onClick = {
                                if (state.country.isNullOrEmpty().not()) {
                                    viewModel.onMapActionClick(navController = navController)
                                }

                            },
                            modifier = Modifier
                                .width(90.dp)
                                .height(130.dp)
                                .padding(0.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFFC107)
                            ),
                            shape = RectangleShape,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = when (state.step) {
                                    LocationStep.SET_A -> stringResource(R.string.set_a)
                                    LocationStep.SET_B -> stringResource(R.string.set_b)
                                    LocationStep.BOOK -> stringResource(R.string.book)
                                }, fontWeight = FontWeight.Bold, color = Color.Black,fontSize = 20.sp
                            )
                        }
                    }
                }
            }
        }
    }

    if (state.isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }) {
                    // prevent click
                }
                .background(Color.Black.copy(alpha = 0.3f)), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                color = Color.White
            )
        }
    }

}