package com.animekun32.sdk

import com.animekun32.endpoints.responses.beatmap_pack.BeatmapPackResponse
import com.animekun32.endpoints.responses.beatmaps.BeatmapDifficultyAttributesResponse
import com.animekun32.endpoints.responses.beatmaps.BeatmapsResponse
import com.animekun32.endpoints.responses.beatmaps.UserBeatmapsScoresResponse
import com.animekun32.endpoints.responses.beatmapset_discussions.BeatmapsetDiscussionPostsResponse
import com.animekun32.endpoints.responses.beatmapset_discussions.BeatmapsetDiscussionResponse
import com.animekun32.endpoints.responses.beatmapset_discussions.BeatmapsetDiscussionVotesResponse
import com.animekun32.endpoints.responses.beatmapsets.BeatmapsetEventsResponse
import com.animekun32.endpoints.responses.beatmapsets.SearchBeatmapsetResponse
import com.animekun32.endpoints.responses.changelog.BuildResponse
import com.animekun32.endpoints.responses.chat.CreateNewPMResponse
import com.animekun32.endpoints.responses.chat.GetChannelResponse
import com.animekun32.endpoints.responses.chat.ChatKeepaliveResponse
import com.animekun32.endpoints.responses.chat.ChatUpdatesResponse
import com.animekun32.models.teams.TeamExtended
import com.animekun32.endpoints.responses.events.EventsResponse
import com.animekun32.endpoints.responses.forums.CreateTopicResponse
import com.animekun32.endpoints.responses.forums.ForumAndTopicsResponse
import com.animekun32.endpoints.responses.forums.ForumTopicAndPostsResponse
import com.animekun32.endpoints.responses.forums.ForumTopicResponse
import com.animekun32.endpoints.responses.matches.MatchResponse
import com.animekun32.endpoints.responses.matches.MatchesResponse
import com.animekun32.endpoints.responses.news.NewsListingResponse
import com.animekun32.endpoints.responses.rankings.KudosuRankingResponse
import com.animekun32.endpoints.responses.rankings.SpotlightsRankingResponse
import com.animekun32.endpoints.responses.scores.ScoreResponse
import com.animekun32.endpoints.responses.users.SearchBeatmapsPassedResponse
import com.animekun32.endpoints.responses.users.UsersResponse
import com.animekun32.enums.*
import com.animekun32.events.impl.Event
import com.animekun32.models.beatmaps.*
import com.animekun32.models.changelog.Build
import com.animekun32.models.chat.ChatChannel
import com.animekun32.models.chat.ChatMessage
import com.animekun32.models.comments.CommentBundle
import com.animekun32.models.forums.Forum
import com.animekun32.models.forums.ForumPost
import com.animekun32.models.forums.ForumTopic
import com.animekun32.models.home.Search
import com.animekun32.models.multiplayer.MultiplayerScores
import com.animekun32.models.multiplayer.DailyChallenge
import com.animekun32.models.medals.MedalCatalog
import com.animekun32.models.medals.UserMedal
import com.animekun32.models.multiplayer.RoomLeaderboard
import com.animekun32.models.multiplayer.Room
import com.animekun32.models.news.NewsPost
import com.animekun32.models.rankings.Rankings
import com.animekun32.models.scores.Score
import com.animekun32.models.users.KudosuHistory
import com.animekun32.models.users.User
import com.animekun32.models.users.UserRelation
import com.animekun32.models.wiki.WikiPage

interface OsuSDK {

    /**
     *  Get Beatmap Packs
     *
     *  Returns a list of beatmap packs.
     *
     *  @param type (Optional) of the beatmap packs to be returned. Defaults to standard.
     *  @param cursor (Optional) for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmap-packs
     */
    suspend fun getBeatmapPacks(type: BeatmapPackType? = BeatmapPackType.STANDARD, cursor: String? = ""): BeatmapPackResponse

    /**
     *  Get Beatmap Pack
     *
     *  Gets the beatmap pack for the specified beatmap pack tag.
     *
     *  @param pack The tag of the beatmap pack to be returned.
     *  @param legacyOnly (Optional) Whether or not to consider lazer scores for user completion data. Defaults to false.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmap-pack
     */
    suspend fun getBeatmapPack(pack: String, legacyOnly: Boolean? = false): BeatmapPack

    /**
     *  Get a User Beatmap score
     *
     *  Return a User's score on a Beatmap
     *
     *  @param beatmapId Id of the Beatmap.
     *  @param userId Id of the User.
     *  @param legacyOnly (Optional) Whether or not to exclude lazer scores. Defaults to false.
     *  @param mode (Optional) The Ruleset to get scores for.
     *  @param mods (Optional) An array of matching Mods, or none // TODO.
     *
     *  The position returned depends on the requested mode and mods.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-a-user-beatmap-score
     */
    suspend fun getUserBeatmapScore(
        beatmapId: Int,
        userId: Int,
        legacyOnly: Boolean? = false,
        mode: Ruleset? = Ruleset.OSU,
        mods: String? = ""
    ): BeatmapUserScore

