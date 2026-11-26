# Beatmapset Discussions

Read discussion posts, votes and threads on beatmapsets.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getBeatmapsetDiscussionPosts`](#get-beatmapset-discussion-posts) | Returns the posts of beatmapset discussions. |
| [`getBeatmapsetDiscussionVotes`](#get-beatmapset-discussion-votes) | Returns the votes given to beatmapset discussions. |
| [`getBeatmapsetDiscussion`](#get-beatmapset-discussions) | Returns a list of beatmapset discussions. |

---

## Get Beatmapset Discussion Posts

```kotlin
suspend fun getBeatmapsetDiscussionPosts(beatmapsetDiscussionId: String? = null, limit: Int? = 100, page: Int? = null, sort: Sort? = Sort.NEWEST, types: List<BeatmapsetDiscussionPostTypes>? = listOf(BeatmapsetDiscussionPostTypes.REPLY), userId: String? = null, withDeleted: String? = null): BeatmapsetDiscussionPostsResponse
```

Returns the posts of beatmapset discussions.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmapset-discussion-posts](https://osu.ppy.sh/docs/index.html#get-beatmapset-discussion-posts)

| Attribute              | Description                                                                                                |
|------------------------|------------------------------------------------------------------------------------------------------------|  
| beatmapsetDiscussionId | id of the BeatmapsetDiscussion.                                                                            |
| limit                  | Maximum number of results.                                                                                  |
| page                   | Search result page.                                                                                         |
| sort                   | for NEWEST first; id_asc for OLDEST first. Defaults to NEWEST.                                              |
| types                  | first, reply, system are the valid values. Defaults to reply                                                |
| userId                 | The id of the User.                                                                                         |
| withDeleted            | This param has no effect as api calls do not currently receive group permissions.                           |

## Get Beatmapset Discussion Votes

```kotlin
suspend fun getBeatmapsetDiscussionVotes(beatmapsetDiscussionId: String? = null, limit: Int? = 100, page: Int? = null, receiver: String? = null, score: String? = null, sort: Sort? = Sort.NEWEST, userId: String? = null, withDeleted: String? = null): BeatmapsetDiscussionVotesResponse
```

Returns the votes given to beatmapset discussions.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmapset-discussion-votes](https://osu.ppy.sh/docs/index.html#get-beatmapset-discussion-votes)

| Attribute              | Description                                                                                                |
|------------------------|------------------------------------------------------------------------------------------------------------|  
| beatmapsetDiscussionId | id of the BeatmapsetDiscussion.                                                                            |
| limit                  | Maximum number of results.                                                                                  |
| page                   | Search result page.                                                                                         |
| receiver               | The id of the User receiving the votes.                                                                     |
| score                  | 1 for up vote, -1 for down vote.                                                                            |
| sort                   | for NEWEST first; id_asc for OLDEST first. Defaults to NEWEST.                                              |
| userId                 | The id of the User.                                                                                         |
| withDeleted            | This param has no effect as api calls do not currently receive group permissions.                           |

## Get Beatmapset Discussions

```kotlin
suspend fun getBeatmapsetDiscussion(beatmapId: String? = null, beatmapsetId: String? = null, beatmapsetStatus: String? = null, limit: Int? = 100, messageTypes: List<String>? = null, onlyUnresolved: Boolean? = false, page: Int? = null, sort: Sort? = Sort.NEWEST, userId: String? = null, withDeleted: String? = null, cursorString: String? = null): BeatmapsetDiscussionResponse
```

Returns a list of beatmapset discussions.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmapset-discussions](https://osu.ppy.sh/docs/index.html#get-beatmapset-discussions)

| Attribute        | Description                                                                                                |
|-----------------|------------------------------------------------------------------------------------------------------------|  
| beatmapId        | id of the Beatmap.                                                                                         |
| beatmapsetId     | id of the Beatmapset.                                                                                      |
| beatmapsetStatus | One of all, ranked, qualified, disqualified, never_qualified. Defaults to all.                            |
| limit            | Maximum number of results.                                                                                 |
| messageTypes     | suggestion, problem, mapper_note, praise, hype, review. Blank defaults to all types.                       |
| onlyUnresolved   | true to show only unresolved issues; false, otherwise. Defaults to false.                                  |
| page             | Search result page.                                                                                         |
| sort             | for NEWEST first; id_asc for OLDEST first. Defaults to NEWEST.                                             |
| userId           | The id of the User.                                                                                        |
| withDeleted      | This param has no effect as api calls do not currently receive group permissions.                          |
| cursorString     | CursorString for pagination.                                                                               |
