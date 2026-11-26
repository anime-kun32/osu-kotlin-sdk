# Comments

Read comments on osu! content.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getComments`](#get-comments) | Returns a list of comments and their replies up to 2 levels deep. |
| [`getComment`](#get-comment) | Gets a comment and its replies up to 2 levels deep. |

---

## Get Comments

```kotlin
suspend fun getComments(after: Int? = null, commentableType: String? = null, commentableId: Int? = null, cursor: String? = null, parentId: Int? = null, sort: CommentSort? = CommentSort.NEW): CommentBundle
```

Returns a list of comments and their replies up to 2 levels deep.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-comments](https://osu.ppy.sh/docs/index.html#get-comments)

| Attribute       | Description                                                                                                |
|-----------------|------------------------------------------------------------------------------------------------------------|
| after           | (Optional) Return comments after the specified comment id.                                                  |
| commentableType | (Optional) The type of resource to get comments for.                                                        |
| commentableId   | (Optional) The id of the resource to get comments for.                                                      |
| cursor          | (Optional) Pagination option. See CommentSort for detail.                                                   |
| parentId        | (Optional) Limit to comments which are reply to the specified id. Specify 0 to get top level comments.      |
| sort            | (Optional) Sort option as defined in CommentSort. Defaults to NEW for guests and user-specified default when authenticated. |

## Get Comment

```kotlin
suspend fun getComment(commentId: Int): CommentBundle
```

Gets a comment and its replies up to 2 levels deep.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-comment](https://osu.ppy.sh/docs/index.html#get-comment)

| Attribute | Description                |
|-----------|----------------------------|
| commentId | The comment ID.            |
