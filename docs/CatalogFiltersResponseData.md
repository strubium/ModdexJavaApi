

# CatalogFiltersResponseData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**parameters** | [**List&lt;CatalogFiltersResponseDataParametersInner&gt;**](CatalogFiltersResponseDataParametersInner.md) | One entry per &#x60;/v2/projects&#x60; parameter. |  |
|**modes** | [**List&lt;ModesEnum&gt;**](#List&lt;ModesEnum&gt;) | Values the &#x60;*_mode&#x60; parameters take. |  |
|**minecraftVersionGroups** | **List&lt;String&gt;** | Version groups for &#x60;mc_exact&#x3D;0&#x60;, newest first. |  |
|**sorts** | [**List&lt;CatalogFiltersResponseDataSortsInner&gt;**](CatalogFiltersResponseDataSortsInner.md) |  |  |
|**defaultSort** | **String** |  |  |
|**defaultSortWithQ** | **String** |  |  |
|**perPage** | [**CatalogFiltersResponseDataPerPage**](CatalogFiltersResponseDataPerPage.md) |  |  |
|**maxPageDepth** | **Integer** | &#x60;page × per_page&#x60; may not exceed this. |  |



## Enum: List&lt;ModesEnum&gt;

| Name | Value |
|---- | -----|
| ANY | &quot;any&quot; |
| ALL | &quot;all&quot; |



