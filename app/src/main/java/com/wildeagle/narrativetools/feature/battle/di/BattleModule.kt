package com.wildeagle.narrativetools.feature.battle.di

import com.wildeagle.narrativetools.feature.battle.data.repository.BattleRepositoryImpl
import com.wildeagle.narrativetools.feature.battle.domain.repository.BattleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BattleModule {
    @Binds
    abstract fun bindBattleRepository(impl: BattleRepositoryImpl): BattleRepository
}
