package com.wildeagle.narrativetools.feature.crusade.domain.model

import java.util.UUID

data class Crusade(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val createdOn: Long = System.currentTimeMillis(),
    val modifiedOn: Long = System.currentTimeMillis(),
)
