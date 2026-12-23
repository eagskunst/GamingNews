package com.eagskunst.emmanuel.gamingnews.di.module

import com.eagskunst.emmanuel.gamingnews.core.common.DispatcherProvider
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.ArticleReaderRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.FeedProvidersRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.FollowedGamesRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.MuteRulesRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.NewsRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.PlatformCatalog
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.ReleasesRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.ReviewsRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.TopicsRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.repository.UserPreferencesRepository
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.AddTopicUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.DeleteMuteRuleUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.FollowGameUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetFeedProvidersUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetFeedUrlsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetNewsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetReaderArticleUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetReleasesUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetReviewsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetSavedArticlesUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetTopicsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetArticleOpenModeUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.GetUserPreferencesUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.ObserveFollowedGameIdsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.ObserveFollowedGamesUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.ObserveMuteRulesUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.RemoveTopicUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.RestoreFeedProvidersDefaultsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.SaveMuteRuleUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.SetFeedProviderEnabledUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.ToggleSavedArticleUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UnfollowGameUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateApplyGlobalMuteRulesToReviewsUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateArticleOpenModeUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateDailyReminderHourUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateDailyReminderUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateDarkThemeUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateDynamicColorUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateLoadImagesUseCase
import com.eagskunst.emmanuel.gamingnews.core.domain.usecase.UpdateThemeModeUseCase
import com.eagskunst.emmanuel.gamingnews.worker.GameReleaseScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent


