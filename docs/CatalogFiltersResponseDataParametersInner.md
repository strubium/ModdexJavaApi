

# CatalogFiltersResponseDataParametersInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** |  |  |
|**type** | [**TypeEnum**](#TypeEnum) | &#x60;boolean&#x60; takes 1/0/true/false; &#x60;date&#x60; takes ISO 8601. |  |
|**_list** | **Boolean** | Takes a comma-separated list. |  |
|**maxValues** | **Integer** | List parameters: the most values one request may send. |  [optional] |
|**excludeParameter** | **String** | List parameters: the &#x60;_exclude&#x60; twin, if any. |  [optional] |
|**modeParameter** | **String** | List parameters: the any/all companion, if any. |  [optional] |
|**min** | **BigDecimal** | Scalar parameters. |  [optional] |
|**max** | **BigDecimal** | Scalar parameters. |  [optional] |
|**values** | [**List&lt;TaxonomyTerm&gt;**](TaxonomyTerm.md) | Every valid value; null when the vocabulary isn&#39;t listed here. |  |
|**description** | **String** |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| STRING | &quot;string&quot; |
| ENUM | &quot;enum&quot; |
| SLUG | &quot;slug&quot; |
| MINECRAFT_VERSION | &quot;minecraft_version&quot; |
| PROJECT_ID | &quot;project_id&quot; |
| BOOLEAN | &quot;boolean&quot; |
| NUMBER | &quot;number&quot; |
| INTEGER | &quot;integer&quot; |
| DATE | &quot;date&quot; |



