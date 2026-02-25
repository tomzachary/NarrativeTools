package com.wildeagle.narrativetools.feature.crusade.di

import com.wildeagle.narrativetools.feature.crusade.data.repository.CrusadeRepositoryImpl
import com.wildeagle.narrativetools.feature.crusade.data.repository.CrusadeUnitRepositoryImpl
import com.wildeagle.narrativetools.feature.crusade.domain.repository.CrusadeRepository
import com.wildeagle.narrativetools.feature.crusade.domain.repository.CrusadeUnitRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class CrusadeModule {
    @Binds
    abstract fun bindCrusadeRepository(impl: CrusadeRepositoryImpl): CrusadeRepository

    @Binds
    abstract fun bindCrusadeUnitRepository(impl: CrusadeUnitRepositoryImpl): CrusadeUnitRepository
}