    /**
     *  Get a User Beatmap scores
     *
     *  Return a User's scores on a Beatmap
     *
     *  @param beatmapId Id of the Beatmap.
     *  @param userId Id of the User.
     *  @param legacyOnly (Optional) Whether or not to exclude lazer scores. Defaults to false.
     *  @param mode (Optional) The Ruleset to get scores for.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-a-user-beatmap-scores
     */
    suspend fun getUserBeatmapScores(
        beatmapId: Int,
        userId: Int,
        legacyOnly: Boolean? = false,
        mode: Ruleset? = Ruleset.OSU
    ): UserBeatmapsScoresResponse

    /**
     *  Get Beatmap scores
     *
     *  Returns the top scores for a beatmap. Depending on user
     *  preferences, this may only show legacy scores.
     *
     *  @param beatmapId Id of the Beatmap.
     *  @param legacyOnly (Optional) Whether or not to exclude lazer scores. Defaults to false.
     *  @param mode (Optional) The Ruleset to get scores for.
     *  @param mods (Optional) An array of matching Mods, or none // TODO.
     *  @param type (Optional) Beatmap score ranking type // TODO.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmap-scores
     */
    suspend fun getBeatmapScores(
        beatmapId: Int,
        legacyOnly: Boolean? = false,
        mode: Ruleset? = Ruleset.OSU,
        mods: String? = "",
        type: String? = ""
    ): BeatmapScores

    /**
     *  Get Beatmaps
     *
     *  Returns a list of beatmaps.
     *
     *  @param ids Beatmap IDs to be returned. Specify once for each beatmap
     *  ID requested. Up to 50 beatmaps can be requested at once.
     *
     *  This method will return an empty list if don't specify ids
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmaps
     */
    suspend fun getBeatmaps(ids: List<Int>? = listOf()): BeatmapsResponse

    /**
     *  Get Beatmap
     *
     *  Gets beatmap data for the specified beatmap ID.
     *
     *  @param beatmapId The ID of the beatmap.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmap
     */
    suspend fun getBeatmap(beatmapId: Int): Beatmap

    /**
     *  Get Beatmap Attributes
     *
     *  Returns difficulty attributes of beatmap with specific mode and mods combination.
     *
     *  @param beatmapId The ID of the beatmap.
     *  @param mods array of mods
     *  @param mode Ruleset of the difficulty attributes. Only valid if it's the
     *  beatmap ruleset or the beatmap can be converted to the specified ruleset.
     *  Defaults to ruleset of the specified beatmap.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmap-attributes
     */
    suspend fun getBeatmapAttributes(beatmapId: Int, mods: List<ModLegacy>, mode: Ruleset): BeatmapDifficultyAttributesResponse

    /**
     *  Get Beatmapset Discussion Posts
     *
     *  Returns the posts of beatmapset discussions.
     *
     *  @param beatmapsetDiscussionId id of the BeatmapsetDiscussion.
     *  @param limit Maximum number of results.
     *  @param page Search result page.
     *  @param sort for NEWEST first; id_asc for OLDEST first. Defaults to NEWEST.
     *  @param types first, reply, system are the valid values. Defaults to reply
     *  @param userId The id of the User.
     *  @param withDeleted This param has no effect as api calls do not currently receive group permissions.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmapset-discussion-posts
     */
    suspend fun getBeatmapsetDiscussionPosts(
        beatmapsetDiscussionId: String? = null,
        limit: Int? = 100,
        page: Int? = null,
        sort: Sort? = Sort.NEWEST,
        types: List<BeatmapsetDiscussionPostTypes>? = listOf(BeatmapsetDiscussionPostTypes.REPLY),
        userId: String? = null,
        withDeleted: String? = null
    ): BeatmapsetDiscussionPostsResponse

    /**
     *  Get Beatmapset Discussion Votes
     *
     *  Returns the votes given to beatmapset discussions.
     *
     *  @param beatmapsetDiscussionId id of the BeatmapsetDiscussion.
     *  @param limit Maximum number of results.
     *  @param page Search result page.
     *  @param receiver The id of the User receiving the votes.
     *  @param score 1 for up vote, -1 for down vote.
     *  @param sort for NEWEST first; id_asc for OLDEST first. Defaults to NEWEST.
     *  @param userId The id of the User.
     *  @param withDeleted This param has no effect as api calls do not currently receive group permissions.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmapset-discussion-votes
     */
    suspend fun getBeatmapsetDiscussionVotes(
        beatmapsetDiscussionId: String? = null,
        limit: Int? = 100,
        page: Int? = null,
        receiver: String? = null,
        score: String? = null,
        sort: Sort? = Sort.NEWEST,
        userId: String? = null,
        withDeleted: String? = null
    ): BeatmapsetDiscussionVotesResponse

