package com.eagskunst.emmanuel.gamingnews.ui.components

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

/**
 * Scrolls [listState] to the top each time [signal] changes. The last handled value is saved,
 * so a screen recomposed after navigation (back from a detail page, switching tabs) keeps its
 * scroll instead of replaying an old tab-reselect.
 */
@Composable
fun ScrollToTopEffect(signal: Int, listState: LazyListState) {
    var handledSignal by rememberSaveable { mutableIntStateOf(signal) }
    LaunchedEffect(signal) {
        if (signal != handledSignal) {
            handledSignal = signal
            listState.animateScrollToItem(0)
        }
    }
}
