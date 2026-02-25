package com.wildeagle.narrativetools.feature.battle.data.mapper

import com.wildeagle.narrativetools.feature.battle.data.local.BattleEntity
import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.battle.domain.model.BattleResult

fun BattleEntity.toDomain(): Battle = Battle(
    id = id,
    crusadeId = crusadeId,
    opponent = opponent,
    mission = mission,
    result = BattleResult.valueOf(result),
    pointsSize = pointsSize,
    notes = notes,
    datePlayed = datePlayed,
)

fun Battle.toEntity(): BattleEntity = BattleEntity(
    id = id,
    crusadeId = crusadeId,
    opponent = opponent,
    mission = mission,
    result = result.name,
    pointsSize = pointsSize,
    notes = notes,
    datePlayed = datePlayed,
)