    /**
     *  Get Beatmapset Discussions
     *
     *  Returns a list of beatmapset discussions.
     *
     *  @param beatmapId id of the Beatmap.
     *  @param beatmapsetId id of the Beatmapset.
     *  @param beatmapsetStatus One of all, ranked, qualified, disqualified, never_qualified. Defaults to all. TODO: better descriptions.
     *  @param limit Maximum number of results.
     *  @param messageTypes suggestion, problem, mapper_note, praise, hype, review. Blank defaults to all types. TODO: better descriptions.
     *  @param onlyUnresolved true to show only unresolved issues; false, otherwise. Defaults to false.
     *  @param page Search result page.
     *  @param sort for NEWEST first; id_asc for OLDEST first. Defaults to NEWEST.
     *  @param userId The id of the User.
     *  @param withDeleted This param has no effect as api calls do not currently receive group permissions.
     *  @param cursorString CursorString for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-beatmapset-discussions
     */
    suspend fun getBeatmapsetDiscussion(
        beatmapId: String? = null,
        beatmapsetId: String? = null,
        beatmapsetStatus: String? = null,
        limit: Int? = 100,
        messageTypes: List<String>? = null,
        onlyUnresolved: Boolean? = false,
        page: Int? = null,
        sort: Sort? = Sort.NEWEST,
        userId: String? = null,
        withDeleted: String? = null,
        cursorString: String? = null,
    ): BeatmapsetDiscussionResponse

    /**
     *  Search Beatmapset
     *
     *  Searches beatmapsets. Every filter is optional.
     *
     *  @param cursorString CursorString for pagination.
     *  @param query Text to search for; supports osu! website search syntax.
     *  @param mode Only beatmapsets with a beatmap in this ruleset.
     *  @param status One of: any, leaderboard, ranked, qualified, loved, favourites, pending, wip, graveyard, mine.
     *  @param genre Genre id.
     *  @param language Language id.
     *  @param extra Any of: video, storyboard.
     *  @param general Any of: recommended, converts, follows, spotlights, featured_artists.
     *  @param nsfw Whether to include explicit content.
     *  @param played Supporter only. One of: any, played, unplayed.
     *  @param ranks Supporter only. Any of: XH, X, SH, S, A, B, C, D.
     *  @param sort Field and direction, e.g. `ranked_desc` or `title_asc`. Fields: artist, creator, difficulty, favourites, nominations, plays, ranked, rating, relevance, title, updated.
     *
     *  The osu! API docs do not document these filters; they come from the osu-web source code.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#search-beatmapset
     */
    suspend fun searchBeatmapset(
        cursorString: String? = null,
        query: String? = null,
        mode: Ruleset? = null,
        status: String? = null,
        genre: Int? = null,
        language: Int? = null,
        extra: List<String>? = null,
        general: List<String>? = null,
        nsfw: Boolean? = null,
        played: String? = null,
        ranks: List<String>? = null,
        sort: String? = null
    ): SearchBeatmapsetResponse

    suspend fun getBeatmapset(beatmapsetId: Int): Beatmapset

    suspend fun getBeatmapsetEvents(): BeatmapsetEventsResponse

    /**
     *  Get Changelog Build
     *
     *  Returns details of the specified build.
     *
     *  @param stream (Optional) Update stream name.
     *  @param build (Optional) Build version.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-changelog-build
     */
    suspend fun getChangelogBuild(stream: String, build: String): Build

    /**
     *  Get Changelog Listing
     *
     *  Returns a listing of update streams, builds, and changelog entries.
     *
     *  @param from (Optional) Minimum build version.
     *  @param maxId (Optional) Maximum build ID.
     *  @param stream (Optional) Stream name to return builds from.
     *  @param to (Optional) Maximum build version.
     *  @param messageFormats (Optional) html, markdown. Default to both.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-changelog-listing
     */
    suspend fun getChangelogListing(
        from: String? = null,
        maxId: Int? = null,
        stream: String? = null,
        to: String? = null,
        messageFormats: List<String>? = listOf("html, markdown")
    ): BuildResponse

    /**
     *  Lookup Changelog Build
     *
     *  Returns details of the specified build.
     *
     *  @param build (Optional) Build version, update stream name, or build ID.
     *  @param messageFormats (Optional) html, markdown. Default to both.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#lookup-changelog-build
     */
    suspend fun lookupChangelogBuild(build: String, messageFormats: List<String>? = listOf("html, markdown")): Build

    /**
     *  Create New PM (Require CHAT_WRITE scope)
     *
     *  This endpoint allows you to create a new PM channel.
     *
     *  @param targetId user_id of user to start PM with
     *  @param message message to send
     *  @param isAction (Optional) whether the message is an action. Defaults to false
     *  @param uuid (Optional) client-side message identifier which will be sent back in response and websocket json.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#create-new-pm
     */
    suspend fun sendPM(
        targetId: Int, message: String, isAction: Boolean = false, uuid: String? = null
    ): CreateNewPMResponse

