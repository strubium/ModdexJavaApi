

# LookupMatch


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**key** | [**KeyEnum**](#KeyEnum) | Which identifier matched. |  |
|**value** | **String** | The value as sent. |  |
|**viaFacet** | **Boolean** | The identifier belongs to a loader-specific listing merged into this project. |  |
|**viaAlias** | **Boolean** | The ModDex slug is one this project used to have. |  |
|**alternatives** | **List&lt;Integer&gt;** | Other project IDs that share the slug and type (stale listings). |  |



## Enum: KeyEnum

| Name | Value |
|---- | -----|
| MODDEX_ID | &quot;moddex_id&quot; |
| MODDEX_SLUG | &quot;moddex_slug&quot; |
| CURSEFORGE_ID | &quot;curseforge_id&quot; |
| CURSEFORGE_SLUG | &quot;curseforge_slug&quot; |
| MODRINTH_ID | &quot;modrinth_id&quot; |
| MODRINTH_SLUG | &quot;modrinth_slug&quot; |



