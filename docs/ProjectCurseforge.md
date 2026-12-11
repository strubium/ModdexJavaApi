

# ProjectCurseforge

Null when the project isn't on CurseForge.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** |  |  |
|**slug** | **String** | Null when the listing URL has no slug. |  |
|**url** | **URI** | Null while the listing is delisted. |  |
|**downloadsCount** | **Integer** |  |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**updatedAt** | **OffsetDateTime** |  |  |
|**delistedAt** | **OffsetDateTime** | When CurseForge stopped listing it. |  |
|**screenshots** | [**List&lt;Screenshot&gt;**](Screenshot.md) |  |  |
|**descriptionHtml** | **String** | With &#x60;include&#x3D;description&#x60;. Sanitized HTML. |  [optional] |



