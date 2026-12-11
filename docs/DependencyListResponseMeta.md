

# DependencyListResponseMeta


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**currentPage** | **Integer** |  |  |
|**lastPage** | **Integer** |  |  |
|**perPage** | **Integer** |  |  |
|**total** | **Integer** |  |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) | The platform read; null when the project&#39;s list doesn&#39;t differ by platform. |  |
|**source** | **Integer** | The ModDex ID of the listing whose list was read. |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| CURSEFORGE | &quot;curseforge&quot; |
| MODRINTH | &quot;modrinth&quot; |



