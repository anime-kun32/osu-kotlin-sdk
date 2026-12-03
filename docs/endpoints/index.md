# Endpoints

Every method of the SDK, grouped the way the [official osu! API docs](https://osu.ppy.sh/docs/index.html) group them.

!!! info "Only routes that work with normal OAuth tokens"
    osu! has some routes that only the osu!lazer client can use. They are not in this SDK; see [Not included (lazer-only)](../guide/lazer-only.md).

!!! tip "Imports"
    Types such as `Ruleset` and `User` live under `com.animekun32.*`. See [Installation](../guide/installation.md#imports) for the package list.

## Find a method by task

| I want to... | Method |
|---|---|
| Get a user's profile | [`getUser`](users.md#get-user) |
| Get a user's scores | [`getUserScore`](users.md#get-user-scores) |
| Get your own profile | [`getOwnData`](users.md#get-own-data) |
| Find a beatmap by file hash | [`lookupBeatmap`](beatmaps.md#lookup-beatmap) |
| Get a beatmap's star rating and attributes | [`getBeatmapAttributes`](beatmaps.md#get-beatmap-attributes) |
| Get a user's score on a beatmap | [`getUserBeatmapScore`](beatmaps.md#get-a-user-beatmap-score) |
| Search beatmapsets (with filters) | [`searchBeatmapset`](beatmapsets.md#search-beatmapset) |
| Send a private message | [`sendPM`](chat.md#create-new-pm) |
| Read a channel's messages | [`getChannelMessages`](chat.md#get-channel-messages) |
| Get the leaderboards | [`getRanking`](ranking.md#get-ranking) |
| Look up a team | [`getTeam`](teams.md#get-team) |
| Get a user's earned medals | [`getUserMedals`](users.md#get-user-medals) |
| Get today's daily challenge and when it ends | [`getDailyChallenge`](multiplayer.md#get-daily-challenge) |
| Lock a forum topic | [`lockTopic`](forums.md#lock-topic) |

## All areas

| Area | What's in it | Methods |
|---|---|---|
| [Beatmap Packs](beatmap-packs.md) | Browse beatmap packs and the beatmaps inside them. | 2 |
| [Beatmaps](beatmaps.md) | Look up beatmaps, their difficulty attributes and their scores. | 7 |
| [Beatmapset Discussions](beatmapset-discussions.md) | Read discussion posts, votes and threads on beatmapsets. | 3 |
| [Beatmapsets](beatmapsets.md) | Search for and fetch beatmapsets and their events. | 3 |
| [Changelog](changelog.md) | osu! release builds and the changelog listing. | 3 |
| [Scores](scores.md) | Download scores and list recent scores. | 2 |
| [Users](users.md) | Profiles, user scores, beatmaps, kudosu, activity and medals, plus your own data and friends. | 10 |
| [Comments](comments.md) | Read comments on osu! content. | 2 |
| [Chat](chat.md) | Send and receive messages and manage channels. Needs chat scopes; see [Using chat](../guide/chat.md). | 10 |
| [Events](events.md) | The site-wide events feed. | 1 |
| [Forums](forums.md) | Forum listings, topics and posts. Writing needs `forum.write`; locking and pinning topics needs `forum.write_manage`. | 10 |
| [Search](search.md) | Site-wide search for users and wiki pages. | 1 |
| [Matches](matches.md) | Legacy multiplayer match history. | 2 |
| [Multiplayer](multiplayer.md) | Playlist (multiplayer) rooms, their leaderboards and scores, and the daily challenge. | 6 |
| [News](news.md) | The news listing and individual news posts. | 2 |
| [OAuth Tokens](oauth-tokens.md) | Manage the token the client is currently using. | 1 |
| [Ranking](ranking.md) | Performance, score and kudosu rankings, and spotlights. | 3 |
| [Teams](teams.md) | Team profiles, members and statistics. | 1 |
| [Wiki](wiki.md) | Wiki pages. | 1 |

!!! tip "How to read these pages"
    Each page starts with a table of its methods, then one section per method with its signature, a description, a link to the matching official endpoint, and a table of parameters. Signatures are shown in their async (`suspend`) form; see [Async & sync](../guide/async-and-sync.md) for the sync client.