    /**
     * Get Friends list (Require FRIENDS_READ scope)
     *
     * This endpoint return all of your friend in a list
     *
     * if your api version is less than 20241022 the attributes
     * `relationType` and `mutual` will always be null.
     *
     * implements the endpoint: https://osu.ppy.sh/docs/index.html#get-apiv2friends
     */
    suspend fun getFriends(): List<UserRelation>

    /**
     *  Get Channel List (Require CHAT_READ scope)
     *
     *  This endpoint returns a list of all joinable public channels.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-channel-list
     */
    suspend fun getChannelList(): List<ChatChannel>

    /**
     *  Get Channel (Require CHAT_READ scope)
     *
     *  Gets details of a chat channel.
     *
     *  @param channelId ID of the channel.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-channel
     */
    suspend fun getChannel(channelId: Int): GetChannelResponse

    /**
     *  Get Channel Messages (Require CHAT_READ scope)
     *
     *  This endpoint returns the chat messages for a specific channel.
     *
     *  @param channelId The ID of the channel to retrieve messages for
     *  @param limit number of messages to return (max of 50)
     *  @param since messages after the specified message id will be returned
     *  @param until messages up to but not including the specified message id will be returned
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-channel-messages
     */
    suspend fun getChannelMessages(
        channelId: Int, limit: Int? = 50, since: Int? = null, until: Int? = null
    ): List<ChatMessage>

    /**
     *  Send Message to Channel (Require CHAT_WRITE scope)
     *
     *  This endpoint returns the chat messages for a specific channel.
     *
     *  @param channelId The channel_id of the channel to send message to
     *  @param message message to send
     *  @param isAction whether the message is an action
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#send-message-to-channel
     */
    suspend fun sendMessageChannel(channelId: Int, message: String, isAction: Boolean = false): ChatMessage

    /**
     *  Join Channel (Require CHAT_WRITE_MANAGE scope)
     *
     *  This endpoint allows you to join a public or multiplayer channel.
     *
     *  @param channelId The channel_id of the channel
     *  @param userId The user_id user.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#join-channel
     */
    suspend fun joinChannel(channelId: Int, userId: Int): ChatChannel

    /**
     *  Join Channel (Require CHAT_WRITE_MANAGE scope)
     *
     *  This endpoint allows you to leave a public channel.
     *
     *  @param channelId The channel_id of the channel
     *  @param userId The user_id user.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#leave-channel
     */
    suspend fun leaveChannel(channelId: Int, userId: Int)

    /**
     * Download Score
     *
     * This method returns ByteArray from Score
     *
     * @param scoreId Id of the Score
     * @param isOldFormat If your score ID is in the old format (https://osu.ppy.sh/scores/osu/4459998279)
     * this param should be true, or if is in new format (https://osu.ppy.sh/scores/1695006824) you can
     * ignore this param. Defaults to false.
     *
     * implements endpoint: https://osu.ppy.sh/docs/index.html#get-apiv2scoresscoredownload
     */
    suspend fun downloadScore(scoreId: Long, isOldFormat: Boolean? = false): ByteArray

    /**
     *  Get Scores
     *
     *  Returns all passed scores. Up to 1000 scores will be returned in
     *  order of oldest to latest. Most recent scores will be returned if
     *  cursor_string parameter is not specified.
     *
     *  Obtaining new scores that arrived after the last request can be done
     *  by passing cursor_string parameter from the previous request.
     *
     *  @param mode (Optional) The Ruleset to get scores for.
     *  @param cursorString (Optional) Next set of scores
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-scores97
     */
    suspend fun getScore(mode: Ruleset? = Ruleset.OSU, cursorString: String? = null): ScoreResponse

    /**
     *  Get User
     *
     *  This endpoint returns the detail of specified user.
     *
     *  @param user Id or @-prefixed username of the user. Previous usernames are also checked in some cases.
     *  @param mode (Optional) osu mode will be used if not specified.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-user
     */
    suspend fun getUser(user: String, mode: Ruleset = Ruleset.OSU): User

    /**
     *  Get Users
     *
     *  Returns list of users.
     *
     *  @param ids User id to be returned. Specify once for each user id requested. Up to 50 users can be requested at once.
     *  @param includeVariantStatistics (Optional) Whether to additionally include statistics variants (default: true).
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-users
     */
    suspend fun getUsers(ids: List<String>, includeVariantStatistics: Boolean? = true): UsersResponse

    /**
     *  Get User Kudosu
     *
     *  Returns kudosu history
     *
     *  @param userId Id of the user.
     *  @param limit (Optional) Maximum number of results. defaults to 50
     *  @param offset (Optional) Result offset for pagination. defaults to 0
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-user-kudosu
     */
    suspend fun getUserKudosu(userId: Int, limit: Int? = 50, offset: String? = "0"): List<KudosuHistory>

