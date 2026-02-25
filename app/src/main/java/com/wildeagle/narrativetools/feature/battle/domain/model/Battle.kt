package com.wildeagle.narrativetools.feature.battle.domain.model

import java.util.UUID

data class Battle(
    val id: String = UUID.randomUUID().toString(),
    val crusadeId: String,
    val opponent: String,
    val mission: String,
    val result: BattleResult,
    val pointsSize: Int,
    val notes: String,
    val datePlayed: Long = System.currentTimeMillis(),
)

enum class BattleResult(val displayName: String) {
    WIN("Win"),
    LOSS("Loss"),
    DRAW("Draw"),
}
