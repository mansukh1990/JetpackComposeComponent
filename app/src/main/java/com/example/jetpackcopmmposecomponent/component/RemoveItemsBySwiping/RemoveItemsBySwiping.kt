package com.example.jetpackcopmmposecomponent.component.RemoveItemsBySwiping

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun RemoveItemsBySwiping() {

    val list = remember {
        mutableStateListOf(
            "Plants", "Mobiles", "Laptops", "Furniture", "Tablets", "Food"
        )
    }

    LazyColumn {
        items(
            items = list,
            key = { it }
        ) { item ->
            SwipeToDismissItem(
                item = item,
                onRemove = {
                    list.remove(item)
                },
                modifier = Modifier.animateItem(tween(200))
            )
        }
    }
}

@Composable
fun SwipeToDismissItem(
    item: String,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    val swipeToDismissState = rememberSwipeToDismissBoxState()

    LaunchedEffect(swipeToDismissState.currentValue) {
        if (swipeToDismissState.currentValue != SwipeToDismissBoxValue.Settled) {
            delay(300)
            onRemove()
        }
    }

    SwipeToDismissBox(
        modifier = modifier,
        state = swipeToDismissState,
        enableDismissFromStartToEnd = true,
        enableDismissFromEndToStart = true,
        backgroundContent = {
            val backgroundColor by animateColorAsState(
                targetValue = when (swipeToDismissState.targetValue) {
                    SwipeToDismissBoxValue.StartToEnd -> Color(0xFF4CAF50)
                    SwipeToDismissBoxValue.EndToStart -> Color(0xFFE53935)
                    SwipeToDismissBoxValue.Settled -> Color.Transparent
                },
                animationSpec = tween(durationMillis = 300),
                label = "Animated Bg Color"
            )

            val alignment = when (swipeToDismissState.targetValue) {
                SwipeToDismissBoxValue.StartToEnd -> Alignment.CenterStart
                SwipeToDismissBoxValue.EndToStart -> Alignment.CenterEnd
                SwipeToDismissBoxValue.Settled -> Alignment.Center
            }

            val icon = when (swipeToDismissState.targetValue) {
                SwipeToDismissBoxValue.StartToEnd -> Icons.Default.Check
                SwipeToDismissBoxValue.EndToStart -> Icons.Default.Delete
                SwipeToDismissBoxValue.Settled -> null
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(backgroundColor)
                    .padding(horizontal = 20.dp),
                contentAlignment = alignment
            ) {
                icon?.let {
                    Icon(
                        imageVector = it,
                        contentDescription = "Swipe Action",
                        tint = Color.White
                    )
                }
            }
        }
    ) {
        Card {
            ListItem(
                headlineContent = {
                    Text(text = item)
                }
            )
            HorizontalDivider()
        }
    }
}
