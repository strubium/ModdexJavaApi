

# ProjectModrinth

Null when the project isn't on Modrinth.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Modrinth project ID (8 characters, case-sensitive). |  |
|**slug** | **String** |  |  |
|**url** | **URI** | Null while the listing is delisted. |  |
|**downloadsCount** | **Integer** |  |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**updatedAt** | **OffsetDateTime** |  |  |
|**delistedAt** | **OffsetDateTime** | When Modrinth stopped listing it. |  |
|**screenshots** | [**List&lt;Screenshot&gt;**](Screenshot.md) |  |  |
|**organization** | [**ProjectModrinthOrganization**](ProjectModrinthOrganization.md) |  |  |
|**description** | **String** | With &#x60;include&#x3D;description&#x60;. Markdown source that allows inline HTML: never render it with a permissive renderer; use &#x60;description_html&#x60;. |  [optional] |
|**descriptionHtml** | **String** | With &#x60;include&#x3D;description&#x60;. Sanitized HTML. |  [optional] |



