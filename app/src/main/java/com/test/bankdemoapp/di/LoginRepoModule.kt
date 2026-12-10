package com.test.bankdemoapp.di

import com.test.bankdemoapp.data.repository.HomeRepoImpl
import com.test.bankdemoapp.data.repository.LoginRepoImpl
import com.test.bankdemoapp.domain.repository.HomeRepository
import com.test.bankdemoapp.domain.repository.LoginRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LoginRepoModule {

    @Binds
    @Singleton
    abstract fun bindLoginRepo(loginRepoImpl: LoginRepoImpl) : LoginRepository

    @Binds
    @Singleton
    abstract fun bindHomeRepo(homeRepoImpl: HomeRepoImpl) : HomeRepository

   /* @Binds
    @Singleton
    abstract fun bindLoginUseCase(loginUseCase: LoginUseCase) : LoginUseCase()*/
}