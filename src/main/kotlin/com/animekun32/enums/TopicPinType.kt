package com.animekun32.enums

/** How a forum topic is pinned. Values are the ones osu-web expects. */
enum class TopicPinType(val value: Int) {
    UNPIN(0),
    STICKY(1),
    ANNOUNCEMENT(2)
}
