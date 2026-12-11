

# Review


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** |  |  |
|**isQuickRating** | **Boolean** | Stars only: no title or text. |  |
|**title** | **String** | Plain text. |  |
|**content** | **String** | The Markdown the author wrote. Plain text: escape it. |  |
|**contentHtml** | **String** | Sanitized HTML. Spoilers are wrapped in &#x60;&lt;span data-spoiler&gt;&#x60;. |  |
|**rating** | **BigDecimal** | 0.5 to 5 in steps of 0.5. |  |
|**categories** | [**ReviewCategories**](ReviewCategories.md) |  |  |
|**minecraftVersion** | **String** | As the reviewer entered it; may list several, comma-separated. |  |
|**playtimeHours** | **Integer** |  |  |
|**completionHours** | **Integer** |  |  |
|**playStatus** | [**PlayStatusEnum**](#PlayStatusEnum) |  |  |
|**packVersion** | **String** | The modpack version reviewed. |  |
|**helpfulVotes** | **Integer** |  |  |
|**unhelpfulVotes** | **Integer** |  |  |
|**isVerifiedDeveloper** | **Boolean** | Written by one of the project&#39;s verified developers. |  |
|**publicModeratorNote** | **String** | Plain text. The latest note a moderator added under the review. |  |
|**communityNote** | **String** | Plain text. A correction moderators added after readers flagged something in the review as factually wrong. |  |
|**images** | [**List&lt;ReviewImagesInner&gt;**](ReviewImagesInner.md) |  |  |
|**developerResponse** | [**ReviewDeveloperResponse**](ReviewDeveloperResponse.md) |  |  |
|**author** | [**ReviewAuthor**](ReviewAuthor.md) |  |  |
|**project** | [**ProjectSummary**](ProjectSummary.md) |  |  |
|**url** | **URI** | The review&#39;s page on ModDex. |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**editedAt** | **OffsetDateTime** |  |  |
|**updatedAt** | **OffsetDateTime** |  |  |



## Enum: PlayStatusEnum

| Name | Value |
|---- | -----|
| PLAYING | &quot;playing&quot; |
| PLAYED | &quot;played&quot; |
| COMPLETED | &quot;completed&quot; |
| PLAN_TO_PLAY | &quot;plan_to_play&quot; |
| ON_HOLD | &quot;on_hold&quot; |
| DROPPED | &quot;dropped&quot; |



