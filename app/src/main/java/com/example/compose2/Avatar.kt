package com.example.compose2.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.compose2.R

class AvatarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Compose2Theme {
                AvatarScreen()
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AvatarScreenPreview() {
    Compose2Theme {
        AvatarScreen()
    }
}

@Composable
fun AvatarScreen() {
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFC0CB))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE91E63))
                .padding(16.dp)
        ) {
            Text(
                text = "AvatarApp",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(250.dp, 350.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.face_0004),
                    contentDescription = "Kepala",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
                if (showBrow) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0001),
                        contentDescription = "Alis",
                        modifier = Modifier
                            .size(160.dp)
                            .offset(y = (-50).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showEye) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0003),
                        contentDescription = "Mata",
                        modifier = Modifier
                            .size(160.dp)
                            .offset(y = (-20).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showNose) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0002),
                        contentDescription = "Hidung",
                        modifier = Modifier
                            .size(50.dp)
                            .offset(y = (20).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showMouth) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0000),
                        contentDescription = "Mulut",
                        modifier = Modifier
                            .size(75.dp)
                            .offset(y = (60).dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFC0CB))
                .padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Checkbox(
                    checked = showBrow,
                    onCheckedChange = { showBrow = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFFF59E0B)
                    )
                )
                Text(text = "Brow", fontSize = 12.sp)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Checkbox(
                    checked = showEye,
                    onCheckedChange = { showEye = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFFF59E0B)
                    )
                )
                Text(text = "Eye", fontSize = 12.sp)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Checkbox(
                    checked = showNose,
                    onCheckedChange = { showNose = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFFF59E0B)
                    )
                )
                Text(text = "Nose", fontSize = 12.sp)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = showMouth,
                    onCheckedChange = { showMouth = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFFF59E0B)
                    )
                )
                Text(text = "Mouth", fontSize = 12.sp)
            }
        }
    }
}