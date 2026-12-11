

# Error


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**message** | **String** | For people to read. Branch on &#x60;code&#x60;, not on &#x60;message&#x60;. |  |
|**code** | [**CodeEnum**](#CodeEnum) | Stable error code. |  |
|**hint** | **String** | What to change to make the request work. |  [optional] |
|**errors** | **Map&lt;String, List&lt;String&gt;&gt;** | With &#x60;validation_failed&#x60;: the messages for each invalid parameter. |  [optional] |
|**candidates** | [**List&lt;ProjectSummary&gt;**](ProjectSummary.md) | With &#x60;ambiguous&#x60;: every project the value could mean. |  [optional] |
|**matches** | **Map&lt;String, Integer&gt;** | With &#x60;conflict&#x60;: the ModDex project ID each lookup parameter matched (null: no match), not the value sent. |  [optional] |
|**docsUrl** | **URI** | These docs. |  |



## Enum: CodeEnum

| Name | Value |
|---- | -----|
| BAD_REQUEST | &quot;bad_request&quot; |
| NOT_FOUND | &quot;not_found&quot; |
| METHOD_NOT_ALLOWED | &quot;method_not_allowed&quot; |
| VALIDATION_FAILED | &quot;validation_failed&quot; |
| AMBIGUOUS | &quot;ambiguous&quot; |
| CONFLICT | &quot;conflict&quot; |
| UNAUTHENTICATED | &quot;unauthenticated&quot; |
| TOKEN_EXPIRED | &quot;token_expired&quot; |
| FORBIDDEN | &quot;forbidden&quot; |
| RATE_LIMITED | &quot;rate_limited&quot; |
| PAGE_DEPTH_EXCEEDED | &quot;page_depth_exceeded&quot; |
| INVALID_CURSOR | &quot;invalid_cursor&quot; |
| API_VERSION_RETIRED | &quot;api_version_retired&quot; |
| SERVER_ERROR | &quot;server_error&quot; |
| SERVICE_UNAVAILABLE | &quot;service_unavailable&quot; |



