

# LookupParameterMatch


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**hit** | **Boolean** | Whether this parameter matched the project. |  |
|**key** | [**KeyEnum**](#KeyEnum) | The identifier tried (for &#x60;url&#x60;, the one the link mapped to). Null for a link ModDex doesn&#39;t cover. |  |
|**value** | **String** | The value looked up (for &#x60;url&#x60;, the ID or slug taken from the link). |  |
|**viaFacet** | **Boolean** |  |  |
|**viaAlias** | **Boolean** |  |  |
|**alternatives** | **List&lt;Integer&gt;** |  |  |



## Enum: KeyEnum

| Name | Value |
|---- | -----|
| MODDEX_ID | &quot;moddex_id&quot; |
| MODDEX_SLUG | &quot;moddex_slug&quot; |
| CURSEFORGE_ID | &quot;curseforge_id&quot; |
| CURSEFORGE_SLUG | &quot;curseforge_slug&quot; |
| MODRINTH_ID | &quot;modrinth_id&quot; |
| MODRINTH_SLUG | &quot;modrinth_slug&quot; |



