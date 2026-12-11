

# Project


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** | ModDex project ID. |  |
|**name** | **String** | Plain text; escape it. |  |
|**slug** | **String** | ModDex slug. |  |
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**logoUrl** | **URI** | Absolute &#x60;https&#x60; URL; a ModDex placeholder when the project has no logo. |  |
|**available** | **Boolean** | False when the project is delisted on every platform it was on. Its ModDex page still exists. |  |
|**rating** | [**Rating**](Rating.md) |  |  |
|**links** | [**ProjectLinks**](ProjectLinks.md) |  |  |
|**summary** | **String** | Plain text. |  |
|**downloadsCount** | **Integer** | Downloads across both platforms. |  |
|**lastUpdatedAt** | **OffsetDateTime** | Newest platform update. |  |
|**publishedAt** | **OffsetDateTime** | Earliest platform creation date. |  |
|**curseforge** | [**ProjectCurseforge**](ProjectCurseforge.md) |  |  |
|**modrinth** | [**ProjectModrinth**](ProjectModrinth.md) |  |  |
|**minecraftVersions** | **List&lt;String&gt;** | Version strings, newest first. |  |
|**loaders** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) | Mod loaders. |  |
|**genres** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) |  |  |
|**features** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) |  |  |
|**themes** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) |  |  |
|**environment** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) | Where it installs: &#x60;client-only&#x60;, &#x60;server-only&#x60;, &#x60;client-and-server&#x60;, &#x60;either-side&#x60;, … |  |
|**clientSide** | [**ClientSideEnum**](#ClientSideEnum) | Deprecated by Modrinth. |  |
|**serverSide** | [**ServerSideEnum**](#ServerSideEnum) | Deprecated by Modrinth. |  |
|**counts** | [**ProjectCounts**](ProjectCounts.md) |  |  |
|**featured** | [**ProjectIndexFeatured**](ProjectIndexFeatured.md) |  |  |
|**license** | [**ProjectLicense**](ProjectLicense.md) |  |  |
|**latestVersion** | [**ProjectLatestVersion**](ProjectLatestVersion.md) |  |  |
|**authors** | [**List&lt;ProjectAuthorsInner&gt;**](ProjectAuthorsInner.md) | Credits, as the project page shows them. |  |
|**platformUrls** | [**ProjectPlatformUrls**](ProjectPlatformUrls.md) |  |  |
|**sources** | [**List&lt;ProjectSourcesInner&gt;**](ProjectSourcesInner.md) | Every listing the project is downloaded from, including merged loader-specific ones. |  |
|**communityTagsCount** | **Integer** | Tags in &#x60;/community-tags&#x60; &#x60;active&#x60;: voted community tags plus the project&#39;s own genres, themes and features. |  |
|**ratings** | [**ProjectRatings**](ProjectRatings.md) |  |  [optional] |
|**avgCompletionHours** | **BigDecimal** | With &#x60;include&#x3D;completion&#x60;. Modpacks only; null for mods and when nobody has reported it. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| MOD | &quot;mod&quot; |
| MODPACK | &quot;modpack&quot; |



## Enum: ClientSideEnum

| Name | Value |
|---- | -----|
| REQUIRED | &quot;required&quot; |
| OPTIONAL | &quot;optional&quot; |
| UNSUPPORTED | &quot;unsupported&quot; |
| UNKNOWN | &quot;unknown&quot; |



## Enum: ServerSideEnum

| Name | Value |
|---- | -----|
| REQUIRED | &quot;required&quot; |
| OPTIONAL | &quot;optional&quot; |
| UNSUPPORTED | &quot;unsupported&quot; |
| UNKNOWN | &quot;unknown&quot; |



