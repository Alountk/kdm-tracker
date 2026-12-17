package io.kdmtracker.core.domain

import kotlinx.serialization.Serializable

/**
 * A huntable quarry definition carried by a [io.kdmtracker.core.content.ContentBundle].
 *
 * Holds the quarry's 13-space hunt-board monster-event (`E`) indices, per-level beast starting
 * space, short Spanish animal label for board cells (`E. León`, `Ojo León`), and whether it is a
 * nemesis.
 */
@Serializable
data class QuarryDefinition(
    val name: String,
    val shortName: String = "",
    val monsterEventIndices: List<Int> = emptyList(),
    val beastHomeByLevel: Map<Int, Int> = emptyMap(),
    val isNemesis: Boolean = false,
)
