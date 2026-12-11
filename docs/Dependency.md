

# Dependency


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**relationType** | [**RelationTypeEnum**](#RelationTypeEnum) | &#x60;unknown&#x60; when the listing gave none; &#x60;incompatible&#x60; in the &#x60;incompatible&#x60; list only. |  |
|**name** | **String** | The name the listing declared. |  |
|**curseforgeId** | **Integer** | The CurseForge project ID the listing declared. |  |
|**modrinthId** | **String** | The Modrinth project ID the listing declared. |  |
|**project** | [**ProjectIndex**](ProjectIndex.md) |  |  |



## Enum: RelationTypeEnum

| Name | Value |
|---- | -----|
| REQUIRED | &quot;required&quot; |
| OPTIONAL | &quot;optional&quot; |
| EMBEDDED | &quot;embedded&quot; |
| TOOL | &quot;tool&quot; |
| INCLUDE | &quot;include&quot; |
| UNKNOWN | &quot;unknown&quot; |
| INCOMPATIBLE | &quot;incompatible&quot; |