    /**
     *  Get User Scores
     *
     *  This method returns the scores of specified user.
     *
     *  @param userId Id of the user.
     *  @param type (Optional) Score type.
     *  @param legacyOnly (Optional) Whether or not to exclude lazer scores. Defaults to false
     *  @param includeFails (Optional) Only for recent scores, include scores of failed plays. Set to true to include them. Defaults to false.
     *  @param mode (Optional) Mode of the scores to be returned. Defaults to osu mode.
     *  @param offset (Optional) Result offset for pagination. default is 0
     *  @param limit (Optional) Maximum number of results. default is 100
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-user-scores
     */
    suspend fun getUserScore(
        userId: Int,
        type: ScoreType? = ScoreType.RECENT,
        legacyOnly: Boolean? = false,
        includeFails: Boolean? = false,
        mode: Ruleset? = Ruleset.OSU,
        offset: Int? = 0,
        limit: Int? = 100
    ): List<Score>

    /**
     *  Get User Beatmaps
     *
     *  Returns the beatmaps of specified user.
     *
     *  @param userId Id of the user.
     *  @param type Beatmap type.
     *  @param offset (Optional) Result offset for pagination. default is 0
     *  @param limit (Optional) Maximum number of results. default is 100
     *
     *  When type is MOST_PLAYED only Beatmapset will not be null
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-user-beatmaps
     */
    suspend fun getUserBeatmaps(
        userId: Int,
        type: BeatmapPlaycountType,
        offset: Int? = 0,
        limit: Int? = 100
    ): List<BeatmapPlayCount>

    /**
     *  Get User Recent Activity
     *
     *  Returns recent activity.
     *
     *  @param userId Id of the user.
     *  @param offset (Optional) Result offset for pagination. default is 0
     *  @param limit (Optional) Maximum number of results. default is 100
     *
     *  https://osu.ppy.sh/docs/index.html#get-user-recent-activity
     */
    suspend fun getUserRecentActivity(userId: Int, offset: Int? = 0, limit: Int? = 100): List<Event>

    /**
     *  Search Beatmaps Passed
     *
     *  Searches for the Beatmaps a User has passed by Beatmapset.
     *
     *  @param userId Id of the user.
     *  @param beatmapsetIds (Optional) The list of Beatmapset.
     *  @param excludeConverts (Optional) Whether or not to exclude converts.
     *  @param isLegacy (Optional) Whether or not to consider legacy scores. Leave empty for all scores.
     *  @param noDiffReduction (Optional) Whether or not to exclude diff reduction mods. Defaults to true.
     *  @param rulesetId (Optional) The Ruleset ID. Leave empty for all rulesets.
     *
     *  https://osu.ppy.sh/docs/index.html#search-beatmaps-passed
     */
    suspend fun searchBeatmapsPassed(
        userId: Int,
        beatmapsetIds: List<Int>? = listOf(),
        excludeConverts: Boolean? = false,
        isLegacy: Boolean? = true,
        noDiffReduction: Boolean? = true,
        rulesetId: Int? = null
    ): SearchBeatmapsPassedResponse

    /**
     *  Get Own Data
     *
     *  Similar to Get User but with authenticated user (token owner) as user id.
     *
     *  @param mode (Optional) osu mode will be used if not specified.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-own-data
     */
    suspend fun getOwnData(mode: Ruleset? = Ruleset.OSU): User

    /**
     *  Get Comments
     *
     *  Returns a list of comments and their replies up to 2 levels deep.
     *
     *  @param after (Optional) Return comments after the specified comment id.
     *  @param commentableType (Optional) The type of resource to get comments for.
     *  @param commentableId (Optional) The id of the resource to get comments for.
     *  @param cursor (Optional) Pagination option. See CommentSort for detail.
     *  @param parentId (Optional) Limit to comments which are reply to the specified id. Specify 0 to get top level comments.
     *  @param sort (Optional) Sort option as defined in CommentSort. Defaults to NEW for guests and user-specified default when authenticated.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-comments
     */
    suspend fun getComments(
        after: Int? = null,
        commentableType: String? = null,
        commentableId: Int? = null,
        cursor: String? = null,
        parentId: Int? = null,
        sort: CommentSort? = CommentSort.NEW
    ): CommentBundle

    /**
     *  Get Comment
     *
     *  Gets a comment and its replies up to 2 levels deep.
     *
     *  @param commentId The comment ID.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-comment
     */
    suspend fun getComment(commentId: Int): CommentBundle

    /**
     *  Get Events
     *
     *  Returns a collection of Events in order of creation time.
     *
     *  @param sort (Optional) Sorting option. Valid values are id_desc (default) and id_asc.
     *  @param cursorString (Optional) CursorString for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-events
     */
    suspend fun getEvents(
        sort: String? = "id_desc",
        cursorString: String? = null
    ): EventsResponse

