

# ProjectTombstone


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** |  |  |
|**removed** | [**RemovedEnum**](#RemovedEnum) | Present, and true, only on a tombstone. |  |
|**reason** | [**ReasonEnum**](#ReasonEnum) |  |  |
|**canonicalId** | **Integer** | With &#x60;reason: merged&#x60;: the project this listing was merged into. |  [optional] |



## Enum: RemovedEnum

| Name | Value |
|---- | -----|
| TRUE | &quot;true&quot; |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| DELETED | &quot;deleted&quot; |
| MERGED | &quot;merged&quot; |



