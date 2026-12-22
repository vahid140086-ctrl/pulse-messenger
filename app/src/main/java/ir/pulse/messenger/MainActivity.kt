package ir.pulse.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080D19)
private val Blue = Color(0xFF087BFF)
private val Cyan = Color(0xFF00D5FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PulseApp()
        }
    }
}

@Composable
fun PulseApp() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            secondary = Cyan,
            background = Background,
            surface = Color(0xFF111B2D)
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "P",
                    fontSize = 76.sp,
                    fontWeight = FontWeight.Black,
                    color = Cyan
                )

                Text(
                    text = "PULSE",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "نبض ارتباطات هوشمند",
                    fontSize = 16.sp,
                    color = Cyan
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "به دنیای جدید ارتباطات خوش آمدید",
                    color = Color.White,
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("شروع کار با پالس")
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "نسخه 0.1.0 | PULSE Messenger",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
