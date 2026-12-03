package com.animekun32

import com.animekun32.endpoints.requests.beatmap_packs.GetBeatmapPackRequestImpl
import com.animekun32.endpoints.requests.beatmap_packs.GetBeatmapPacksRequestImpl
import com.animekun32.endpoints.requests.beatmaps.*
import com.animekun32.endpoints.requests.beatmapset_discussions.GetBeatmapsetDiscussionPostsRequestImpl
import com.animekun32.endpoints.requests.beatmapset_discussions.GetBeatmapsetDiscussionVotesRequestImpl
import com.animekun32.endpoints.requests.beatmapset_discussions.GetBeatmapsetDiscussionsRequestImpl
import com.animekun32.endpoints.requests.beatmapsets.GetBeatmapsetEvents
import com.animekun32.endpoints.requests.beatmapsets.GetBeatmapsetRequestImpl
import com.animekun32.endpoints.requests.beatmapsets.SearchBeatmapsetRequestImpl
import com.animekun32.endpoints.requests.changelog.GetChangelogBuildRequestImpl
import com.animekun32.endpoints.requests.changelog.GetChangelogListingRequestImpl
import com.animekun32.endpoints.requests.changelog.LookupChangelogBuildRequestImpl
import com.animekun32.endpoints.requests.chat.*
import com.animekun32.endpoints.requests.comments.GetCommentRequestImpl
import com.animekun32.endpoints.requests.comments.GetCommentsRequestImpl
import com.animekun32.endpoints.requests.events.GetEventsRequestImpl
import com.animekun32.endpoints.requests.forum.*
import com.animekun32.endpoints.requests.friends.GetFriendsRequestImpl
import com.animekun32.endpoints.requests.home.GetHomeSearchRequestImpl
import com.animekun32.endpoints.requests.matches.GetMatchRequestImpl
import com.animekun32.endpoints.requests.matches.GetMatchesListingRequestImpl
import com.animekun32.endpoints.requests.multiplayer.GetMultiplayerRoomsRequestImpl
import com.animekun32.endpoints.requests.multiplayer.GetMultiplayerScoresRequestImpl
import com.animekun32.endpoints.requests.multiplayer.GetDailyChallengeRequestImpl
import com.animekun32.models.medals.MedalCatalog
import com.animekun32.endpoints.requests.multiplayer.GetDailyChallengesRequestImpl
import com.animekun32.endpoints.requests.multiplayer.GetRoomLeaderboardRequestImpl
import com.animekun32.endpoints.requests.multiplayer.GetRoomRequestImpl
import com.animekun32.endpoints.requests.news.GetNewsListingRequestImpl
import com.animekun32.endpoints.requests.news.GetNewsPostRequestImpl
import com.animekun32.endpoints.requests.oauth_tokens.RevokeTokenRequestImpl
import com.animekun32.endpoints.requests.ranking.GetKudosuRankingRequestImpl
import com.animekun32.endpoints.requests.ranking.GetRankingRequestImpl
import com.animekun32.endpoints.requests.ranking.GetSpotlightsRequestImpl
import com.animekun32.endpoints.requests.scores.GetScoresRequestImpl
import com.animekun32.endpoints.requests.scores.ScoreDownloadRequestImpl
import com.animekun32.endpoints.requests.teams.GetTeamRequestImpl
import com.animekun32.endpoints.requests.user.*
import com.animekun32.endpoints.requests.wiki.GetWikiPageRequestImpl
import com.animekun32.enums.*
import io.ktor.client.*
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonNamingStrategy
import com.animekun32.models.rankings.Rankings
import com.animekun32.sdk.OsuSDK

@OptIn(ExperimentalSerializationApi::class)
class OsuKDK(private val client: HttpClient) : OsuSDK {

    companion object {
        val json = Json {
            ignoreUnknownKeys = true
            isLenient = true
            prettyPrint = true
            explicitNulls = true
            namingStrategy = JsonNamingStrategy.Builtins.SnakeCase
        }
    }

    override suspend fun getBeatmapPacks(type: BeatmapPackType?, cursor: String?) = GetBeatmapPacksRequestImpl(type, cursor).request(client)

    override suspend fun getBeatmapPack(pack: String, legacyOnly: Boolean?) = GetBeatmapPackRequestImpl(pack, legacyOnly).request(client)

