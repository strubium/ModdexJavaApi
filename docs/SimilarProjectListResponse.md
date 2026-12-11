

# SimilarProjectListResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**data** | [**List&lt;ProjectIndex&gt;**](ProjectIndex.md) | Similar projects, most similar first. |  |
|**links** | [**PageLinks**](PageLinks.md) |  |  |
|**meta** | [**PageMeta**](PageMeta.md) |  |  |
|**computed** | **Boolean** | False while a new project waits for its first computation; retry after &#x60;Retry-After&#x60; seconds. |  |
|**computedAt** | **OffsetDateTime** | When the list was computed. |  |



