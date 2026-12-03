# Changelog

## 1.2.0-beta

Synced with osu-web API docs (changes between 2025-09-18 and 2026-11-26). Only routes that work with normal OAuth tokens are included; osu!lazer-only routes are left out (see [Not included](https://github.com/anime-kun32/osu-kotlin-sdk/blob/master/docs/guide/lazer-only.md)).

### Breaking
- `Room`: `participantsCount` is now `participantCount`. The old name never matched the API field `participant_count`, so it was always `null`. `startsAt`, `endsAt`, `channelId`, `currentPlaylistItem`, `difficultyRange`, `host`, `playlistItemStats` and `recentParticipants` are now nullable, because osu! leaves some of them out on some endpoints. `Room.CurrentPlaylistItem` is replaced by `PlaylistItem` (and `playlistOrder` is an `Int?`).
- **All packages moved under `com.animekun32`**: `models.users.User` is now `com.animekun32.models.users.User`, `enums.Ruleset` is `com.animekun32.enums.Ruleset`, `credentials.Auth` is `com.animekun32.credentials.Auth`, and `OsuKDK` is `com.animekun32.OsuKDK`. Add the prefix to your imports.
- `Mod.settings` is now a `JsonObject?` (was a fixed `Settings` class that dropped unknown settings). Typed shortcuts remain on `Mod` (`speedChange`, `adjustPitch`, `restart`, `accuracyJudgeMode`, `circleSize`, `approachRate`, `drainRate`, `overallDifficulty`); use `mod.setting("key")` for others.
- `Score.classicTotalScore` is now `Long` (classic scores can exceed `Int`).
- `Score.match` is now `JsonElement?` (was `String?`, but the API returns an object).
- `UserStatistics.hitAccuracy` is now `Float?` (deprecated upstream; use `accuracy`).
- `ChatChannel.messageLengthLimit` and `ChatChannel.moderated` are now nullable (not every response includes them).
- `profileHue` moved from `User` to `UserCompact` (source-compatible for property access).
- `searchBeatmapset` gained filter parameters after `cursorString`. Calls using only `cursorString` still work.

### Added
- **Medals**: `MedalCatalog` (load the list of all medals from a one-time JSON export, then look them up, group them, and see what a user earned, is missing, or how far along they are), the `Medal`, `UserMedal` and `MedalProgress` models, and `getUserMedals(user, catalog)`. The osu! API only returns a user's earned medals, not the medal list, so the list is provided by you (see the Medals guide).
- **Daily Challenge**: `getDailyChallenge(date, withLeaderboard, leaderboardLimit)` and `getDailyChallenges(limit)` return a `DailyChallenge` with its date, `startsAt`/`endsAt`, `timeRemaining()`, `isActive()`, beatmap info and optional leaderboard. They download only the daily challenge room (`category=daily_challenge`).
- `getRoom(roomId)` and `getRoomLeaderboard(roomId, limit, page)`; `getMultiplayerRooms` has a `category` filter. New models `PlaylistItem`, `UserScoreAggregate`, `RoomLeaderboard`. These endpoints are not in the official docs; they come from the osu-web source.
- Endpoints: `lookupBeatmap`, `getTeam`, `lockTopic`, `pinTopic`, `chatKeepalive`, `getChatUpdates`, `markChannelAsRead` (async and sync).
- `searchBeatmapset` filters: `query`, `mode`, `status`, `genre`, `language`, `extra`, `general`, `nsfw`, `played`, `ranks`, `sort`. These are not in the official docs; they come from the osu-web source.
- `Auth`: `authorizationUrl()`, `authorizationCode` and `onTokens`, so login works where the built-in desktop browser flow can't run (Android). Refreshing now uses the refresh token instead of repeating the browser login.
- Models: `Season`, `SeasonDivision`, `SeasonStats`, `Team`, `TeamExtended`, `TeamStatistics`, `UserSilence`; responses `ChatKeepaliveResponse`, `ChatUpdatesResponse`; enum `TopicPinType`.
- `Score`: `maximumStatistics`, `totalScoreWithoutMods`.
- `BeatmapDifficultyAttributes`: flashlight/reading difficulty, top-weighted slider factors, `readingDifficultNoteCount`, `nestedScorePerObject`, `legacyScoreBaseMultiplier`, `maximumLegacyComboScore`, taiko `rhythmDifficultyFactor` and `consistencyFactor`.
- `UserCompact`: `country`, `team`, `currentSeasonStats`, `page`, `pendingBeatmapsetCount`, `rankedBeatmapsetCount`, `previousUsernames`, `rankHistory`, `replaysWatchedCounts`, `supportLevel`, `userAchievements`; `Kudosu.rank`.
- `UserStatistics`: `accuracy`, `rankChangeSince30Days`.
- `ChatChannel`: `activeUserCount`, `currentUserAttributes`, `lastMessageId`, `lastReadId`, `users`.
- `ForumTopic.views`, `NewsPost.contentMarkdown`, `CommentableMeta.locked`.
- Scopes: `FORUM_WRITE_MANAGE`, `GROUP_PERMISSIONS`, `MULTIPLAYER_WRITE_MANAGE`.
- Offline unit tests (`ModelFixturesTest`) that decode fixtures shaped like the API docs.

### Build
- Publishes through `maven-publish` for JitPack (`jitpack.yml` builds on JDK 11 without running tests); `kotlinx-serialization-json` is now an `api` dependency.
- `logback-classic` is test-only. It used to be a runtime dependency, which ended up inside every app using the SDK. Add your own SLF4J binding if you want logs.
- Tests that call the real osu! API are skipped unless you run `./gradlew test -PliveTests`.

### Fixed
- Build no longer throws an NPE when `SECRET_KEY_FILE` is unset.
- Client-credentials token requests forward the requested scopes when `Scopes.DELEGATE` is requested (previously always `public`).

### Docs
- Restructured the docs site: guide pages (installation, authentication and scopes, async vs sync, Android, chat, pagination, models, errors, lazer-only routes) and one endpoint page per API area, each with a summary table. `endpoints/` is now an overview with a "find a method by task" table.
- Documented all new endpoints and filled in the previously empty `Search Beatmapset`, `Get Beatmapset` and `Get Beatmapset Events` sections.

### Notes
- osu-web removed `current_user_attributes` from BeatmapsetDiscussion (2026-10-13); the SDK never modeled it, so nothing changes.
- Not covered yet (available to normal tokens): chat create-channel.
- Dependency versions (Kotlin, Ktor) were not bumped.
