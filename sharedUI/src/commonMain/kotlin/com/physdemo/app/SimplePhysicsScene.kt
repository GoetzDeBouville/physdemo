package com.physdemo.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.zinchenko.physicsbox.PhysicsVector2
import dev.zinchenko.physicsbox.layout.PhysicsBox
import dev.zinchenko.physicsbox.physicsbody.BodyType
import dev.zinchenko.physicsbox.physicsbody.PhysicsBodyConfig
import dev.zinchenko.physicsbox.physicsbody.PhysicsShape
import dev.zinchenko.physicsbox.physicsbody.PhysicsTransform
import dev.zinchenko.physicsbox.rememberPhysicsBoxState

@Composable
fun SimplePhysicsScene(modifier : Modifier = Modifier) {
    PhysicsBox(
        modifier = modifier
            .fillMaxSize()
            .background(Color.DarkGray),
        state = rememberPhysicsBoxState()
    ) {
        Box(
            Modifier
                .size(80.dp)
                .clip(CircleShape)
                .physicsBody(
                    key = "dynamic_circle",
                    shape = PhysicsShape.Circle(),
                    config = PhysicsBodyConfig(
                        density = 9999999f,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(x = 281f, y = 100f)
                        ),
                        restitution = 0.8f
                    ),
                )
                .background(Color.Red)
        )

        Box(
            Modifier
                .size(80.dp)
                .clip(CircleShape)
                .physicsBody(
                    key = "dynamic_circle_light",
                    shape = PhysicsShape.Circle(),
                    config = PhysicsBodyConfig(
                        density = 0.5f,
                        linearDamping = 20f,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(x = 481f, y = 400f)
                        ),
                        restitution = 0.8f
                    ),
                )
                .background(Color.Red)
        )
        Box(
            Modifier
                .size(80.dp)
                .physicsBody(
                    key = "static_box",
                    config = PhysicsBodyConfig(
                        bodyType = BodyType.Static,
                        linearDamping = 0.01f,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(480f, 460f),
                            rotationDegrees = 45f
                        ),
                    ),
                )
                .background(Color.LightGray)
        )
        Box(
            Modifier
                .size(80.dp)
                .physicsBody(
                    key = "dynamic_sq1",
                    shape = PhysicsShape.Box,
                    config = PhysicsBodyConfig(
                        density = 50f,
                        angularDamping = 0.01f,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(x = 481f, y = 0f)
                        ),
                        restitution = 0.8f,
                        gravityScale = 0.2f
                    ),
                )
                .background(Color.Green)
        )
        Box(
            Modifier
                .size(80.dp)
                .physicsBody(
                    key = "dynamic_sq2",
                    shape = PhysicsShape.Box,
                    config = PhysicsBodyConfig(
                        density = 50f,
                        angularDamping = 20f,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(x = 481f, y = 0f)
                        ),
                        restitution = 0.8f
                    ),
                )
                .background(Color.Green)
        )
    }
}
