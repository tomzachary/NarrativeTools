package com.wildeagle.narrativetools.feature.crusade.domain.model

import java.util.UUID

data class CrusadeUnit(
    val id: String = UUID.randomUUID().toString(),
    val crusadeId: String,
    val name: String,
    val battlefieldRole: String,
)
