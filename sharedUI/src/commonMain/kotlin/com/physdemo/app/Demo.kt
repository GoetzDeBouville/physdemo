package com.physdemo.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.zinchenko.physicsbox.BoundariesConfig
import dev.zinchenko.physicsbox.PhysicsBoxConfig
import dev.zinchenko.physicsbox.PhysicsVector2
import dev.zinchenko.physicsbox.layout.PhysicsBox
import dev.zinchenko.physicsbox.physicsbody.BodyType
import dev.zinchenko.physicsbox.physicsbody.PhysicsBodyConfig
import dev.zinchenko.physicsbox.physicsbody.PhysicsShape
import dev.zinchenko.physicsbox.rememberPhysicsBoxState
import kotlinx.coroutines.delay
import kotlin.random.Random

@Preview
@Composable
fun DemoScreen(modifier: Modifier = Modifier) {
    val innerState = rememberPhysicsBoxState(
        initialGravity = PhysicsVector2(9.8f, 2f)
    )

    LaunchedEffect(Unit) {
        while (true) {
            delay(2_000L)
            innerState.updateGravity(getRandomFloat(), getRandomFloat())
        }
    }

    PhysicsBox(
        state = innerState,
        modifier = modifier
            .background(Color.LightGray),
        config = PhysicsBoxConfig(
            boundaries = BoundariesConfig(enabled = true, thicknessPx = 48f)
        )
    ) {
        val keys = remember { List(6) { "inner_ball_$it" } }

        keys.forEachIndexed { i, key ->
            Box(
                Modifier
                    .size((18 + i * 4).dp)
                    .physicsBody(
                        key = key,
                        config = PhysicsBodyConfig(
                            bodyType = BodyType.Dynamic,
                            density = 0.8f,
                            friction = 0.01f,
                            restitution = 1.01f
                        ),
                        shape = PhysicsShape.Circle()
                    )
                    .clip(CircleShape)
                    .background(Color(0xFF2196F3))
            )
        }
    }
}

private fun getRandomFloat(): Float {
    return Random.nextFloat() * 1f - 1f
}