    override suspend fun getUserBeatmapScore(
        beatmapId: Int,
        userId: Int,
        legacyOnly: Boolean?,
        mode: Ruleset?,
        mods: String?
    ) = GetUserBeatmapScoreRequestImpl(beatmapId, userId, legacyOnly, mode, mods).request(client)

    override suspend fun getUserBeatmapScores(beatmapId: Int, userId: Int, legacyOnly: Boolean?, mode: Ruleset?) = GetUserBeatmapScoresRequestImpl(beatmapId, userId, legacyOnly, mode).request(client)

    override suspend fun getBeatmapScores(
        beatmapId: Int,
        legacyOnly: Boolean?,
        mode: Ruleset?,
        mods: String?,
        type: String?
    ) = GetBeatmapScoresRequestImpl(beatmapId, legacyOnly, mode, mods, type).request(client)

    override suspend fun getBeatmaps(ids: List<Int>?) = GetBeatmapsRequestImpl(ids).request(client)

    override suspend fun getBeatmap(beatmapId: Int) = GetBeatmapRequestImpl(beatmapId).request(client)

    override suspend fun getBeatmapAttributes(beatmapId: Int, mods: List<ModLegacy>, mode: Ruleset) = GetBeatmapAttributesRequestImpl(beatmapId, mods, mode).request(client)

    override suspend fun getBeatmapsetDiscussionPosts(
        beatmapsetDiscussionId: String?,
        limit: Int?,
        page: Int?,
        sort: Sort?,
        types: List<BeatmapsetDiscussionPostTypes>?,
        userId: String?,
        withDeleted: String?
    ) = GetBeatmapsetDiscussionPostsRequestImpl(beatmapsetDiscussionId, limit, page, sort, types, userId, withDeleted).request(client)

    override suspend fun getBeatmapsetDiscussionVotes(
        beatmapsetDiscussionId: String?,
        limit: Int?,
        page: Int?,
        receiver: String?,
        score: String?,
        sort: Sort?,
        userId: String?,
        withDeleted: String?
    ) = GetBeatmapsetDiscussionVotesRequestImpl(beatmapsetDiscussionId, limit, page, receiver, score, sort, userId, withDeleted).request(client)

    override suspend fun getBeatmapsetDiscussion(
        beatmapId: String?,
        beatmapsetId: String?,
        beatmapsetStatus: String?,
        limit: Int?,
        messageTypes: List<String>?,
        onlyUnresolved: Boolean?,
        page: Int?,
        sort: Sort?,
        userId: String?,
        withDeleted: String?,
        cursorString: String?,
    ) = GetBeatmapsetDiscussionsRequestImpl(beatmapId, beatmapsetId, beatmapsetStatus, limit, messageTypes, onlyUnresolved, page, sort, userId, withDeleted, cursorString).request(client)

    override suspend fun searchBeatmapset(
        cursorString: String?, query: String?, mode: Ruleset?, status: String?, genre: Int?, language: Int?,
        extra: List<String>?, general: List<String>?, nsfw: Boolean?, played: String?, ranks: List<String>?, sort: String?
    ) = SearchBeatmapsetRequestImpl(cursorString, query, mode, status, genre, language, extra, general, nsfw, played, ranks, sort).request(client)

    override suspend fun getBeatmapset(beatmapsetId: Int) = GetBeatmapsetRequestImpl(beatmapsetId).request(client)

    override suspend fun getBeatmapsetEvents() = GetBeatmapsetEvents().request(client)

    override suspend fun getChangelogBuild(stream: String, build: String) = GetChangelogBuildRequestImpl(stream, build).request(client)

    override suspend fun getChangelogListing(
        from: String?,
        maxId: Int?,
        stream: String?,
        to: String?,
        messageFormats: List<String>?
    ) = GetChangelogListingRequestImpl(from, maxId, stream, to, messageFormats).request(client)

    override suspend fun lookupChangelogBuild(build: String, messageFormats: List<String>?) = LookupChangelogBuildRequestImpl(build, messageFormats).request(client)

    override suspend fun sendPM(targetId: Int, message: String, isAction: Boolean, uuid: String?) = CreateNewPMRequestImpl(targetId, message, isAction, uuid).request(client)

    override suspend fun getFriends() = GetFriendsRequestImpl().request(client)

    override suspend fun getChannelList() = GetChannelListRequestImpl().request(client)

