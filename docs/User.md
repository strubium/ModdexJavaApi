

# User


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** | Stable; usernames can change. |  |
|**name** | **String** | Display name. Plain text. |  |
|**username** | **String** |  |  |
|**avatarUrl** | **URI** |  |  |
|**profileUrl** | **URI** |  |  |
|**roles** | [**List&lt;RolesEnum&gt;**](#List&lt;RolesEnum&gt;) | The staff badge the profile shows, if any. |  |
|**reputation** | [**UserReputation**](UserReputation.md) |  |  |
|**bio** | **String** | Plain text; may hold line breaks. |  |
|**socialLinks** | [**List&lt;UserSocialLinksInner&gt;**](UserSocialLinksInner.md) | In the order the profile shows them. |  |
|**counts** | [**UserCounts**](UserCounts.md) |  |  |



## Enum: List&lt;RolesEnum&gt;

| Name | Value |
|---- | -----|
| ADMIN | &quot;admin&quot; |
| MODERATOR | &quot;moderator&quot; |
| TAG_CURATOR | &quot;tag_curator&quot; |



