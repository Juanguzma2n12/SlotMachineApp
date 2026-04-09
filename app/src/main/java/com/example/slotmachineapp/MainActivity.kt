package com.example.slotmachineapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.slotmachineapp.ui.theme.SlotMachineAppTheme
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlotMachineAppTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SlotMachineScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SlotMachineScreen(modifier: Modifier = Modifier) {
    val coroutine = rememberCoroutineScope()

    var count1 by remember { mutableStateOf(0) }
    var count2 by remember { mutableStateOf(0) }
    var count3 by remember { mutableStateOf(0) }

    var job1: Job? by remember { mutableStateOf(null) }
    var job2: Job? by remember { mutableStateOf(null) }
    var job3: Job? by remember { mutableStateOf(null) }

    var stoppedReels by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Text(
            text = "Slot Machine!",
            fontSize = 50.sp,
            modifier = Modifier.padding(top = 40.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 40.dp)
        ) {
            Image(
                painter = when(count1){
                    0 -> painterResource(R.drawable.cherry)
                    1 -> painterResource(R.drawable.grape)
                    2 -> painterResource(R.drawable.pear)
                    else -> painterResource(R.drawable.strawberry)
                },
                contentDescription = "Reel 1",
                modifier = Modifier.size(100.dp)
            )
            Image(
                painter = when(count2){
                    0 -> painterResource(R.drawable.cherry)
                    1 -> painterResource(R.drawable.grape)
                    2 -> painterResource(R.drawable.pear)
                    else -> painterResource(R.drawable.strawberry)
                },
                contentDescription = "Reel 2",
                modifier = Modifier.size(100.dp)
            )
            Image(
                painter = when(count3){
                    0 -> painterResource(R.drawable.cherry)
                    1 -> painterResource(R.drawable.grape)
                    2 -> painterResource(R.drawable.pear)
                    else -> painterResource(R.drawable.strawberry)
                },
                contentDescription = "Reel 3",
                modifier = Modifier.size(100.dp)
            )
        }

        Text(text = message, fontSize = 30.sp, modifier = Modifier.padding(16.dp))

        Button(onClick = {
            when(stoppedReels){
                0 -> { job1?.cancel(); stoppedReels++ }
                1 -> { job2?.cancel(); stoppedReels++ }
                2 -> {
                    job3?.cancel()
                    stoppedReels++
                    message = if(count1==count2 && count2==count3) "You Win!" else "Try Again!"
                }
            }
        }, modifier = Modifier.padding(bottom = 20.dp)) {
            Text("Stop")
        }

        Button(onClick = {
            stoppedReels = 0
            message = ""
            job1 = coroutine.launch {
                while(true){
                    delay(300L)
                    count1 = (count1 + 1) % 4
                }
            }
            job2 = coroutine.launch {
                while(true){
                    delay(400L)
                    count2 = (count2 + 1) % 4
                }
            }
            job3 = coroutine.launch {
                while(true){
                    delay(400L)
                    count3 = (count3 + 1) % 4
                }
            }
        }, modifier = Modifier.padding(bottom = 40.dp)) {
            Text("Start")
        }
    }
}