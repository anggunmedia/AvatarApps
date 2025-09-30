package com.example.avatarapps
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.avatarapps.R



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AvatarScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Avatar App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF06292),
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.face),
                    contentDescription = "Base Face",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize(0.7f)
                )

                if (showBrow) {
                    Image(
                        painter = painterResource(id = R.drawable.eyebrow),
                        contentDescription = "Brow",
                        modifier = Modifier
                            .fillMaxSize(0.5f)
                            .offset(y = (-28).dp)
                    )
                }

                if (showEye) {
                    Image(
                        painter = painterResource(id = R.drawable.eyes),
                        contentDescription = "Eye",
                        modifier = Modifier
                            .fillMaxSize(0.45f)
                            .offset(y = (0).dp)
                    )
                }

                if (showNose) {
                    Image(
                        painter = painterResource(id = R.drawable.nose),
                        contentDescription = "Nose",
                        modifier = Modifier
                            .fillMaxSize(0.12f)
                            .offset(y = (30).dp)
                    )
                }

                if (showMouth) {
                    Image(
                        painter = painterResource(id = R.drawable.mouth),
                        contentDescription = "Mouth",
                        modifier = Modifier
                            .fillMaxSize(0.2f)
                            .offset(y = (75).dp)
                    )
                }
            }

            // Checkbox
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 70.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CheckboxWithLabel(
                    label = "Brow",
                    checked = showBrow,
                    onCheckedChange = { showBrow = it }
                )
                CheckboxWithLabel(
                    label = "Eye",
                    checked = showEye,
                    onCheckedChange = { showEye = it }
                )
                CheckboxWithLabel(
                    label = "Nose",
                    checked = showNose,
                    onCheckedChange = { showNose = it }
                )
                CheckboxWithLabel(
                    label = "Mouth",
                    checked = showMouth,
                    onCheckedChange = { showMouth = it }
                )
            }
        }
    }
}

@Composable
fun CheckboxWithLabel(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFFFFC1CC),
                uncheckedColor = Color(0xFFFFC1CC),
                checkmarkColor = Color.White
            )
        )
        Text(label, fontSize = 15.sp,
            modifier = Modifier.offset(x = (-6).dp))
    }
}


@Preview(showBackground = true, name = "Avatar")
@Composable
fun PreviewAvatarScreenLight() {
    MaterialTheme {
        AvatarScreen()
    }
}