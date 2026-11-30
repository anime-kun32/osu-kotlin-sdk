package com.animekun32.endpoints.responses.events

import com.animekun32.events.impl.Event
import kotlinx.serialization.Serializable

@Serializable
data class EventsResponse(
    val events: List<Event>,
    val cursorString: String?
)