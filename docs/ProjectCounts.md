

# ProjectCounts


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**dependencies** | **Integer** | Entries in the dependency lists of both platforms together; a dependency declared on each platform can count twice. &#x60;/dependencies&#x60; reads one platform at a time, so its &#x60;meta.total&#x60; is usually lower. |  |
|**dependents** | **Integer** | Projects that depend on this one on either platform, each counted once. &#x60;/dependents&#x60; reads one platform at a time (&#x60;meta.platform&#x60;), so its &#x60;meta.total&#x60; can be lower. |  |
|**modpackDependents** | **Integer** | Modpacks that include the project. |  |
|**followers** | **Integer** | With &#x60;include&#x3D;counts&#x60;. |  [optional] |
|**stacks** | **Integer** | With &#x60;include&#x3D;counts&#x60;. |  [optional] |
|**libraryEntries** | **Integer** | With &#x60;include&#x3D;counts&#x60;. |  [optional] |



