

# ProjectSummary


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



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| MOD | &quot;mod&quot; |
| MODPACK | &quot;modpack&quot; |



