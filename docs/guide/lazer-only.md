# Not included (lazer-only)

osu! has some API routes that only the **osu!lazer client** is allowed to use. osu-web marks them with a `lazer` badge and says they are "not currently available for use with Authorization Code or Client Credentials grants". Those are the only two kinds of token a third-party app can get, so every call to them would be rejected.

This SDK leaves them out on purpose.

## How to tell

In osu-web, a route is usable by normal OAuth tokens only if its controller declares a scope (`public`, `identify`, `chat.read`, ...). A route with no scope needs a lazer-client token. The only exceptions are plain GET reads of changelog, comments, news, wiki and seasonal backgrounds, which need no token at all.

I checked every method in this SDK against that rule in the osu-web source (November 2026), and each one is allowed for normal tokens.

## Routes that are lazer-only

| Area | Routes |
|---|---|
| Score pins | pin, unpin and reorder pinned scores |
| Comments (writing) | post, edit and delete comments, vote on comments (reading comments is fine) |
| Notifications | list notifications, mark as read |
| Friends (changing) | add or remove a friend (listing friends with `friends.read` is fine) |
| Multiplayer | create or delete rooms, join or leave, submit scores, get a single playlist score, get a user's high score (listing rooms, room details and playlist scores is fine) |
| Reports | report content |
| Beatmap tags | add or remove tags |

!!! note
    Pinning scores was briefly part of an earlier draft of this update and was removed once it turned out to be lazer-only.

osu! can open routes up over time. If one of these gets a normal scope in osu-web, it can be added here.