    /**
     *  Get Topic Listing
     *
     *  Get a sorted list of topics, optionally from a specific forum
     *
     *  @param forumId Id of a specific forum to get topics from.
     *  @param sort Topic sorting option. Valid values are new (default) and old. Both sort by the topic's last post time.
     *  @param limit Maximum number of topics to be returned (50 at most and by default).
     *  @param cursorString for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-topic-listing
     */
    suspend fun getTopicListing(
        forumId: String? = null,
        sort: String? = "new",
        limit: Int? = 50,
        cursorString: String? = null
    ): ForumTopicResponse

    /**
     *  Get Topic and Posts
     *
     *  Get topic and its posts.
     *
     *  @param topicId Id of the topic.
     *  @param sort Post sorting option. Valid values are id_asc (default) and id_desc.
     *  @param limit Maximum number of posts to be returned (20 default, 50 at most).
     *  @param start First post id to be returned with sort set to id_asc. This parameter is ignored if cursor_string is specified.
     *  @param end First post id to be returned with sort set to id_desc. This parameter is ignored if cursor_string is specified.
     *  @param cursorString for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-topic-and-posts
     */
    suspend fun getTopicAndPosts(
        topicId: Int,
        sort: String? = "id_asc",
        limit: Int? = 20,
        start: String? = null,
        end: String? = null,
        cursorString: String? = null,
    ): ForumTopicAndPostsResponse

    /**
     *  Get Forum Listing
     *
     *  Get top-level forums and their subforums (max 2 deep).

     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-forum-listing
     */
    suspend fun getForumListing(): List<Forum>

    /**
     *  Get Forum and Topics
     *
     *  Get a forum by id, its pinned topics, recent topics, and its subforums.
     *
     *  @param forumId Id of the forum.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-forum-and-topics
     */
    suspend fun getForumAndTopics(forumId: Int): ForumAndTopicsResponse

    /**
     *  Create Topic
     *
     *  Create a new topic.
     *
     *  @param body Content of the topic.
     *  @param forumId Forum to create the topic in.
     *  @param title Title of the topic.
     *  @param withPoll Enable this to also create poll in the topic (default: false).
     *  @param pollHideResults Enable this to hide result until voting period ends (default: false).
     *  @param pollLengthDays Number of days for voting period. 0 means the voting will never ends (default: 0). This parameter is required if hide_results option is enabled.
     *  @param pollMaxOptions Maximum number of votes each user can cast (default: 1).
     *  @param pollOptions Newline-separated list of voting options. BBCode is supported.
     *  @param pollTitle Title of the poll.
     *  @param pollVoteChange Enable this to allow user to change their votes (default: false).
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#create-topic
     */
    suspend fun createTopic(
        body: String,
        forumId: Int,
        title: String,
        withPoll: Boolean? = false,
        pollHideResults: Boolean? = false,
        pollLengthDays: Int? = 0,
        pollMaxOptions: Int? = 1,
        pollOptions: String? = null,
        pollTitle: String? = null,
        pollVoteChange: Boolean? = false
    ): CreateTopicResponse

    /**
     *  Edit Topic
     *
     *  Edit topic. Only title can be edited through this endpoint.
     *
     *  @param topicId Id of the topic.
     *  @param title New topic title.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#edit-topic
     */
    suspend fun editTopic(topicId: Int, title: String): ForumTopic

    /**
     *  Reply Topic
     *
     *  Create a post replying to the specified topic.
     *
     *  @param topicId Id of the topic.
     *  @param body Content of the reply post.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#reply-topic
     */
    suspend fun replyTopic(topicId: Int, body: String): ForumPost

    /**
     *  Edit Post
     *
     *  Edit specified forum post.
     *
     *  @param postId Id of the post.
     *  @param body New post content in BBCode format.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#edit-post
     */
    suspend fun editPost(postId: Int, body: String): ForumPost

    /**
     *  Search
     *
     *  Searches users and wiki pages.
     *
     *  @param mode (Optional) Either all, user, or wiki_page. Default is all.
     *  @param query (Optional) Search keyword.
     *  @param page Search result page. Ignored for mode all.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#search
     */
    suspend fun search(
        mode: String? = "all", query: String? = null, page: Int? = null,
    ): Search

    /**
     *  Get Matches Listing
     *
     *  Returns a list of matches.
     *
     *  @param limit (Optional) Maximum number of matches (50 default, 1 minimum, 50 maximum).
     *  @param sort (Optional) id_desc for newest first; id_asc for oldest first. Defaults to id_desc.
     *  @param cursorString for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-matches-listing
     */
    suspend fun getMatchesListing(
        limit: Int? = 50, sort: String? = "id_desc", cursorString: String? = null
    ): MatchesResponse

