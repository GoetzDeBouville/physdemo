package com.physdemo.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.physdemo.app.theme.AppTheme

@Preview
@Composable
fun App(
    onThemeChanged: @Composable (isDark: Boolean) -> Unit = {}
) = AppTheme(onThemeChanged) {
//    CompilationScreen(modifier = Modifier.fillMaxSize())
    BasicScreenDemo(modifier = Modifier.fillMaxSize())
}