    override suspend fun getChannel(channelId: Int) = GetChannelRequestImpl(channelId).request(client)

    override suspend fun getChannelMessages(channelId: Int, limit: Int?, since: Int?, until: Int?) = GetChannelMessagesRequestImpl(channelId, limit, since, until).request(client)

    override suspend fun sendMessageChannel(channelId: Int, message: String, isAction: Boolean) = SendMessageChannelRequestImpl(channelId, message, isAction).request(client)

    override suspend fun joinChannel(channelId: Int, userId: Int) = JoinChannelRequestImpl(channelId, userId).request(client)

    override suspend fun leaveChannel(channelId: Int, userId: Int) = LeaveChannelRequestImpl(channelId, userId).request(client)

    override suspend fun downloadScore(scoreId: Long, isOldFormat: Boolean?) = ScoreDownloadRequestImpl(scoreId, isOldFormat).request(client)

    override suspend fun getScore(mode: Ruleset?, cursorString: String?) = GetScoresRequestImpl(mode, cursorString).request(client)

    override suspend fun getUser(user: String, mode: Ruleset) = GetUserRequestImpl(user, mode).request(client)

    override suspend fun getUsers(ids: List<String>, includeVariantStatistics: Boolean?) = GetUsersRequestImpl(ids, includeVariantStatistics).request(client)

    override suspend fun getUserKudosu(userId: Int, limit: Int?, offset: String?) = GetUserKudosuRequestImpl(userId, limit, offset).request(client)

    override suspend fun getUserScore(
        userId: Int,
        type: ScoreType?,
        legacyOnly: Boolean?,
        includeFails: Boolean?,
        mode: Ruleset?,
        offset: Int?,
        limit: Int?
    ) = GetUserScoresRequestImpl(userId, type, legacyOnly, includeFails, mode, offset, limit).request(client)

    override suspend fun getUserBeatmaps(userId: Int, type: BeatmapPlaycountType, offset: Int?, limit: Int?) = GetUserBeatmapsRequestImpl(userId, type, offset, limit).request(client)

    override suspend fun getUserRecentActivity(userId: Int, offset: Int?, limit: Int?) = GetUserRecentActivityRequestImpl(userId, offset, limit).request(client)

    override suspend fun searchBeatmapsPassed(
        userId: Int,
        beatmapsetIds: List<Int>?,
        excludeConverts: Boolean?,
        isLegacy: Boolean?,
        noDiffReduction: Boolean?,
        rulesetId: Int?
    ) = SearchBeatmapsPassedRequestImpl(userId, beatmapsetIds, excludeConverts, isLegacy, noDiffReduction, rulesetId).request(client)

    override suspend fun getOwnData(mode: Ruleset?) = GetOwnDataRequestImpl(mode).request(client)
    
    override suspend fun getComments(
        after: Int?,
        commentableType: String?,
        commentableId: Int?,
        cursor: String?,
        parentId: Int?,
        sort: CommentSort?
    ) = GetCommentsRequestImpl(after, commentableType, commentableId, cursor, parentId, sort).request(client)
    
    override suspend fun getComment(commentId: Int) = GetCommentRequestImpl(commentId).request(client)

    override suspend fun getEvents(sort: String?, cursorString: String?) = GetEventsRequestImpl(sort, cursorString).request(client)

    override suspend fun getTopicListing(forumId: String?, sort: String?, limit: Int?, cursorString: String?) = GetTopicListingRequestImpl(forumId, sort, limit, cursorString).request(client)

    override suspend fun getTopicAndPosts(
        topicId: Int,
        sort: String?,
        limit: Int?,
        start: String?,
        end: String?,
        cursorString: String?,
    ) = GetTopicAndPostsRequestImpl(topicId, sort, limit, start, end, cursorString).request(client)

    override suspend fun getForumListing() = GetForumListingRequestImpl().request(client)

    override suspend fun getForumAndTopics(forumId: Int) = GetForumAndTopicsRequestImpl(forumId).request(client)

    override suspend fun createTopic(
        body: String,
        forumId: Int,
        title: String,
        withPoll: Boolean?,
        pollHideResults: Boolean?,
        pollLengthDays: Int?,
        pollMaxOptions: Int?,
        pollOptions: String?,
        pollTitle: String?,
        pollVoteChange: Boolean?
    ) = CreateTopicRequestImpl(body, forumId, title, withPoll, pollHideResults, pollLengthDays, pollMaxOptions, pollOptions, pollTitle, pollVoteChange).request(client)