    /**
     *  Get Match
     *
     *  Returns details of the specified match.
     *
     *  @param matchId Match ID.
     *  @param before (Optional) Filter for match events before the specified MatchEvent.id.
     *  @param after (Optional) Filter for match events after the specified MatchEvent.id.
     *  @param limit (Optional) Maximum number of match events (100 default, 1 minimum, 101 maximum).
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-match
     */
    suspend fun getMatch(
        matchId: Long,
        before: Int? = null,
        after: Int? = null,
        limit: Int? = 100
    ): MatchResponse

    /**
     *  Get Multiplayer Rooms
     *
     *  Returns a list of multiplayer rooms.
     *
     *  @param limit (Optional) Maximum number of results.
     *  @param mode (Optional) Filter mode; active (default), all, ended, participated, owned.
     *  @param seasonId (Optional) Season ID to return Rooms from.
     *  @param sort (Optional) Sort order; ended, created.
     *  @param typeGroup (Optional) playlists (default) or realtime.
     *  @param category (Optional) normal, spotlight, featured_artist or daily_challenge. Not in the official docs; it comes from the osu-web source.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-multiplayer-rooms
     */
    suspend fun getMultiplayerRooms(
        limit: Int? = null,
        mode: String? = "active",
        seasonId: String? = null,
        sort: String? = null,
        typeGroup: String? = "playlists",
        category: String? = null
    ): List<Room>

    /**
     *  Get Scores
     *
     *  Returns a list of scores for specified playlist item.
     *
     *  @param roomId Id of the room.
     *  @param playlistId Id of the playlist item
     *  @param limit (Optional) Number of scores to be returned.
     *  @param sort (Optional) score_asc or score_desc.
     *  @param cursorString (Optional) for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-scores
     */
    suspend fun getMultiplayerScores(
        roomId: Int,
        playlistId: Int,
        limit: Int? = null,
        sort: String? = null,
        cursorString: String? = null
    ): MultiplayerScores

    /**
     *  Get News Listing
     *
     *  Returns a list of news posts and related metadata.
     *
     *  @param limit (Optional) Maximum number of posts (12 default, 1 minimum, 21 maximum).
     *  @param year Year to return posts from.
     *  @param cursorString for pagination.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-news-listing
     */
    suspend fun getNewsListing(
        limit: Int? = 12, year: Int? = null, cursorString: String? = null
    ): NewsListingResponse

    /**
     *  Get News Post
     *
     *  Returns details of the specified news post.
     *
     *  @param slug News post slug or ID.
     *  @param key Unset to query by slug, or id to query by ID.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-news-post
     */
    suspend fun getNewsPost(
        slug: String, key: String? = null
    ): NewsPost

    /**
     *  Revoke current token
     *
     *  Revokes currently authenticated token.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#revoke-current-token
     */
    suspend fun revokeToken()

    /**
     *  Get Kudosu Ranking
     *
     *  Gets the kudosu ranking.
     *
     *  @param page (Optional) Ranking page.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-kudosu-ranking
     */
    suspend fun getKudosuRanking(page: Int? = null): KudosuRankingResponse

    /**
     *  Get Ranking
     *
     *  Gets the current ranking for the specified type and game mode.
     *
     *  @param rankingType
     *  @param mode
     *  @param country (Optional) Filter ranking by country code. Only available for type of global.
     *  @param cursor (Optional) Cursor
     *  @param filter (Optional) Either all (default) or friends.
     *  @param spotlight (Optional) The id of the spotlight if type is charts. Ranking for latest spotlight will be returned if not specified.
     *  @param variant (Optional) Filter ranking to specified mode variant. For ruleset of mania, it's either 4k or 7k. Only available for type of global.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-ranking
     */
    suspend fun getRanking(
        rankingType: RankingType,
        mode: Ruleset,
        country: String? = null,
        cursor: Rankings.Cursor? = null,
        filter: String? = "all",
        spotlight: String? = null,
        variant: String? = null
    ): Rankings

    /**
     *  Get Spotlights
     *
     *  Gets the list of spotlights.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-spotlights
     */
    suspend fun getSpotlights(): SpotlightsRankingResponse

    /**
     *  Get Wiki Page
     *
     *  The wiki article or image data.
     *
     *  @param locale Two-letter language code of the wiki page.
     *  @param path The path name of the wiki page.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-wiki-page
     */
    suspend fun getWikiPage(locale: String, path: String): WikiPage

    /**
     *  Lookup Beatmap
     *
     *  Returns a beatmap, looked up by checksum, filename or id. At least one must be given.
     *
     *  @param checksum (Optional) A beatmap checksum.
     *  @param filename (Optional) A filename to lookup.
     *  @param id (Optional) A beatmap ID to lookup.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#lookup-beatmap
     */
    suspend fun lookupBeatmap(checksum: String? = null, filename: String? = null, id: Int? = null): Beatmap

