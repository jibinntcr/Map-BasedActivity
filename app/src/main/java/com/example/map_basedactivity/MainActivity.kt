package com.example.map_basedactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.map_basedactivity.ui.theme.MapBasedActivityTheme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

val BitsBlue = Color(0xFF003366)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MapBasedActivityTheme {
                Scaffold(
                    topBar = { MapHeader() },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MapScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MapHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BitsBlue)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("BITS PILANI", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("LBS: Proximity & Spatial Visualization", color = Color.White.copy(0.7f), fontSize = 12.sp)
    }
}

@Composable
fun MapScreen(modifier: Modifier = Modifier) {
    // BITS Pilani Thrissur Center Point
    val campusPos = LatLng(10.5276, 76.2144)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(campusPos, 16f)
    }

    Box(modifier = modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            uiSettings = MapUiSettings(zoomControlsEnabled = true, myLocationButtonEnabled = true)
        ) {
            // Visualize the 300m Geofence Radius
            Circle(
                center = campusPos,
                radius = 300.0,
                fillColor = BitsBlue.copy(alpha = 0.2f),
                strokeColor = BitsBlue,
                strokeWidth = 2f
            )

            // Campus Marker
            Marker(
                state = MarkerState(position = campusPos),
                title = "BITS Pilani Thrissur",
                snippet = "Campus Center Point"
            )
        }

        // Overlay Button to Recenter Camera
        Button(
            onClick = { cameraPositionState.position = CameraPosition.fromLatLngZoom(campusPos, 16f) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BitsBlue),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text("RECENTER ON CAMPUS", fontWeight = FontWeight.Bold)
        }
    }
}