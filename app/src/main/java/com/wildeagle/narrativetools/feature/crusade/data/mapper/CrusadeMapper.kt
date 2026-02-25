package com.wildeagle.narrativetools.feature.crusade.data.mapper

import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeEntity
import com.wildeagle.narrativetools.feature.crusade.domain.model.Crusade

fun CrusadeEntity.toDomain(): Crusade = Crusade(
    id = id,
    name = name,
    description = description,
    createdOn = createdOn,
    modifiedOn = modifiedOn,
)

fun Crusade.toEntity(): CrusadeEntity = CrusadeEntity(
    id = id,
    name = name,
    description = description,
    createdOn = createdOn,
    modifiedOn = modifiedOn,
)
