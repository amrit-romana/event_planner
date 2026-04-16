package com.example.evenrplanner.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object EventList : Screen("event_list", "Events", Icons.Default.List)
    object AddEditEvent : Screen("add_edit_event?eventId={eventId}", "Add Event", Icons.Default.Add) {
        fun createRoute(eventId: Int? = null) = "add_edit_event?eventId=$eventId"
    }
}