    override suspend fun editTopic(topicId: Int, title: String) = EditTopicRequestImpl(topicId, title).request(client)

    override suspend fun replyTopic(topicId: Int, body: String) = ReplyTopicRequestImpl(topicId, body).request(client)

    override suspend fun editPost(postId: Int, body: String) = EditPostRequestImpl(postId, body).request(client)

    override suspend fun search(mode: String?, query: String?, page: Int?) = GetHomeSearchRequestImpl(mode, query, page).request(client)

    override suspend fun getMatchesListing(limit: Int?, sort: String?, cursorString: String?) = GetMatchesListingRequestImpl(limit, sort, cursorString).request(client)

    override suspend fun getMatch(matchId: Long, before: Int?, after: Int?, limit: Int?) = GetMatchRequestImpl(matchId, before, after, limit).request(client)

    override suspend fun getMultiplayerRooms(
        limit: Int?, mode: String?, seasonId: String?, sort: String?, typeGroup: String?, category: String?
    ) = GetMultiplayerRoomsRequestImpl(limit, mode, seasonId, sort, typeGroup, category).request(client)

    override suspend fun getMultiplayerScores(
        roomId: Int,
        playlistId: Int,
        limit: Int?,
        sort: String?,
        cursorString: String?
    ) = GetMultiplayerScoresRequestImpl(roomId, playlistId, limit, sort, cursorString).request(client)

    override suspend fun getNewsListing(limit: Int?, year: Int?, cursorString: String?) = GetNewsListingRequestImpl(limit, year, cursorString).request(client)

    override suspend fun getNewsPost(slug: String, key: String?) = GetNewsPostRequestImpl(slug, key).request(client)

    override suspend fun revokeToken() = RevokeTokenRequestImpl().request(client)

    override suspend fun getKudosuRanking(page: Int?) = GetKudosuRankingRequestImpl(page).request(client)

    override suspend fun getRanking(
        rankingType: RankingType,
        mode: Ruleset,
        country: String?,
        cursor: Rankings.Cursor?,
        filter: String?,
        spotlight: String?,
        variant: String?
    ) = GetRankingRequestImpl(rankingType, mode, country, cursor, filter, spotlight, variant).request(client)

    override suspend fun getSpotlights() = GetSpotlightsRequestImpl().request(client)

    override suspend fun getWikiPage(locale: String, path: String) = GetWikiPageRequestImpl(locale, path).request(client)

    override suspend fun lookupBeatmap(checksum: String?, filename: String?, id: Int?) = LookupBeatmapRequestImpl(checksum, filename, id).request(client)

    override suspend fun getTeam(team: String, mode: Ruleset?) = GetTeamRequestImpl(team, mode).request(client)




    override suspend fun chatKeepalive(historySince: Int?, since: Long?) = ChatKeepaliveRequestImpl(historySince, since).request(client)

    override suspend fun getChatUpdates(historySince: Int?, since: Long?, includes: List<String>?) = GetChatUpdatesRequestImpl(historySince, since, includes).request(client)

    override suspend fun markChannelAsRead(channelId: Int, messageId: Long) = MarkChannelAsReadRequestImpl(channelId, messageId).request(client)

    override suspend fun lockTopic(topicId: Int, lock: Boolean) = LockTopicRequestImpl(topicId, lock).request(client)

    override suspend fun pinTopic(topicId: Int, pin: TopicPinType) = PinTopicRequestImpl(topicId, pin).request(client)

    override suspend fun getRoom(roomId: Int) = GetRoomRequestImpl(roomId).request(client)

    override suspend fun getRoomLeaderboard(roomId: Int, limit: Int?, page: Int?) = GetRoomLeaderboardRequestImpl(roomId, limit, page).request(client)

    override suspend fun getDailyChallenge(date: String?, withLeaderboard: Boolean, leaderboardLimit: Int?) = GetDailyChallengeRequestImpl(date, withLeaderboard, leaderboardLimit).request(client)

    override suspend fun getDailyChallenges(limit: Int) = GetDailyChallengesRequestImpl(limit).request(client)

    override suspend fun getUserMedals(user: String, catalog: MedalCatalog, mode: Ruleset) = catalog.achievedBy(getUser(user, mode))
}
