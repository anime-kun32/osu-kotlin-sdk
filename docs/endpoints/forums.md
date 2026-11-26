# Forums

Forum listings, topics and posts. Writing needs `forum.write`; locking and pinning topics needs `forum.write_manage`.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`replyTopic`](#reply-topic) | Create a post replying to the specified topic. |
| [`getTopicListing`](#get-topic-listing) | Get a sorted list of topics, optionally from a specific forum |
| [`createTopic`](#create-topic) | Create a new topic. |
| [`getTopicAndPosts`](#get-topic-and-posts) | Get topic and its posts. |
| [`getForumListing`](#get-forum-listing) | Get top-level forums and their subforums (max 2 deep). |
| [`getForumAndTopics`](#get-forum-and-topics) | Get a forum by id, its pinned topics, recent topics, and its subforums. |
| [`editTopic`](#edit-topic) | Edit topic. |
| [`editPost`](#edit-post) | Edit specified forum post. |
| [`lockTopic`](#lock-topic) | Locks or unlocks a forum topic. *(new in 1.2.0)* |
| [`pinTopic`](#pin-topic) | Pins or unpins a forum topic. *(new in 1.2.0)* |

---

## Reply Topic

```kotlin
suspend fun replyTopic(topicId: Int, body: String): ForumPost
```

Create a post replying to the specified topic.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#reply-topic](https://osu.ppy.sh/docs/index.html#reply-topic)

| Attribute | Description                       |
|-----------|-----------------------------------|
| topicId   | Id of the topic to be replied to. |
| body      | Content of the reply post.        |

## Get Topic Listing

```kotlin
suspend fun getTopicListing(forumId: String? = null, sort: String? = "new", limit: Int? = 50, cursorString: String? = null): ForumTopicResponse
```

Get a sorted list of topics, optionally from a specific forum

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-topic-listing](https://osu.ppy.sh/docs/index.html#get-topic-listing)

| Attribute    | Description                                                                                            |
|--------------|--------------------------------------------------------------------------------------------------------|
| forumId      | Id of a specific forum to get topics from.                                                             |
| sort         | Topic sorting option. Valid values are new (default) and old. Both sort by the topic's last post time. |
| limit        | Maximum number of topics to be returned (50 at most and by default).                                   |
| cursorString | for pagination.                                                                                        |

## Create Topic

```kotlin
suspend fun createTopic(body: String, forumId: Int, title: String, withPoll: Boolean? = false, pollHideResults: Boolean? = false, pollLengthDays: Int? = 0, pollMaxOptions: Int? = 1, pollOptions: String? = null, pollTitle: String? = null, pollVoteChange: Boolean? = false): CreateTopicResponse
```

Create a new topic.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#create-topic](https://osu.ppy.sh/docs/index.html#create-topic)

| Attribute        | Description                                                                                                |
|------------------|------------------------------------------------------------------------------------------------------------|
| body             | Content of the topic.                                                                                      |
| forumId          | Forum to create the topic in.                                                                              |
| title            | Title of the topic.                                                                                        |
| withPoll         | Enable this to also create poll in the topic (default: false).                                             |
| pollHideResults  | Enable this to hide result until voting period ends (default: false).                                     |
| pollLengthDays   | Number of days for voting period. 0 means the voting will never ends (default: 0). This parameter is required if hide_results option is enabled. |
| pollMaxOptions   | Maximum number of votes each user can cast (default: 1).                                                   |
| pollOptions      | Newline-separated list of voting options. BBCode is supported.                                             |
| pollTitle        | Title of the poll.                                                                                         |
| pollVoteChange   | Enable this to allow user to change their votes (default: false).                                         |

## Get Topic and Posts

```kotlin
suspend fun getTopicAndPosts(topicId: Int, sort: String? = "id_asc", limit: Int? = 20, start: String? = null, end: String? = null, cursorString: String? = null): ForumTopicAndPostsResponse
```

Get topic and its posts.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-topic-and-posts](https://osu.ppy.sh/docs/index.html#get-topic-and-posts)

| Attribute    | Description                                                                                                                              |
|--------------|------------------------------------------------------------------------------------------------------------------------------------------|
| topicId      | Id of the topic.                                                                                                                         |
| sort         | (Optional) Post sorting option. Valid values are id_asc (default) and id_desc.                                                           |
| limit        | (Optional) Maximum number of posts to be returned (20 default, 50 at most).                                                              |
| start        | (Optional) First post id to be returned with sort set to id_asc. Ignored if `cursorString` is specified.                                 |
| end          | (Optional) First post id to be returned with sort set to id_desc. Ignored if `cursorString` is specified.                                |
| cursorString | (Optional) for pagination.                                                                                                               |

## Get Forum Listing

```kotlin
suspend fun getForumListing(): List<Forum>
```

Get top-level forums and their subforums (max 2 deep).

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-forum-listing](https://osu.ppy.sh/docs/index.html#get-forum-listing)

No parameters.

## Get Forum and Topics

```kotlin
suspend fun getForumAndTopics(forumId: Int): ForumAndTopicsResponse
```

Get a forum by id, its pinned topics, recent topics, and its subforums.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-forum-and-topics](https://osu.ppy.sh/docs/index.html#get-forum-and-topics)

| Attribute | Description                |
|-----------|----------------------------|
| forumId   | Id of the forum.           |

## Edit Topic

```kotlin
suspend fun editTopic(topicId: Int, title: String): ForumTopic
```

Edit topic. Only title can be edited through this endpoint.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#edit-topic](https://osu.ppy.sh/docs/index.html#edit-topic)

| Attribute | Description                |
|-----------|----------------------------|
| topicId   | Id of the topic.           |
| title     | New topic title.           |

## Edit Post

```kotlin
suspend fun editPost(postId: Int, body: String): ForumPost
```

Edit specified forum post.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#edit-post](https://osu.ppy.sh/docs/index.html#edit-post)

| Attribute | Description                         |
|-----------|-------------------------------------|
| postId    | Id of the post.                     |
| body      | New post content in BBCode format.  |

## Lock Topic

```kotlin
suspend fun lockTopic(topicId: Int, lock: Boolean)
```

Locks or unlocks a forum topic.

Requires the `forum.write_manage` scope. *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#lock-topic](https://osu.ppy.sh/docs/index.html#lock-topic)

| Attribute | Description |
|---|---|
| topicId | The id of the topic. |
| lock | `true` to lock the topic, `false` to unlock it. |

## Pin Topic

```kotlin
suspend fun pinTopic(topicId: Int, pin: TopicPinType)
```

Pins or unpins a forum topic.

Requires the `forum.write_manage` scope. *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#pin-topic](https://osu.ppy.sh/docs/index.html#pin-topic)

| Attribute | Description |
|---|---|
| topicId | The id of the topic. |
| pin | `TopicPinType.UNPIN` to unpin, `STICKY` for a sticky topic, `ANNOUNCEMENT` for an announcement. |
