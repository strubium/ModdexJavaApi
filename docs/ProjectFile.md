

# ProjectFile


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** | ModDex file ID. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**curseforgeFileId** | **String** | CurseForge rows only. |  |
|**modrinthVersionId** | **String** | Modrinth rows only. |  |
|**sha1** | **String** | Modrinth rows only: the primary file&#39;s SHA1. |  |
|**displayName** | **String** |  |  |
|**versionNumber** | **String** |  |  |
|**releaseType** | [**ReleaseTypeEnum**](#ReleaseTypeEnum) |  |  |
|**minecraftVersions** | **List&lt;String&gt;** | As the platform lists them. |  |
|**loaders** | **List&lt;String&gt;** | As the platform lists them. |  |
|**fileName** | **String** |  |  |
|**fileSize** | **Integer** | Bytes. |  |
|**downloadsCount** | **Integer** | The file&#39;s downloads (the version&#39;s, for Modrinth rows). |  |
|**releasedAt** | **OffsetDateTime** |  |  |
|**isFeatured** | **Boolean** | Modrinth&#39;s featured flag. |  |
|**downloadUrl** | **URI** | The platform&#39;s download page. Null while the publishing listing is delisted. |  |
|**platformUrl** | **URI** | The release&#39;s page on its platform. Null while the listing is delisted. |  |
|**serverPack** | [**ProjectFileServerPack**](ProjectFileServerPack.md) |  |  |
|**secondaryFiles** | [**List&lt;ProjectFileSecondaryFilesInner&gt;**](ProjectFileSecondaryFilesInner.md) | Modrinth: the version&#39;s other files. |  |
|**changelogHtml** | **String** | With &#x60;include&#x3D;changelog&#x60;. Sanitized HTML. |  [optional] |
|**changelogTruncated** | **Boolean** | With &#x60;include&#x3D;changelog&#x60;. True when the changelog was cut at 100 KB. |  [optional] |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| CURSEFORGE | &quot;curseforge&quot; |
| MODRINTH | &quot;modrinth&quot; |



## Enum: ReleaseTypeEnum

| Name | Value |
|---- | -----|
| RELEASE | &quot;release&quot; |
| BETA | &quot;beta&quot; |
| ALPHA | &quot;alpha&quot; |