@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {

    @Provides
    fun provideGetNewsUseCase(
        repository: NewsRepository,
        muteRulesRepository: MuteRulesRepository,
        dispatchers: DispatcherProvider
    ): GetNewsUseCase = GetNewsUseCase(repository, muteRulesRepository, dispatchers)


    @Provides
    fun provideGetSavedArticlesUseCase(repository: NewsRepository): GetSavedArticlesUseCase =
        GetSavedArticlesUseCase(repository)

    @Provides
    fun provideToggleSavedArticleUseCase(repository: NewsRepository): ToggleSavedArticleUseCase =
        ToggleSavedArticleUseCase(repository)

    @Provides
    fun provideGetReleasesUseCase(
        repository: ReleasesRepository,
        catalog: PlatformCatalog
    ): GetReleasesUseCase = GetReleasesUseCase(repository, catalog)

    @Provides
    fun provideGetReviewsUseCase(
        repository: ReviewsRepository,
        muteRulesRepository: MuteRulesRepository,
        userPreferencesRepository: UserPreferencesRepository,
        followedGamesRepository: FollowedGamesRepository,
        dispatchers: DispatcherProvider
    ): GetReviewsUseCase = GetReviewsUseCase(
        repository,
        muteRulesRepository,
        userPreferencesRepository,
        followedGamesRepository,
        dispatchers
    )

    @Provides
    fun provideGetTopicsUseCase(repository: TopicsRepository): GetTopicsUseCase =
        GetTopicsUseCase(repository)

    @Provides
    fun provideAddTopicUseCase(repository: TopicsRepository): AddTopicUseCase =
        AddTopicUseCase(repository)

    @Provides
    fun provideRemoveTopicUseCase(repository: TopicsRepository): RemoveTopicUseCase =
        RemoveTopicUseCase(repository)

    @Provides
    fun provideGetUserPreferencesUseCase(repository: UserPreferencesRepository): GetUserPreferencesUseCase =
        GetUserPreferencesUseCase(repository)

    @Provides
    fun provideGetArticleOpenModeUseCase(repository: UserPreferencesRepository): GetArticleOpenModeUseCase =
        GetArticleOpenModeUseCase(repository)

    @Provides
    fun provideUpdateArticleOpenModeUseCase(repository: UserPreferencesRepository): UpdateArticleOpenModeUseCase =
        UpdateArticleOpenModeUseCase(repository)

    @Provides
    fun provideUpdateDarkThemeUseCase(repository: UserPreferencesRepository): UpdateDarkThemeUseCase =
        UpdateDarkThemeUseCase(repository)

    @Provides
    fun provideUpdateThemeModeUseCase(repository: UserPreferencesRepository): UpdateThemeModeUseCase =
        UpdateThemeModeUseCase(repository)

    @Provides
    fun provideUpdateDynamicColorUseCase(repository: UserPreferencesRepository): UpdateDynamicColorUseCase =
        UpdateDynamicColorUseCase(repository)

    @Provides
    fun provideUpdateLoadImagesUseCase(repository: UserPreferencesRepository): UpdateLoadImagesUseCase =
        UpdateLoadImagesUseCase(repository)

    @Provides
    fun provideUpdateDailyReminderUseCase(repository: UserPreferencesRepository): UpdateDailyReminderUseCase =
        UpdateDailyReminderUseCase(repository)

    @Provides
    fun provideUpdateDailyReminderHourUseCase(repository: UserPreferencesRepository): UpdateDailyReminderHourUseCase =
        UpdateDailyReminderHourUseCase(repository)

    @Provides
    fun provideGetReaderArticleUseCase(repository: ArticleReaderRepository): GetReaderArticleUseCase =
        GetReaderArticleUseCase(repository)

    @Provides
    fun provideGetFeedUrlsUseCase(repository: FeedProvidersRepository): GetFeedUrlsUseCase =
        GetFeedUrlsUseCase(repository)

    @Provides
    fun provideGetFeedProvidersUseCase(repository: FeedProvidersRepository): GetFeedProvidersUseCase =
        GetFeedProvidersUseCase(repository)

    @Provides
    fun provideSetFeedProviderEnabledUseCase(repository: FeedProvidersRepository): SetFeedProviderEnabledUseCase =
        SetFeedProviderEnabledUseCase(repository)

    @Provides
    fun provideRestoreFeedProvidersDefaultsUseCase(repository: FeedProvidersRepository): RestoreFeedProvidersDefaultsUseCase =
        RestoreFeedProvidersDefaultsUseCase(repository)

    @Provides
    fun provideObserveMuteRulesUseCase(repository: MuteRulesRepository): ObserveMuteRulesUseCase =
        ObserveMuteRulesUseCase(repository)

    @Provides
    fun provideSaveMuteRuleUseCase(
        repository: MuteRulesRepository,
        dispatchers: DispatcherProvider
    ): SaveMuteRuleUseCase = SaveMuteRuleUseCase(repository, dispatchers)

    @Provides
    fun provideDeleteMuteRuleUseCase(repository: MuteRulesRepository): DeleteMuteRuleUseCase =
        DeleteMuteRuleUseCase(repository)

    @Provides
    fun provideUpdateApplyGlobalMuteRulesToReviewsUseCase(
        repository: UserPreferencesRepository
    ): UpdateApplyGlobalMuteRulesToReviewsUseCase =
        UpdateApplyGlobalMuteRulesToReviewsUseCase(repository)

    @Provides
    fun provideObserveFollowedGameIdsUseCase(
        repository: FollowedGamesRepository
    ): ObserveFollowedGameIdsUseCase = ObserveFollowedGameIdsUseCase(repository)

    @Provides
    fun provideObserveFollowedGamesUseCase(
        repository: FollowedGamesRepository
    ): ObserveFollowedGamesUseCase = ObserveFollowedGamesUseCase(repository)

    @Provides
    fun provideFollowGameUseCase(
        repository: FollowedGamesRepository,
        scheduler: GameReleaseScheduler
    ): FollowGameUseCase = FollowGameUseCase(repository, scheduler)

    @Provides
    fun provideUnfollowGameUseCase(
        repository: FollowedGamesRepository,
        scheduler: GameReleaseScheduler
    ): UnfollowGameUseCase = UnfollowGameUseCase(repository, scheduler)
}

