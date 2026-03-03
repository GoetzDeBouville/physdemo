package com.physdemo.app

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CompilationScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Row(modifier = Modifier.weight(1f)) {
            BasicScreenDemo(
                modifier = Modifier.weight(1f)
            )
            DemoScreen(
                modifier = Modifier.weight(1f)
            )
        }
        Row(modifier = Modifier.weight(1f)) {
            SimplePhysicsScene(
                modifier = Modifier.weight(1f)
            )
            DemoScreen(
                modifier = Modifier.weight(1f)
            )
        }
    }
}
