

# ReviewAuthor


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** | Null for a deleted account. |  |
|**name** | **String** | \&quot;Deleted User\&quot; for a deleted account. |  |
|**username** | **String** |  |  |
|**avatarUrl** | **URI** |  |  |
|**profileUrl** | **URI** |  |  |
|**roles** | [**List&lt;RolesEnum&gt;**](#List&lt;RolesEnum&gt;) | The staff badge the profile shows, if any. |  |
|**reputation** | [**ReviewAuthorReputation**](ReviewAuthorReputation.md) |  |  |



## Enum: List&lt;RolesEnum&gt;

| Name | Value |
|---- | -----|
| ADMIN | &quot;admin&quot; |
| MODERATOR | &quot;moderator&quot; |
| TAG_CURATOR | &quot;tag_curator&quot; |



