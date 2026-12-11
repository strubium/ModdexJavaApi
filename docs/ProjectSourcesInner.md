

# ProjectSourcesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**projectId** | **Integer** | The listing&#39;s ModDex ID: what &#x60;/dependencies?source&#x3D;&#x60; takes. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**platformId** | **String** |  |  |
|**label** | **String** |  |  |
|**loaders** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) |  |  |
|**url** | **URI** | Null while the listing is delisted. |  |
|**latestFileUrl** | **URI** |  |  |
|**downloadsCount** | **Integer** |  |  |
|**available** | **Boolean** |  |  |
|**isCanonical** | **Boolean** | This is the project&#39;s own row, not a merged loader-specific listing. |  |
|**lastUpdatedAt** | **OffsetDateTime** |  |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| CURSEFORGE | &quot;curseforge&quot; |
| MODRINTH | &quot;modrinth&quot; |



