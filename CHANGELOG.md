# Changelog

## 1.2.0-beta

Synced with osu-web API docs (changes between 2025-09-18 and 2026-11-26).

### Breaking
- `Mod.settings` is now a `JsonObject?` (was a fixed `Settings` class that dropped unknown settings). Typed shortcuts remain on `Mod` (`speedChange`, `adjustPitch`, `restart`, `accuracyJudgeMode`, `circleSize`, `approachRate`, `drainRate`, `overallDifficulty`); use `mod.setting("key")` for others.
- `Score.classicTotalScore` is now `Long` (classic scores can exceed `Int`).
- `Score.match` is now `JsonElement?` (was `String?`, but the API returns an object).
- `UserStatistics.hitAccuracy` is now `Float?` (deprecated upstream; use `accuracy`).
- `profileHue` moved from `User` to `UserCompact` (source-compatible for property access).

### Added
- Endpoints: `lookupBeatmap`, `getTeam`, `pinScore`, `unpinScore`, `reorderPinnedScore`, `chatKeepalive`, `getChatUpdates`, `markChannelAsRead` (async and sync).
- Models: `Season`, `SeasonDivision`, `SeasonStats`, `Team`, `TeamExtended`, `TeamStatistics`, `UserSilence`; responses `ChatKeepaliveResponse`, `ChatUpdatesResponse`.
- `Score`: `maximumStatistics`, `totalScoreWithoutMods`.
- `BeatmapDifficultyAttributes`: flashlight/reading difficulty, top-weighted slider factors, `readingDifficultNoteCount`, `nestedScorePerObject`, `legacyScoreBaseMultiplier`, `maximumLegacyComboScore`, taiko `rhythmDifficultyFactor` and `consistencyFactor`.
- `UserCompact`: `country`, `team`, `currentSeasonStats`, `page`, `pendingBeatmapsetCount`, `rankedBeatmapsetCount`, `previousUsernames`, `rankHistory`, `replaysWatchedCounts`, `supportLevel`, `userAchievements`; `Kudosu.rank`.
- `UserStatistics`: `accuracy`, `rankChangeSince30Days`.
- `ChatChannel`: `activeUserCount`, `currentUserAttributes`, `lastMessageId`, `lastReadId`, `users`.
- `ForumTopic.views`, `NewsPost.contentMarkdown`, `CommentableMeta.locked`.
- Scopes: `FORUM_WRITE_MANAGE`, `GROUP_PERMISSIONS`, `MULTIPLAYER_WRITE_MANAGE`.

### Fixed
- Build no longer throws an NPE when `SECRET_KEY_FILE` is unset.
- Client-credentials token requests forward the requested scopes when `Scopes.DELEGATE` is requested (previously always `public`).

### Notes
- osu-web removed `current_user_attributes` from BeatmapsetDiscussion (2026-10-13); the SDK never modeled it, so nothing changes.
- Not yet covered: notifications, comment write endpoints, forum pin/lock, multiplayer score lookups, chat create-channel.