    /**
     *  Get Team
     *
     *  Returns the details of a team, including its leader, members and statistics.
     *
     *  @param team Id or `@`-prefixed short name of the team (e.g. `1` or `@TEAM`).
     *  @param mode (Optional) The Ruleset to get the team statistics for. The default ruleset of the team is used if not specified.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-team
     */
    suspend fun getTeam(team: String, mode: Ruleset? = null): TeamExtended

    /**
     *  Chat Keepalive
     *
     *  Request periodically to reset the chat activity timeout. Also returns an updated list of recent silences.
     *
     *  @param historySince (Optional) UserSilences after the specified id to return. Takes precedence over since.
     *  @param since (Optional) UserSilences after the specified message_id to return.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#chat-keepalive
     */
    suspend fun chatKeepalive(historySince: Int? = null, since: Long? = null): ChatKeepaliveResponse

    /**
     *  Get Updates
     *
     *  Returns the list of channels the current user is in along with an updated list of silences.
     *
     *  @param historySince (Optional) UserSilences after the specified id to return. Takes precedence over since.
     *  @param since (Optional) UserSilences after the specified message_id to return.
     *  @param includes (Optional) Fields to include in the response: `presence`, `silences`. Returns all if not specified.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#get-updates
     */
    suspend fun getChatUpdates(historySince: Int? = null, since: Long? = null, includes: List<String>? = null): ChatUpdatesResponse

    /**
     *  Mark Channel as Read
     *
     *  Marks the channel as read up to the given message id. The read marker cannot be moved backwards.
     *
     *  @param channelId The channel_id of the channel to mark as read.
     *  @param messageId The message_id of the message to mark as read up to.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#mark-channel-as-read
     */
    suspend fun markChannelAsRead(channelId: Int, messageId: Long)

    /**
     *  Lock Topic
     *
     *  Locks or unlocks a forum topic. Requires the `forum.write_manage` scope.
     *
     *  @param topicId Id of the topic.
     *  @param lock `true` to lock the topic, `false` to unlock it.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#lock-topic
     */
    suspend fun lockTopic(topicId: Int, lock: Boolean)

    /**
     *  Pin Topic
     *
     *  Pins, or unpins, a forum topic. Requires the `forum.write_manage` scope.
     *
     *  @param topicId Id of the topic.
     *  @param pin UNPIN to unpin, STICKY for a sticky topic, ANNOUNCEMENT for an announcement.
     *
     *  implements endpoint: https://osu.ppy.sh/docs/index.html#pin-topic
     */
    suspend fun pinTopic(topicId: Int, pin: TopicPinType)

    /**
     *  Get Room
     *
     *  Returns one multiplayer room, including its playlist.
     *
     *  @param roomId The id of the room.
     *
     *  Not in the official docs; behavior taken from the osu-web source (needs the public scope).
     */
    suspend fun getRoom(roomId: Int): Room

    /**
     *  Get Room Leaderboard
     *
     *  Returns the leaderboard of a room, best first.
     *
     *  @param roomId The id of the room.
     *  @param limit (Optional) Number of rows, 1 to 50.
     *  @param page (Optional) Page of rows.
     *
     *  Not in the official docs; behavior taken from the osu-web source (needs the public scope).
     */
    suspend fun getRoomLeaderboard(roomId: Int, limit: Int? = null, page: Int? = null): RoomLeaderboard

    /**
     *  Get Daily Challenge
     *
     *  Returns the current daily challenge, or the one of a given day, or null if there is none.
     *
     *  @param date (Optional) A UTC date like 2026-12-01. The current challenge if omitted. Only about the last 500 days can be found.
     *  @param withLeaderboard (Optional) Also load the challenge's leaderboard.
     *  @param leaderboardLimit (Optional) Number of leaderboard rows (1 to 50).
     *
     *  Built on GET rooms with category=daily_challenge. Between two challenges (a few minutes after midnight UTC) the latest one is returned, already ended.
     */
    suspend fun getDailyChallenge(date: String? = null, withLeaderboard: Boolean = false, leaderboardLimit: Int? = null): DailyChallenge?

    /**
     *  Get Daily Challenges
     *
     *  Returns the most recent daily challenges, newest first.
     *
     *  @param limit (Optional) Number of challenges (1 to 500).
     *
     *  Built on GET rooms with category=daily_challenge.
     */
    suspend fun getDailyChallenges(limit: Int = 30): List<DailyChallenge>

    /**
     *  Get User Medals
     *
     *  Returns the medals a user has earned, newest first, matched against a medal list you provide.
     *
     *  @param user Id or @-prefixed username of the user.
     *  @param catalog The list of all medals. osu! has no endpoint for it; see MedalCatalog.fromJson.
     *  @param mode (Optional) osu mode will be used if not specified.
     *
     *  Built on Get User (the earned medals come with the user). Medals missing from the catalog are skipped; use MedalCatalog.unknownFor to detect an outdated list.
     */
    suspend fun getUserMedals(user: String, catalog: MedalCatalog, mode: Ruleset = Ruleset.OSU): List<UserMedal>
}
