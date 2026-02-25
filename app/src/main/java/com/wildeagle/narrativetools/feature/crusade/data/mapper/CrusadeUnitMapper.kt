package com.wildeagle.narrativetools.feature.crusade.data.mapper

import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeUnitEntity
import com.wildeagle.narrativetools.feature.crusade.domain.model.CrusadeUnit

fun CrusadeUnitEntity.toDomain(): CrusadeUnit = CrusadeUnit(
    id = id,
    crusadeId = crusadeId,
    name = name,
    battlefieldRole = battlefieldRole,
)
