package io.kdmtracker.core.domain

import kotlinx.serialization.Serializable

/**
 * One entry in the d100 Hunt Event Table (events 1–100).
 *
 * @property number the 1-based table index (`1..100`, where `00` on two d10s is `100`).
 * @property name the event's display title.
 * @property text the event's rules text, shown to the table; never evaluated.
 */
@Serializable
data class HuntTableEvent(
    val number: Int,
    val name: String,
    val text: String,
)
