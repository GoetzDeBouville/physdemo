package com.physdemo.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.zinchenko.physicsbox.BoundariesConfig
import dev.zinchenko.physicsbox.PhysicsBoxConfig
import dev.zinchenko.physicsbox.PhysicsVector2
import dev.zinchenko.physicsbox.StepConfig
import dev.zinchenko.physicsbox.layout.PhysicsBox
import dev.zinchenko.physicsbox.physicsbody.CollisionFilter
import dev.zinchenko.physicsbox.physicsbody.PhysicsBodyConfig
import dev.zinchenko.physicsbox.physicsbody.PhysicsShape
import dev.zinchenko.physicsbox.physicsbody.PhysicsTransform
import dev.zinchenko.physicsbox.rememberPhysicsBoxState
import dev.zinchenko.physicsbox.utils.polygonComposeShape
import dev.zinchenko.physicsbox.utils.regularPolygonNormalized
import kotlin.random.Random

@Composable
fun BasicScreenDemo(modifier: Modifier = Modifier) {
    val state = rememberPhysicsBoxState(
        initialGravity = PhysicsVector2(
            x = 0f,
            y = -9.8f
        ),
    )
    val bulletKey = "bullet"
    val triangleKey = "triangle"
    val circleKey = "basic_circle"
    val boxKey = "basic_box"

    val keyList = listOf(triangleKey, bulletKey, circleKey, boxKey)

    Button(
        onClick = {
            keyList.forEach { key ->
                state.enqueueImpulse(
                    key = key,
                    impulseXPx = Random.nextInt(-1_500, 1_500).toFloat(),
                    impulseYPx = Random.nextInt(-1_500, 1_500).toFloat(),
                )
            }
        }
    ) {
        Text("Impulse")
    }

    PhysicsBox(
        modifier = modifier,
        state = state,
        config = PhysicsBoxConfig(
            boundaries = BoundariesConfig(
                thicknessPx = 256f,
                restitution = 1f,
                friction = 0f
            )
        )
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(Color.Green)
                .physicsBody(
                    key = boxKey,
                    filter = CollisionFilter(
                        categoryBits = Bodies.RECT,
                        maskBits = Bodies.SOLID_MASK,
                    ),
                )
        )

        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Color.Red)
                .physicsBody(
                    key = circleKey,
                    shape = PhysicsShape.Circle(),
                    filter = CollisionFilter(
                        categoryBits = Bodies.CIRCLE,
                        maskBits = Bodies.SOLID_MASK,
                    ),
                )
        )

        val triangle = remember { regularPolygonNormalized(sides = 3) }

        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(polygonComposeShape(triangle))
                .background(Color.Yellow)
                .physicsBody(
                    key = triangleKey,
                    shape = triangle,
                    filter = CollisionFilter(
                        categoryBits = Bodies.TRIANGLE,
                        maskBits = Bodies.SOLID_MASK,
                    ),
                )
        )

        val trapezoid = remember {
            PhysicsShape.Polygon(
                vertices = listOf(
                    PhysicsVector2(-0.50f, 0.50f),
                    PhysicsVector2(0.50f, 0.50f),
                    PhysicsVector2(0.28f, -0.50f),
                    PhysicsVector2(-0.28f, -0.50f),
                ),
                space = PhysicsShape.Polygon.VertexSpace.Normalized,
            )
        }

        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(polygonComposeShape(trapezoid))
                .background(Color.LightGray)
                .physicsBody(
                    key = "trapezoid",
                    shape = trapezoid,
                    filter = CollisionFilter(
                        categoryBits = Bodies.TRAPEZOID,
                        maskBits = Bodies.SOLID_MASK,
                    ),
                )
        )


        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(Color.White)
                .physicsBody(
                    key = bulletKey,
                    shape = PhysicsShape.Circle(),
                    filter = CollisionFilter(
                        categoryBits = Bodies.CIRCLE,
                        maskBits = Bodies.SOLID_MASK,
                    ),
                    config = PhysicsBodyConfig(
                        restitution = 0.95f,
                        isBullet = true,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(
                                x = 260f,
                                y = 460f,
                            )
                        ),
                    )
                )
        )

        val poly5x = remember { regularPolygonNormalized(sides = 5) }

        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(polygonComposeShape(poly5x))
                .background(Color.Magenta)
                .physicsBody(
                    key = "poly5x",
                    shape = poly5x,
                    filter = CollisionFilter(
                        categoryBits = Bodies.POLYGON_5,
                        maskBits = Bodies.BOUNDARY or Bodies.CIRCLE,
                    ),
                    config = PhysicsBodyConfig(
                        gravityScale = -0.01f,
                        initialTransform = PhysicsTransform(
                            vector2 = PhysicsVector2(
                                x = 400f,
                                y = 800f,
                            )
                        ),
                        friction = 0.001f,
                        density = 0.001f,
                        linearDamping = 0.8f,
                        angularDamping = 0.8f
                    )
                )
        )
    }
}


private object Bodies {
    const val BOUNDARY = 0x0001
    const val CIRCLE = 0x0002
    const val TRIANGLE = 0x0004
    const val TRAPEZOID = 0x0008
    const val POLYGON_5 = 0x0010
    const val RECT = 0x0020

    const val SOLID_MASK = BOUNDARY or CIRCLE or TRIANGLE or TRAPEZOID or POLYGON_5 or RECT
}
