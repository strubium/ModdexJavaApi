# V2Api

All URIs are relative to *https://moddex.gg*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**v2APIRoot**](V2Api.md#v2APIRoot) | **GET** /api/v2 | API root. |
| [**v2APIRootWithHttpInfo**](V2Api.md#v2APIRootWithHttpInfo) | **GET** /api/v2 | API root. |
| [**v2BatchFileLookup**](V2Api.md#v2BatchFileLookup) | **GET** /api/v2/lookup/files/batch | Batch file lookup. |
| [**v2BatchFileLookupWithHttpInfo**](V2Api.md#v2BatchFileLookupWithHttpInfo) | **GET** /api/v2/lookup/files/batch | Batch file lookup. |
| [**v2BatchLookup**](V2Api.md#v2BatchLookup) | **GET** /api/v2/lookup/batch | Batch lookup. |
| [**v2BatchLookupWithHttpInfo**](V2Api.md#v2BatchLookupWithHttpInfo) | **GET** /api/v2/lookup/batch | Batch lookup. |
| [**v2ListAModpacksContents**](V2Api.md#v2ListAModpacksContents) | **GET** /api/v2/projects/{project_id}/contents | List a modpack&#39;s contents. |
| [**v2ListAModpacksContentsWithHttpInfo**](V2Api.md#v2ListAModpacksContentsWithHttpInfo) | **GET** /api/v2/projects/{project_id}/contents | List a modpack&#39;s contents. |
| [**v2ListAProjectsCommunityTags**](V2Api.md#v2ListAProjectsCommunityTags) | **GET** /api/v2/projects/{project_id}/community-tags | List a project&#39;s community tags. |
| [**v2ListAProjectsCommunityTagsWithHttpInfo**](V2Api.md#v2ListAProjectsCommunityTagsWithHttpInfo) | **GET** /api/v2/projects/{project_id}/community-tags | List a project&#39;s community tags. |
| [**v2ListAProjectsDependencies**](V2Api.md#v2ListAProjectsDependencies) | **GET** /api/v2/projects/{project_id}/dependencies | List a project&#39;s dependencies. |
| [**v2ListAProjectsDependenciesWithHttpInfo**](V2Api.md#v2ListAProjectsDependenciesWithHttpInfo) | **GET** /api/v2/projects/{project_id}/dependencies | List a project&#39;s dependencies. |
| [**v2ListAProjectsDependents**](V2Api.md#v2ListAProjectsDependents) | **GET** /api/v2/projects/{project_id}/dependents | List a project&#39;s dependents. |
| [**v2ListAProjectsDependentsWithHttpInfo**](V2Api.md#v2ListAProjectsDependentsWithHttpInfo) | **GET** /api/v2/projects/{project_id}/dependents | List a project&#39;s dependents. |
| [**v2ListAProjectsFiles**](V2Api.md#v2ListAProjectsFiles) | **GET** /api/v2/projects/{project_id}/files | List a project&#39;s files. |
| [**v2ListAProjectsFilesWithHttpInfo**](V2Api.md#v2ListAProjectsFilesWithHttpInfo) | **GET** /api/v2/projects/{project_id}/files | List a project&#39;s files. |
| [**v2ListAProjectsReviews**](V2Api.md#v2ListAProjectsReviews) | **GET** /api/v2/projects/{project_id}/reviews | List a project&#39;s reviews. |
| [**v2ListAProjectsReviewsWithHttpInfo**](V2Api.md#v2ListAProjectsReviewsWithHttpInfo) | **GET** /api/v2/projects/{project_id}/reviews | List a project&#39;s reviews. |
| [**v2ListAUsersReviews**](V2Api.md#v2ListAUsersReviews) | **GET** /api/v2/users/{user_id}/reviews | List a user&#39;s reviews. |
| [**v2ListAUsersReviewsWithHttpInfo**](V2Api.md#v2ListAUsersReviewsWithHttpInfo) | **GET** /api/v2/users/{user_id}/reviews | List a user&#39;s reviews. |
| [**v2ListAndSearchProjects**](V2Api.md#v2ListAndSearchProjects) | **GET** /api/v2/projects | List and search projects. |
| [**v2ListAndSearchProjectsWithHttpInfo**](V2Api.md#v2ListAndSearchProjectsWithHttpInfo) | **GET** /api/v2/projects | List and search projects. |
| [**v2ListMinecraftVersions**](V2Api.md#v2ListMinecraftVersions) | **GET** /api/v2/minecraft-versions | List Minecraft versions. |
| [**v2ListMinecraftVersionsWithHttpInfo**](V2Api.md#v2ListMinecraftVersionsWithHttpInfo) | **GET** /api/v2/minecraft-versions | List Minecraft versions. |
| [**v2ListModLoaders**](V2Api.md#v2ListModLoaders) | **GET** /api/v2/loaders | List mod loaders. |
| [**v2ListModLoadersWithHttpInfo**](V2Api.md#v2ListModLoadersWithHttpInfo) | **GET** /api/v2/loaders | List mod loaders. |
| [**v2ListPublicReviewIDs**](V2Api.md#v2ListPublicReviewIDs) | **GET** /api/v2/sync/reviews/ids | List public review IDs. |
| [**v2ListPublicReviewIDsWithHttpInfo**](V2Api.md#v2ListPublicReviewIDsWithHttpInfo) | **GET** /api/v2/sync/reviews/ids | List public review IDs. |
| [**v2ListReviews**](V2Api.md#v2ListReviews) | **GET** /api/v2/reviews | List reviews. |
| [**v2ListReviewsWithHttpInfo**](V2Api.md#v2ListReviewsWithHttpInfo) | **GET** /api/v2/reviews | List reviews. |
| [**v2ListSimilarProjects**](V2Api.md#v2ListSimilarProjects) | **GET** /api/v2/projects/{project_id}/similar | List similar projects. |
| [**v2ListSimilarProjectsWithHttpInfo**](V2Api.md#v2ListSimilarProjectsWithHttpInfo) | **GET** /api/v2/projects/{project_id}/similar | List similar projects. |
| [**v2ListTags**](V2Api.md#v2ListTags) | **GET** /api/v2/tags | List tags. |
| [**v2ListTagsWithHttpInfo**](V2Api.md#v2ListTagsWithHttpInfo) | **GET** /api/v2/tags | List tags. |
| [**v2ListTheCatalogFilters**](V2Api.md#v2ListTheCatalogFilters) | **GET** /api/v2/catalog/filters | List the catalog filters. |
| [**v2ListTheCatalogFiltersWithHttpInfo**](V2Api.md#v2ListTheCatalogFiltersWithHttpInfo) | **GET** /api/v2/catalog/filters | List the catalog filters. |
| [**v2LookUpAFile**](V2Api.md#v2LookUpAFile) | **GET** /api/v2/lookup/files | Look up a file. |
| [**v2LookUpAFileWithHttpInfo**](V2Api.md#v2LookUpAFileWithHttpInfo) | **GET** /api/v2/lookup/files | Look up a file. |
| [**v2LookUpAUserByUsername**](V2Api.md#v2LookUpAUserByUsername) | **GET** /api/v2/lookup/users/{username} | Look up a user by username. |
| [**v2LookUpAUserByUsernameWithHttpInfo**](V2Api.md#v2LookUpAUserByUsernameWithHttpInfo) | **GET** /api/v2/lookup/users/{username} | Look up a user by username. |
| [**v2LookUpByExplicitKeysOrALink**](V2Api.md#v2LookUpByExplicitKeysOrALink) | **GET** /api/v2/lookup | Look up by explicit keys or a link. |
| [**v2LookUpByExplicitKeysOrALinkWithHttpInfo**](V2Api.md#v2LookUpByExplicitKeysOrALinkWithHttpInfo) | **GET** /api/v2/lookup | Look up by explicit keys or a link. |
| [**v2LookUpByPlatformAndValue**](V2Api.md#v2LookUpByPlatformAndValue) | **GET** /api/v2/lookup/{platform}/{value} | Look up by platform and value. |
| [**v2LookUpByPlatformAndValueWithHttpInfo**](V2Api.md#v2LookUpByPlatformAndValueWithHttpInfo) | **GET** /api/v2/lookup/{platform}/{value} | Look up by platform and value. |
| [**v2LookUpByPlatformAndValueWithTheProjectsReviews**](V2Api.md#v2LookUpByPlatformAndValueWithTheProjectsReviews) | **GET** /api/v2/lookup/{platform}/{value}/reviews | Look up by platform and value, with the project&#39;s reviews. |
| [**v2LookUpByPlatformAndValueWithTheProjectsReviewsWithHttpInfo**](V2Api.md#v2LookUpByPlatformAndValueWithTheProjectsReviewsWithHttpInfo) | **GET** /api/v2/lookup/{platform}/{value}/reviews | Look up by platform and value, with the project&#39;s reviews. |
| [**v2ShowAProject**](V2Api.md#v2ShowAProject) | **GET** /api/v2/projects/{id} | Show a project. |
| [**v2ShowAProjectWithHttpInfo**](V2Api.md#v2ShowAProjectWithHttpInfo) | **GET** /api/v2/projects/{id} | Show a project. |
| [**v2ShowAReview**](V2Api.md#v2ShowAReview) | **GET** /api/v2/reviews/{id} | Show a review. |
| [**v2ShowAReviewWithHttpInfo**](V2Api.md#v2ShowAReviewWithHttpInfo) | **GET** /api/v2/reviews/{id} | Show a review. |
| [**v2ShowAUser**](V2Api.md#v2ShowAUser) | **GET** /api/v2/users/{id} | Show a user. |
| [**v2ShowAUserWithHttpInfo**](V2Api.md#v2ShowAUserWithHttpInfo) | **GET** /api/v2/users/{id} | Show a user. |
| [**v2SyncProjects**](V2Api.md#v2SyncProjects) | **GET** /api/v2/sync/projects | Sync projects. |
| [**v2SyncProjectsWithHttpInfo**](V2Api.md#v2SyncProjectsWithHttpInfo) | **GET** /api/v2/sync/projects | Sync projects. |
| [**v2SyncReviews**](V2Api.md#v2SyncReviews) | **GET** /api/v2/sync/reviews | Sync reviews. |
| [**v2SyncReviewsWithHttpInfo**](V2Api.md#v2SyncReviewsWithHttpInfo) | **GET** /api/v2/sync/reviews | Sync reviews. |



## v2APIRoot

> RootResponse v2APIRoot()

API root.

Identifies the API version and links to the documentation. Every caller gets the same response. Your rate-limit details are in the &#x60;X-RateLimit-*&#x60; headers, not the body.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            RootResponse result = apiInstance.v2APIRoot();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2APIRoot");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**RootResponse**](RootResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2APIRootWithHttpInfo

> ApiResponse<RootResponse> v2APIRoot v2APIRootWithHttpInfo()

API root.

Identifies the API version and links to the documentation. Every caller gets the same response. Your rate-limit details are in the &#x60;X-RateLimit-*&#x60; headers, not the body.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            ApiResponse<RootResponse> response = apiInstance.v2APIRootWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2APIRoot");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**RootResponse**](RootResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2BatchFileLookup

> FileBatchLookupResponse v2BatchFileLookup(sha1, curseforgeFileId)

Batch file lookup.

Up to 100 values in total across &#x60;sha1&#x60; and &#x60;curseforge_file_id&#x60;, comma-separated. Each maps to &#x60;{file, project, secondary}&#x60; or &#x60;null&#x60; (unknown, hidden or malformed). Output is keyed by each value as sent.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String sha1 = "sha1_example"; // String | Modrinth SHA1s.
        String curseforgeFileId = "curseforgeFileId_example"; // String | CurseForge file IDs.
        try {
            FileBatchLookupResponse result = apiInstance.v2BatchFileLookup(sha1, curseforgeFileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2BatchFileLookup");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sha1** | **String**| Modrinth SHA1s. | [optional] |
| **curseforgeFileId** | **String**| CurseForge file IDs. | [optional] |

### Return type

[**FileBatchLookupResponse**](FileBatchLookupResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Mixed |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2BatchFileLookupWithHttpInfo

> ApiResponse<FileBatchLookupResponse> v2BatchFileLookup v2BatchFileLookupWithHttpInfo(sha1, curseforgeFileId)

Batch file lookup.

Up to 100 values in total across &#x60;sha1&#x60; and &#x60;curseforge_file_id&#x60;, comma-separated. Each maps to &#x60;{file, project, secondary}&#x60; or &#x60;null&#x60; (unknown, hidden or malformed). Output is keyed by each value as sent.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String sha1 = "sha1_example"; // String | Modrinth SHA1s.
        String curseforgeFileId = "curseforgeFileId_example"; // String | CurseForge file IDs.
        try {
            ApiResponse<FileBatchLookupResponse> response = apiInstance.v2BatchFileLookupWithHttpInfo(sha1, curseforgeFileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2BatchFileLookup");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sha1** | **String**| Modrinth SHA1s. | [optional] |
| **curseforgeFileId** | **String**| CurseForge file IDs. | [optional] |

### Return type

ApiResponse<[**FileBatchLookupResponse**](FileBatchLookupResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Mixed |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2BatchLookup

> BatchLookupResponse v2BatchLookup(modrinth, curseforge, moddex, urls, type)

Batch lookup.

Up to 100 values in total, comma-separated, in one request (it counts as one request against the rate limit). &#x60;modrinth&#x60;, &#x60;curseforge&#x60; and &#x60;moddex&#x60; values are auto-detected as on the path lookup. &#x60;urls&#x60; takes links: URL-encode each one before joining them with commas. A &#x60;urls&#x60; value that decodes to several links (the commas between them were encoded too) is a 422. &#x60;type&#x60; applies to every value except a link that has its own type (&#x60;curseforge.com/projects/{id or slug}&#x60; has none, so &#x60;type&#x60; applies to it).  Each value maps to one of:  - a project summary - &#x60;null&#x60;: not on ModDex, or not a valid value - &#x60;{ambiguous: true, candidates: [...]}&#x60;: a slug shared by a mod and a modpack, with no &#x60;type&#x60; given  A bad value doesn&#39;t fail the rest of the batch. Output is keyed by each value as sent (trimmed); sort your values so identical batches share a cache entry.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String modrinth = "modrinth_example"; // String | Modrinth IDs or slugs.
        String curseforge = "curseforge_example"; // String | CurseForge IDs or slugs.
        String moddex = "moddex_example"; // String | ModDex IDs or slugs.
        String urls = "urls_example"; // String | ModDex, CurseForge or Modrinth links, each URL-encoded.
        String type = "type_example"; // String | `mod` or `modpack`.
        try {
            BatchLookupResponse result = apiInstance.v2BatchLookup(modrinth, curseforge, moddex, urls, type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2BatchLookup");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **modrinth** | **String**| Modrinth IDs or slugs. | [optional] |
| **curseforge** | **String**| CurseForge IDs or slugs. | [optional] |
| **moddex** | **String**| ModDex IDs or slugs. | [optional] |
| **urls** | **String**| ModDex, CurseForge or Modrinth links, each URL-encoded. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |

### Return type

[**BatchLookupResponse**](BatchLookupResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Mixed |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2BatchLookupWithHttpInfo

> ApiResponse<BatchLookupResponse> v2BatchLookup v2BatchLookupWithHttpInfo(modrinth, curseforge, moddex, urls, type)

Batch lookup.

Up to 100 values in total, comma-separated, in one request (it counts as one request against the rate limit). &#x60;modrinth&#x60;, &#x60;curseforge&#x60; and &#x60;moddex&#x60; values are auto-detected as on the path lookup. &#x60;urls&#x60; takes links: URL-encode each one before joining them with commas. A &#x60;urls&#x60; value that decodes to several links (the commas between them were encoded too) is a 422. &#x60;type&#x60; applies to every value except a link that has its own type (&#x60;curseforge.com/projects/{id or slug}&#x60; has none, so &#x60;type&#x60; applies to it).  Each value maps to one of:  - a project summary - &#x60;null&#x60;: not on ModDex, or not a valid value - &#x60;{ambiguous: true, candidates: [...]}&#x60;: a slug shared by a mod and a modpack, with no &#x60;type&#x60; given  A bad value doesn&#39;t fail the rest of the batch. Output is keyed by each value as sent (trimmed); sort your values so identical batches share a cache entry.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String modrinth = "modrinth_example"; // String | Modrinth IDs or slugs.
        String curseforge = "curseforge_example"; // String | CurseForge IDs or slugs.
        String moddex = "moddex_example"; // String | ModDex IDs or slugs.
        String urls = "urls_example"; // String | ModDex, CurseForge or Modrinth links, each URL-encoded.
        String type = "type_example"; // String | `mod` or `modpack`.
        try {
            ApiResponse<BatchLookupResponse> response = apiInstance.v2BatchLookupWithHttpInfo(modrinth, curseforge, moddex, urls, type);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2BatchLookup");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **modrinth** | **String**| Modrinth IDs or slugs. | [optional] |
| **curseforge** | **String**| CurseForge IDs or slugs. | [optional] |
| **moddex** | **String**| ModDex IDs or slugs. | [optional] |
| **urls** | **String**| ModDex, CurseForge or Modrinth links, each URL-encoded. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |

### Return type

ApiResponse<[**BatchLookupResponse**](BatchLookupResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Mixed |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAModpacksContents

> DependencyListResponse v2ListAModpacksContents(projectId, platform, source, relationType, sort, direction, perPage, page)

List a modpack&#39;s contents.

The mods a modpack ships, which are its dependencies: the same list, parameters and shape as \&quot;List a project&#39;s dependencies\&quot;. A mod is a 404. For the modpacks that contain a mod, use \&quot;List a project&#39;s dependents\&quot; with &#x60;type&#x3D;modpack&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID of a modpack.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`.
        Integer source = 56; // Integer | A `sources[].project_id`.
        String relationType = "relationType_example"; // String | `required`, `optional`, `embedded`, `tool` or `include`.
        String sort = "sort_example"; // String | As for dependencies.
        String direction = "direction_example"; // String | `asc` or `desc`.
        Integer perPage = 56; // Integer | 1 to 100. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            DependencyListResponse result = apiInstance.v2ListAModpacksContents(projectId, platform, source, relationType, sort, direction, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAModpacksContents");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID of a modpack. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. | [optional] |
| **source** | **Integer**| A &#x60;sources[].project_id&#x60;. | [optional] |
| **relationType** | **String**| &#x60;required&#x60;, &#x60;optional&#x60;, &#x60;embedded&#x60;, &#x60;tool&#x60; or &#x60;include&#x60;. | [optional] |
| **sort** | **String**| As for dependencies. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. | [optional] |
| **perPage** | **Integer**| 1 to 100. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**DependencyListResponse**](DependencyListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Contents |  -  |
| **404** | A mod |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAModpacksContentsWithHttpInfo

> ApiResponse<DependencyListResponse> v2ListAModpacksContents v2ListAModpacksContentsWithHttpInfo(projectId, platform, source, relationType, sort, direction, perPage, page)

List a modpack&#39;s contents.

The mods a modpack ships, which are its dependencies: the same list, parameters and shape as \&quot;List a project&#39;s dependencies\&quot;. A mod is a 404. For the modpacks that contain a mod, use \&quot;List a project&#39;s dependents\&quot; with &#x60;type&#x3D;modpack&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID of a modpack.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`.
        Integer source = 56; // Integer | A `sources[].project_id`.
        String relationType = "relationType_example"; // String | `required`, `optional`, `embedded`, `tool` or `include`.
        String sort = "sort_example"; // String | As for dependencies.
        String direction = "direction_example"; // String | `asc` or `desc`.
        Integer perPage = 56; // Integer | 1 to 100. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<DependencyListResponse> response = apiInstance.v2ListAModpacksContentsWithHttpInfo(projectId, platform, source, relationType, sort, direction, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAModpacksContents");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID of a modpack. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. | [optional] |
| **source** | **Integer**| A &#x60;sources[].project_id&#x60;. | [optional] |
| **relationType** | **String**| &#x60;required&#x60;, &#x60;optional&#x60;, &#x60;embedded&#x60;, &#x60;tool&#x60; or &#x60;include&#x60;. | [optional] |
| **sort** | **String**| As for dependencies. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. | [optional] |
| **perPage** | **Integer**| 1 to 100. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**DependencyListResponse**](DependencyListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Contents |  -  |
| **404** | A mod |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAProjectsCommunityTags

> CommunityTagListResponse v2ListAProjectsCommunityTags(projectId)

List a project&#39;s community tags.

The genre, theme and feature tags on the project, as its community tag panel shows them. &#x60;active&#x60; is every tag currently applied, pinned tags first, then by name. &#x60;proposed&#x60; lists tags the community has suggested but not yet applied, highest score first. A tag that only comes from the platform listing has no community record yet, so its &#x60;weighted_score&#x60; and &#x60;unique_voter_count&#x60; are null.  The list isn&#39;t paginated, since a project has a few dozen tags at most.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        try {
            CommunityTagListResponse result = apiInstance.v2ListAProjectsCommunityTags(projectId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsCommunityTags");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |

### Return type

[**CommunityTagListResponse**](CommunityTagListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Tags |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAProjectsCommunityTagsWithHttpInfo

> ApiResponse<CommunityTagListResponse> v2ListAProjectsCommunityTags v2ListAProjectsCommunityTagsWithHttpInfo(projectId)

List a project&#39;s community tags.

The genre, theme and feature tags on the project, as its community tag panel shows them. &#x60;active&#x60; is every tag currently applied, pinned tags first, then by name. &#x60;proposed&#x60; lists tags the community has suggested but not yet applied, highest score first. A tag that only comes from the platform listing has no community record yet, so its &#x60;weighted_score&#x60; and &#x60;unique_voter_count&#x60; are null.  The list isn&#39;t paginated, since a project has a few dozen tags at most.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        try {
            ApiResponse<CommunityTagListResponse> response = apiInstance.v2ListAProjectsCommunityTagsWithHttpInfo(projectId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsCommunityTags");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |

### Return type

ApiResponse<[**CommunityTagListResponse**](CommunityTagListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Tags |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAProjectsDependencies

> DependencyListResponse v2ListAProjectsDependencies(projectId, platform, source, relationType, sort, direction, perPage, page)

List a project&#39;s dependencies.

What the project&#39;s Dependencies tab lists: the projects it requires, optionally uses, embeds or ships with, as its own listing declares them. A dependency ModDex has is &#x60;project&#x60;, in the list shape, always the project&#39;s main page even when the listing named a loader-specific one. A dependency ModDex doesn&#39;t have has &#x60;project: null&#x60; and only its platform ID and name.  On a project listed on both CurseForge and Modrinth, the two listings usually name the same libraries, so the list is read one platform at a time, as on the website: &#x60;platform&#x60; picks which (default: the website&#39;s), and a library on both appears once. &#x60;meta.platform&#x60; is null when the choice makes no difference.  Incompatible projects are listed in full under &#x60;incompatible&#x60;, not in &#x60;data&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`.
        Integer source = 56; // Integer | A `sources[].project_id` from \"Show a project\": read that merged loader-specific listing's own list.
        String relationType = "relationType_example"; // String | `required`, `optional`, `embedded`, `tool` or `include`.
        String sort = "sort_example"; // String | `downloads_count` (default), `name`, `bayesian_rating`, `average_rating`, `total_ratings`, `last_updated_at`, `published_at`. Dependencies ModDex doesn't have sort last.
        String direction = "direction_example"; // String | `asc` or `desc`. Defaults to `asc` for `name`, `desc` otherwise.
        Integer perPage = 56; // Integer | 1 to 100. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            DependencyListResponse result = apiInstance.v2ListAProjectsDependencies(projectId, platform, source, relationType, sort, direction, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsDependencies");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. | [optional] |
| **source** | **Integer**| A &#x60;sources[].project_id&#x60; from \&quot;Show a project\&quot;: read that merged loader-specific listing&#39;s own list. | [optional] |
| **relationType** | **String**| &#x60;required&#x60;, &#x60;optional&#x60;, &#x60;embedded&#x60;, &#x60;tool&#x60; or &#x60;include&#x60;. | [optional] |
| **sort** | **String**| &#x60;downloads_count&#x60; (default), &#x60;name&#x60;, &#x60;bayesian_rating&#x60;, &#x60;average_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;last_updated_at&#x60;, &#x60;published_at&#x60;. Dependencies ModDex doesn&#39;t have sort last. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. Defaults to &#x60;asc&#x60; for &#x60;name&#x60;, &#x60;desc&#x60; otherwise. | [optional] |
| **perPage** | **Integer**| 1 to 100. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**DependencyListResponse**](DependencyListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Dependencies |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAProjectsDependenciesWithHttpInfo

> ApiResponse<DependencyListResponse> v2ListAProjectsDependencies v2ListAProjectsDependenciesWithHttpInfo(projectId, platform, source, relationType, sort, direction, perPage, page)

List a project&#39;s dependencies.

What the project&#39;s Dependencies tab lists: the projects it requires, optionally uses, embeds or ships with, as its own listing declares them. A dependency ModDex has is &#x60;project&#x60;, in the list shape, always the project&#39;s main page even when the listing named a loader-specific one. A dependency ModDex doesn&#39;t have has &#x60;project: null&#x60; and only its platform ID and name.  On a project listed on both CurseForge and Modrinth, the two listings usually name the same libraries, so the list is read one platform at a time, as on the website: &#x60;platform&#x60; picks which (default: the website&#39;s), and a library on both appears once. &#x60;meta.platform&#x60; is null when the choice makes no difference.  Incompatible projects are listed in full under &#x60;incompatible&#x60;, not in &#x60;data&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`.
        Integer source = 56; // Integer | A `sources[].project_id` from \"Show a project\": read that merged loader-specific listing's own list.
        String relationType = "relationType_example"; // String | `required`, `optional`, `embedded`, `tool` or `include`.
        String sort = "sort_example"; // String | `downloads_count` (default), `name`, `bayesian_rating`, `average_rating`, `total_ratings`, `last_updated_at`, `published_at`. Dependencies ModDex doesn't have sort last.
        String direction = "direction_example"; // String | `asc` or `desc`. Defaults to `asc` for `name`, `desc` otherwise.
        Integer perPage = 56; // Integer | 1 to 100. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<DependencyListResponse> response = apiInstance.v2ListAProjectsDependenciesWithHttpInfo(projectId, platform, source, relationType, sort, direction, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsDependencies");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. | [optional] |
| **source** | **Integer**| A &#x60;sources[].project_id&#x60; from \&quot;Show a project\&quot;: read that merged loader-specific listing&#39;s own list. | [optional] |
| **relationType** | **String**| &#x60;required&#x60;, &#x60;optional&#x60;, &#x60;embedded&#x60;, &#x60;tool&#x60; or &#x60;include&#x60;. | [optional] |
| **sort** | **String**| &#x60;downloads_count&#x60; (default), &#x60;name&#x60;, &#x60;bayesian_rating&#x60;, &#x60;average_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;last_updated_at&#x60;, &#x60;published_at&#x60;. Dependencies ModDex doesn&#39;t have sort last. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. Defaults to &#x60;asc&#x60; for &#x60;name&#x60;, &#x60;desc&#x60; otherwise. | [optional] |
| **perPage** | **Integer**| 1 to 100. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**DependencyListResponse**](DependencyListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Dependencies |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAProjectsDependents

> DependentListResponse v2ListAProjectsDependents(projectId, platform, type, sort, direction, perPage, page)

List a project&#39;s dependents.

What the project&#39;s Dependents tab lists: every project whose own listing declares this one as a dependency (incompatible declarations don&#39;t count), including delisted projects (&#x60;available: false&#x60;), as the website does. Each row&#39;s &#x60;relation_type&#x60; is how it depends on this one.  On a project listed on both platforms the list is read one platform at a time, by where the dependent is listed: &#x60;platform&#x60; picks which (default: the website&#39;s). &#x60;meta.platform&#x60; is null when the choice makes no difference.  Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`.
        String type = "type_example"; // String | `mod` or `modpack`.
        String sort = "sort_example"; // String | `downloads_count` (default), `name`, `bayesian_rating`, `average_rating`, `total_ratings`, `last_updated_at`, `published_at`.
        String direction = "direction_example"; // String | `asc` or `desc`. Defaults to `asc` for `name`, `desc` otherwise.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            DependentListResponse result = apiInstance.v2ListAProjectsDependents(projectId, platform, type, sort, direction, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsDependents");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **sort** | **String**| &#x60;downloads_count&#x60; (default), &#x60;name&#x60;, &#x60;bayesian_rating&#x60;, &#x60;average_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;last_updated_at&#x60;, &#x60;published_at&#x60;. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. Defaults to &#x60;asc&#x60; for &#x60;name&#x60;, &#x60;desc&#x60; otherwise. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**DependentListResponse**](DependentListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Dependents |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAProjectsDependentsWithHttpInfo

> ApiResponse<DependentListResponse> v2ListAProjectsDependents v2ListAProjectsDependentsWithHttpInfo(projectId, platform, type, sort, direction, perPage, page)

List a project&#39;s dependents.

What the project&#39;s Dependents tab lists: every project whose own listing declares this one as a dependency (incompatible declarations don&#39;t count), including delisted projects (&#x60;available: false&#x60;), as the website does. Each row&#39;s &#x60;relation_type&#x60; is how it depends on this one.  On a project listed on both platforms the list is read one platform at a time, by where the dependent is listed: &#x60;platform&#x60; picks which (default: the website&#39;s). &#x60;meta.platform&#x60; is null when the choice makes no difference.  Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`.
        String type = "type_example"; // String | `mod` or `modpack`.
        String sort = "sort_example"; // String | `downloads_count` (default), `name`, `bayesian_rating`, `average_rating`, `total_ratings`, `last_updated_at`, `published_at`.
        String direction = "direction_example"; // String | `asc` or `desc`. Defaults to `asc` for `name`, `desc` otherwise.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<DependentListResponse> response = apiInstance.v2ListAProjectsDependentsWithHttpInfo(projectId, platform, type, sort, direction, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsDependents");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **sort** | **String**| &#x60;downloads_count&#x60; (default), &#x60;name&#x60;, &#x60;bayesian_rating&#x60;, &#x60;average_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;last_updated_at&#x60;, &#x60;published_at&#x60;. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. Defaults to &#x60;asc&#x60; for &#x60;name&#x60;, &#x60;desc&#x60; otherwise. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**DependentListResponse**](DependentListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Dependents |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAProjectsFiles

> ProjectFileListResponse v2ListAProjectsFiles(projectId, platform, minecraftVersion, loader, releaseType, sort, direction, include, perPage, page)

List a project&#39;s files.

The project&#39;s Files tab, one platform at a time: the files of the project and of every loader-specific listing merged into it. Without &#x60;platform&#x60; you get the platform the website opens on; &#x60;meta.platforms&#x60; lists every platform with files.  One row per release. A CurseForge row is a file, with its server pack attached. A Modrinth row is a version: its primary file&#39;s fields at the top level, its other files in &#x60;secondary_files&#x60;.  &#x60;download_url&#x60; and &#x60;platform_url&#x60; are null while the listing that published the file is delisted. Download links go to the platform&#39;s own download or version page, not a CDN.  &#x60;include&#x3D;changelog&#x60; adds each release&#39;s changelog as sanitized HTML and caps &#x60;per_page&#x60; at 10. A changelog over 100 KB is cut short (&#x60;changelog_truncated: true&#x60;); the full text is on &#x60;platform_url&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`. Defaults to the website's tab.
        String minecraftVersion = "minecraftVersion_example"; // String | An exact version as the file lists it.
        String loader = "loader_example"; // String | A loader as the file lists it (`fabric`, `forge`, `neoforge`, `quilt`, …).
        String releaseType = "releaseType_example"; // String | `release`, `beta` or `alpha`.
        String sort = "sort_example"; // String | `released_at` (default), `downloads_count` or `version_number`.
        String direction = "direction_example"; // String | `asc` or `desc` (default).
        String include = "include_example"; // String | `changelog`.
        Integer perPage = 56; // Integer | 1 to 50 (10 with `include=changelog`). Default 20 (10 with `include=changelog`).
        Integer page = 56; // Integer | Default 1.
        try {
            ProjectFileListResponse result = apiInstance.v2ListAProjectsFiles(projectId, platform, minecraftVersion, loader, releaseType, sort, direction, include, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsFiles");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. Defaults to the website&#39;s tab. | [optional] |
| **minecraftVersion** | **String**| An exact version as the file lists it. | [optional] |
| **loader** | **String**| A loader as the file lists it (&#x60;fabric&#x60;, &#x60;forge&#x60;, &#x60;neoforge&#x60;, &#x60;quilt&#x60;, …). | [optional] |
| **releaseType** | **String**| &#x60;release&#x60;, &#x60;beta&#x60; or &#x60;alpha&#x60;. | [optional] |
| **sort** | **String**| &#x60;released_at&#x60; (default), &#x60;downloads_count&#x60; or &#x60;version_number&#x60;. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60; (default). | [optional] |
| **include** | **String**| &#x60;changelog&#x60;. | [optional] |
| **perPage** | **Integer**| 1 to 50 (10 with &#x60;include&#x3D;changelog&#x60;). Default 20 (10 with &#x60;include&#x3D;changelog&#x60;). | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**ProjectFileListResponse**](ProjectFileListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Modrinth versions |  -  |
| **422** | Too many changelogs |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAProjectsFilesWithHttpInfo

> ApiResponse<ProjectFileListResponse> v2ListAProjectsFiles v2ListAProjectsFilesWithHttpInfo(projectId, platform, minecraftVersion, loader, releaseType, sort, direction, include, perPage, page)

List a project&#39;s files.

The project&#39;s Files tab, one platform at a time: the files of the project and of every loader-specific listing merged into it. Without &#x60;platform&#x60; you get the platform the website opens on; &#x60;meta.platforms&#x60; lists every platform with files.  One row per release. A CurseForge row is a file, with its server pack attached. A Modrinth row is a version: its primary file&#39;s fields at the top level, its other files in &#x60;secondary_files&#x60;.  &#x60;download_url&#x60; and &#x60;platform_url&#x60; are null while the listing that published the file is delisted. Download links go to the platform&#39;s own download or version page, not a CDN.  &#x60;include&#x3D;changelog&#x60; adds each release&#39;s changelog as sanitized HTML and caps &#x60;per_page&#x60; at 10. A changelog over 100 KB is cut short (&#x60;changelog_truncated: true&#x60;); the full text is on &#x60;platform_url&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String platform = "platform_example"; // String | `curseforge` or `modrinth`. Defaults to the website's tab.
        String minecraftVersion = "minecraftVersion_example"; // String | An exact version as the file lists it.
        String loader = "loader_example"; // String | A loader as the file lists it (`fabric`, `forge`, `neoforge`, `quilt`, …).
        String releaseType = "releaseType_example"; // String | `release`, `beta` or `alpha`.
        String sort = "sort_example"; // String | `released_at` (default), `downloads_count` or `version_number`.
        String direction = "direction_example"; // String | `asc` or `desc` (default).
        String include = "include_example"; // String | `changelog`.
        Integer perPage = 56; // Integer | 1 to 50 (10 with `include=changelog`). Default 20 (10 with `include=changelog`).
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<ProjectFileListResponse> response = apiInstance.v2ListAProjectsFilesWithHttpInfo(projectId, platform, minecraftVersion, loader, releaseType, sort, direction, include, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsFiles");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **platform** | **String**| &#x60;curseforge&#x60; or &#x60;modrinth&#x60;. Defaults to the website&#39;s tab. | [optional] |
| **minecraftVersion** | **String**| An exact version as the file lists it. | [optional] |
| **loader** | **String**| A loader as the file lists it (&#x60;fabric&#x60;, &#x60;forge&#x60;, &#x60;neoforge&#x60;, &#x60;quilt&#x60;, …). | [optional] |
| **releaseType** | **String**| &#x60;release&#x60;, &#x60;beta&#x60; or &#x60;alpha&#x60;. | [optional] |
| **sort** | **String**| &#x60;released_at&#x60; (default), &#x60;downloads_count&#x60; or &#x60;version_number&#x60;. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60; (default). | [optional] |
| **include** | **String**| &#x60;changelog&#x60;. | [optional] |
| **perPage** | **Integer**| 1 to 50 (10 with &#x60;include&#x3D;changelog&#x60;). Default 20 (10 with &#x60;include&#x3D;changelog&#x60;). | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**ProjectFileListResponse**](ProjectFileListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Modrinth versions |  -  |
| **422** | Too many changelogs |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAProjectsReviews

> ReviewListResponse v2ListAProjectsReviews(projectId, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page)

List a project&#39;s reviews.

Approved written reviews, as the project&#39;s Reviews tab shows them. Quick ratings (stars only) count toward &#x60;rating&#x60; but aren&#39;t listed.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        String minecraftVersions = "minecraftVersions_example"; // String | Comma-separated versions the reviewer played; `1.20` matches every 1.20.x.
        String playStatuses = "playStatuses_example"; // String | Comma-separated: `playing`, `played`, `completed`, `on_hold`, `dropped`.
        Integer playtimeMin = 56; // Integer | Minimum hours played.
        String media = "media_example"; // String | `all` (default), `with_images` or `text_only`.
        Boolean verifiedOnly = true; // Boolean | Only reviews by the project's verified developers.
        Boolean hasDeveloperResponse = true; // Boolean | Only reviews the developer answered.
        String packVersion = "packVersion_example"; // String | Comma-separated pack versions, matched exactly.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ReviewListResponse result = apiInstance.v2ListAProjectsReviews(projectId, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **minRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **maxRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **minecraftVersions** | **String**| Comma-separated versions the reviewer played; &#x60;1.20&#x60; matches every 1.20.x. | [optional] |
| **playStatuses** | **String**| Comma-separated: &#x60;playing&#x60;, &#x60;played&#x60;, &#x60;completed&#x60;, &#x60;on_hold&#x60;, &#x60;dropped&#x60;. | [optional] |
| **playtimeMin** | **Integer**| Minimum hours played. | [optional] |
| **media** | **String**| &#x60;all&#x60; (default), &#x60;with_images&#x60; or &#x60;text_only&#x60;. | [optional] |
| **verifiedOnly** | **Boolean**| Only reviews by the project&#39;s verified developers. | [optional] |
| **hasDeveloperResponse** | **Boolean**| Only reviews the developer answered. | [optional] |
| **packVersion** | **String**| Comma-separated pack versions, matched exactly. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**ReviewListResponse**](ReviewListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAProjectsReviewsWithHttpInfo

> ApiResponse<ReviewListResponse> v2ListAProjectsReviews v2ListAProjectsReviewsWithHttpInfo(projectId, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page)

List a project&#39;s reviews.

Approved written reviews, as the project&#39;s Reviews tab shows them. Quick ratings (stars only) count toward &#x60;rating&#x60; but aren&#39;t listed.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        String minecraftVersions = "minecraftVersions_example"; // String | Comma-separated versions the reviewer played; `1.20` matches every 1.20.x.
        String playStatuses = "playStatuses_example"; // String | Comma-separated: `playing`, `played`, `completed`, `on_hold`, `dropped`.
        Integer playtimeMin = 56; // Integer | Minimum hours played.
        String media = "media_example"; // String | `all` (default), `with_images` or `text_only`.
        Boolean verifiedOnly = true; // Boolean | Only reviews by the project's verified developers.
        Boolean hasDeveloperResponse = true; // Boolean | Only reviews the developer answered.
        String packVersion = "packVersion_example"; // String | Comma-separated pack versions, matched exactly.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<ReviewListResponse> response = apiInstance.v2ListAProjectsReviewsWithHttpInfo(projectId, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAProjectsReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **minRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **maxRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **minecraftVersions** | **String**| Comma-separated versions the reviewer played; &#x60;1.20&#x60; matches every 1.20.x. | [optional] |
| **playStatuses** | **String**| Comma-separated: &#x60;playing&#x60;, &#x60;played&#x60;, &#x60;completed&#x60;, &#x60;on_hold&#x60;, &#x60;dropped&#x60;. | [optional] |
| **playtimeMin** | **Integer**| Minimum hours played. | [optional] |
| **media** | **String**| &#x60;all&#x60; (default), &#x60;with_images&#x60; or &#x60;text_only&#x60;. | [optional] |
| **verifiedOnly** | **Boolean**| Only reviews by the project&#39;s verified developers. | [optional] |
| **hasDeveloperResponse** | **Boolean**| Only reviews the developer answered. | [optional] |
| **packVersion** | **String**| Comma-separated pack versions, matched exactly. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**ReviewListResponse**](ReviewListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAUsersReviews

> ReviewListResponse v2ListAUsersReviews(userId, projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page)

List a user&#39;s reviews.

The member&#39;s public reviews, newest first: approved written reviews of projects that have a page. Add quick ratings (stars only) with &#x60;written_only&#x3D;0&#x60;. Takes every parameter of List reviews. &#x60;counts.reviews&#x60; on the profile is this list&#39;s unfiltered &#x60;meta.total&#x60;.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;. Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer userId = 56; // Integer | The user ID.
        String projectIds = "projectIds_example"; // String | Up to 50 comma-separated ModDex project IDs. A merged listing's ID means its project's reviews.
        String type = "type_example"; // String | `mod` or `modpack`.
        String since = "since_example"; // String | Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone.
        Boolean writtenOnly = true; // Boolean | Default true. False adds quick ratings.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        String minecraftVersions = "minecraftVersions_example"; // String | Comma-separated versions the reviewer played; `1.20` matches every 1.20.x.
        String playStatuses = "playStatuses_example"; // String | Comma-separated: `playing`, `played`, `completed`, `on_hold`, `dropped`.
        Integer playtimeMin = 56; // Integer | Minimum hours played.
        String media = "media_example"; // String | `all` (default), `with_images` or `text_only`.
        Boolean verifiedOnly = true; // Boolean | Only reviews written as the project's verified developer.
        Boolean hasDeveloperResponse = true; // Boolean | Only reviews the developer answered.
        String packVersion = "packVersion_example"; // String | Comma-separated pack versions, matched exactly.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ReviewListResponse result = apiInstance.v2ListAUsersReviews(userId, projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAUsersReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **userId** | **Integer**| The user ID. | |
| **projectIds** | **String**| Up to 50 comma-separated ModDex project IDs. A merged listing&#39;s ID means its project&#39;s reviews. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **since** | **String**| Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. | [optional] |
| **writtenOnly** | **Boolean**| Default true. False adds quick ratings. | [optional] |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **minRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **maxRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **minecraftVersions** | **String**| Comma-separated versions the reviewer played; &#x60;1.20&#x60; matches every 1.20.x. | [optional] |
| **playStatuses** | **String**| Comma-separated: &#x60;playing&#x60;, &#x60;played&#x60;, &#x60;completed&#x60;, &#x60;on_hold&#x60;, &#x60;dropped&#x60;. | [optional] |
| **playtimeMin** | **Integer**| Minimum hours played. | [optional] |
| **media** | **String**| &#x60;all&#x60; (default), &#x60;with_images&#x60; or &#x60;text_only&#x60;. | [optional] |
| **verifiedOnly** | **Boolean**| Only reviews written as the project&#39;s verified developer. | [optional] |
| **hasDeveloperResponse** | **Boolean**| Only reviews the developer answered. | [optional] |
| **packVersion** | **String**| Comma-separated pack versions, matched exactly. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**ReviewListResponse**](ReviewListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **404** | No such public user |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAUsersReviewsWithHttpInfo

> ApiResponse<ReviewListResponse> v2ListAUsersReviews v2ListAUsersReviewsWithHttpInfo(userId, projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page)

List a user&#39;s reviews.

The member&#39;s public reviews, newest first: approved written reviews of projects that have a page. Add quick ratings (stars only) with &#x60;written_only&#x3D;0&#x60;. Takes every parameter of List reviews. &#x60;counts.reviews&#x60; on the profile is this list&#39;s unfiltered &#x60;meta.total&#x60;.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;. Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer userId = 56; // Integer | The user ID.
        String projectIds = "projectIds_example"; // String | Up to 50 comma-separated ModDex project IDs. A merged listing's ID means its project's reviews.
        String type = "type_example"; // String | `mod` or `modpack`.
        String since = "since_example"; // String | Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone.
        Boolean writtenOnly = true; // Boolean | Default true. False adds quick ratings.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        String minecraftVersions = "minecraftVersions_example"; // String | Comma-separated versions the reviewer played; `1.20` matches every 1.20.x.
        String playStatuses = "playStatuses_example"; // String | Comma-separated: `playing`, `played`, `completed`, `on_hold`, `dropped`.
        Integer playtimeMin = 56; // Integer | Minimum hours played.
        String media = "media_example"; // String | `all` (default), `with_images` or `text_only`.
        Boolean verifiedOnly = true; // Boolean | Only reviews written as the project's verified developer.
        Boolean hasDeveloperResponse = true; // Boolean | Only reviews the developer answered.
        String packVersion = "packVersion_example"; // String | Comma-separated pack versions, matched exactly.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<ReviewListResponse> response = apiInstance.v2ListAUsersReviewsWithHttpInfo(userId, projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAUsersReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **userId** | **Integer**| The user ID. | |
| **projectIds** | **String**| Up to 50 comma-separated ModDex project IDs. A merged listing&#39;s ID means its project&#39;s reviews. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **since** | **String**| Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. | [optional] |
| **writtenOnly** | **Boolean**| Default true. False adds quick ratings. | [optional] |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **minRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **maxRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **minecraftVersions** | **String**| Comma-separated versions the reviewer played; &#x60;1.20&#x60; matches every 1.20.x. | [optional] |
| **playStatuses** | **String**| Comma-separated: &#x60;playing&#x60;, &#x60;played&#x60;, &#x60;completed&#x60;, &#x60;on_hold&#x60;, &#x60;dropped&#x60;. | [optional] |
| **playtimeMin** | **Integer**| Minimum hours played. | [optional] |
| **media** | **String**| &#x60;all&#x60; (default), &#x60;with_images&#x60; or &#x60;text_only&#x60;. | [optional] |
| **verifiedOnly** | **Boolean**| Only reviews written as the project&#39;s verified developer. | [optional] |
| **hasDeveloperResponse** | **Boolean**| Only reviews the developer answered. | [optional] |
| **packVersion** | **String**| Comma-separated pack versions, matched exactly. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**ReviewListResponse**](ReviewListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **404** | No such public user |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListAndSearchProjects

> ProjectListResponse v2ListAndSearchProjects(q, type, featured, loaders, loadersExclude, genres, genresExclude, genresMode, features, featuresExclude, featuresMode, themes, themesExclude, themesMode, minecraftVersions, minecraftVersionsExclude, mcMode, mcExact, environment, environmentExclude, platforms, platformsExclude, minRating, maxRating, minReviews, maxReviews, minDownloads, maxDownloads, packSize, minModpackUsage, authors, authorsExclude, curseforgeAuthors, curseforgeAuthorsExclude, modrinthAuthors, modrinthAuthorsExclude, usesMods, usesModsExclude, usesModsMode, licenses, licensesExclude, openSource, licenseCategories, licenseCategoriesExclude, hasSource, hasWiki, updatedSince, updatedBefore, sort, direction, perPage, page)

List and search projects.

The catalog, as a guest sees it on the website: listed projects only (no delisted projects and no merged loader-specific listings), with every filter and sort the catalog page has. &#x60;/v2/catalog/filters&#x60; lists every parameter and its valid values; an unknown parameter or value is a 422.  Most list filters have an &#x60;_exclude&#x60; twin (&#x60;genres_exclude&#x3D;&#x60;); &#x60;genres&#x60;, &#x60;features&#x60;, &#x60;themes&#x60;, &#x60;minecraft_versions&#x60; (&#x60;mc_mode&#x60;) and &#x60;uses_mods&#x60; take an any/all mode. Searches (&#x60;q&#x60;) and filtered requests count against a separate, lower rate limit; paging, sorting and &#x60;type&#x60; don&#39;t.  A search returns at most 1,000 matches and needs the search engine: while it is down, &#x60;q&#x60; gets a 503 and listing without &#x60;q&#x60; still works. Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.  A page can hold fewer than &#x60;per_page&#x60; projects while the search index catches up with a project that was just removed; &#x60;meta.total&#x60; still counts it until then.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String q = "q_example"; // String | Full-text search, 3 to 200 characters. Sorts by `relevance` unless `sort` is given.
        String type = "type_example"; // String | `mod` or `modpack`.
        Boolean featured = true; // Boolean | Only staff picks.
        String loaders = "loaders_example"; // String | Loader slugs (see `/v2/loaders`). With `minecraft_versions`, one file must match both.
        String loadersExclude = "loadersExclude_example"; // String | 
        String genres = "genres_example"; // String | Genre slugs (see `/v2/tags?type=genre`).
        String genresExclude = "genresExclude_example"; // String | 
        String genresMode = "genresMode_example"; // String | `any` (default) or `all`.
        String features = "features_example"; // String | Feature slugs.
        String featuresExclude = "featuresExclude_example"; // String | 
        String featuresMode = "featuresMode_example"; // String | `any` (default) or `all`.
        String themes = "themes_example"; // String | Theme slugs.
        String themesExclude = "themesExclude_example"; // String | 
        String themesMode = "themesMode_example"; // String | `any` (default) or `all`.
        String minecraftVersions = "minecraftVersions_example"; // String | Exact versions (see `/v2/minecraft-versions`), or version groups such as `1.20` with `mc_exact=0`.
        String minecraftVersionsExclude = "minecraftVersionsExclude_example"; // String | 
        String mcMode = "mcMode_example"; // String | `any` (default) or `all`.
        Boolean mcExact = true; // Boolean | Default true. False matches `minecraft_versions` as version groups.
        String environment = "environment_example"; // String | Where it installs: `client-only`, `server-only`, `client-and-server`, `either-side`, …
        String environmentExclude = "environmentExclude_example"; // String | 
        String platforms = "platforms_example"; // String | `curseforge`, `modrinth`.
        String platformsExclude = "platformsExclude_example"; // String | 
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | 0 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | 0 to 5.
        Integer minReviews = 56; // Integer | Minimum ratings (quick and written).
        Integer maxReviews = 56; // Integer | 
        Integer minDownloads = 56; // Integer | Compared against the download count rounded to 2 significant figures.
        Integer maxDownloads = 56; // Integer | Exclusive, against the rounded count.
        String packSize = "packSize_example"; // String | `small`, `medium`, `large`, `xlarge` (modpacks by mod count).
        Integer minModpackUsage = 56; // Integer | Minimum number of modpacks that include the project.
        String authors = "authors_example"; // String | Up to 10 author names or handles on either platform, case-insensitive.
        String authorsExclude = "authorsExclude_example"; // String | 
        String curseforgeAuthors = "curseforgeAuthors_example"; // String | Up to 10 CurseForge usernames (`authors[].curseforge_handle`), case-insensitive.
        String curseforgeAuthorsExclude = "curseforgeAuthorsExclude_example"; // String | 
        String modrinthAuthors = "modrinthAuthors_example"; // String | Up to 10 Modrinth usernames (`authors[].modrinth_handle`) or display names, case-insensitive.
        String modrinthAuthorsExclude = "modrinthAuthorsExclude_example"; // String | 
        String usesMods = "usesMods_example"; // String | Up to 10 ModDex mod IDs the project depends on.
        String usesModsExclude = "usesModsExclude_example"; // String | 
        String usesModsMode = "usesModsMode_example"; // String | `any` (default) or `all`.
        String licenses = "licenses_example"; // String | SPDX IDs such as `MIT`, case-insensitive.
        String licensesExclude = "licensesExclude_example"; // String | 
        Boolean openSource = true; // Boolean | True: every license is open source. False: anything else, including no license.
        String licenseCategories = "licenseCategories_example"; // String | `permissive`, `copyleft`, `public_domain`, `attribution`, `restrictive`, `other`, `none`.
        String licenseCategoriesExclude = "licenseCategoriesExclude_example"; // String | 
        Boolean hasSource = true; // Boolean | Only projects with a source code link.
        Boolean hasWiki = true; // Boolean | Only projects with a wiki link.
        String updatedSince = "updatedSince_example"; // String | Last updated at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone.
        String updatedBefore = "updatedBefore_example"; // String | Last updated before (exclusive).
        String sort = "sort_example"; // String | `bayesian_rating` (default), `relevance` (default with `q`; needs `q`), `average_rating`, `total_ratings`, `downloads_count`, `published_at`, `last_updated_at`, `dependencies_count`, `dependents_count`, `modpack_dependents_count`, `name`.
        String direction = "direction_example"; // String | `asc` or `desc`. Defaults to `asc` for `name`, `desc` otherwise; `relevance` ignores it.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ProjectListResponse result = apiInstance.v2ListAndSearchProjects(q, type, featured, loaders, loadersExclude, genres, genresExclude, genresMode, features, featuresExclude, featuresMode, themes, themesExclude, themesMode, minecraftVersions, minecraftVersionsExclude, mcMode, mcExact, environment, environmentExclude, platforms, platformsExclude, minRating, maxRating, minReviews, maxReviews, minDownloads, maxDownloads, packSize, minModpackUsage, authors, authorsExclude, curseforgeAuthors, curseforgeAuthorsExclude, modrinthAuthors, modrinthAuthorsExclude, usesMods, usesModsExclude, usesModsMode, licenses, licensesExclude, openSource, licenseCategories, licenseCategoriesExclude, hasSource, hasWiki, updatedSince, updatedBefore, sort, direction, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAndSearchProjects");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **q** | **String**| Full-text search, 3 to 200 characters. Sorts by &#x60;relevance&#x60; unless &#x60;sort&#x60; is given. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **featured** | **Boolean**| Only staff picks. | [optional] |
| **loaders** | **String**| Loader slugs (see &#x60;/v2/loaders&#x60;). With &#x60;minecraft_versions&#x60;, one file must match both. | [optional] |
| **loadersExclude** | **String**|  | [optional] |
| **genres** | **String**| Genre slugs (see &#x60;/v2/tags?type&#x3D;genre&#x60;). | [optional] |
| **genresExclude** | **String**|  | [optional] |
| **genresMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **features** | **String**| Feature slugs. | [optional] |
| **featuresExclude** | **String**|  | [optional] |
| **featuresMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **themes** | **String**| Theme slugs. | [optional] |
| **themesExclude** | **String**|  | [optional] |
| **themesMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **minecraftVersions** | **String**| Exact versions (see &#x60;/v2/minecraft-versions&#x60;), or version groups such as &#x60;1.20&#x60; with &#x60;mc_exact&#x3D;0&#x60;. | [optional] |
| **minecraftVersionsExclude** | **String**|  | [optional] |
| **mcMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **mcExact** | **Boolean**| Default true. False matches &#x60;minecraft_versions&#x60; as version groups. | [optional] |
| **environment** | **String**| Where it installs: &#x60;client-only&#x60;, &#x60;server-only&#x60;, &#x60;client-and-server&#x60;, &#x60;either-side&#x60;, … | [optional] |
| **environmentExclude** | **String**|  | [optional] |
| **platforms** | **String**| &#x60;curseforge&#x60;, &#x60;modrinth&#x60;. | [optional] |
| **platformsExclude** | **String**|  | [optional] |
| **minRating** | **BigDecimal**| 0 to 5. | [optional] |
| **maxRating** | **BigDecimal**| 0 to 5. | [optional] |
| **minReviews** | **Integer**| Minimum ratings (quick and written). | [optional] |
| **maxReviews** | **Integer**|  | [optional] |
| **minDownloads** | **Integer**| Compared against the download count rounded to 2 significant figures. | [optional] |
| **maxDownloads** | **Integer**| Exclusive, against the rounded count. | [optional] |
| **packSize** | **String**| &#x60;small&#x60;, &#x60;medium&#x60;, &#x60;large&#x60;, &#x60;xlarge&#x60; (modpacks by mod count). | [optional] |
| **minModpackUsage** | **Integer**| Minimum number of modpacks that include the project. | [optional] |
| **authors** | **String**| Up to 10 author names or handles on either platform, case-insensitive. | [optional] |
| **authorsExclude** | **String**|  | [optional] |
| **curseforgeAuthors** | **String**| Up to 10 CurseForge usernames (&#x60;authors[].curseforge_handle&#x60;), case-insensitive. | [optional] |
| **curseforgeAuthorsExclude** | **String**|  | [optional] |
| **modrinthAuthors** | **String**| Up to 10 Modrinth usernames (&#x60;authors[].modrinth_handle&#x60;) or display names, case-insensitive. | [optional] |
| **modrinthAuthorsExclude** | **String**|  | [optional] |
| **usesMods** | **String**| Up to 10 ModDex mod IDs the project depends on. | [optional] |
| **usesModsExclude** | **String**|  | [optional] |
| **usesModsMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **licenses** | **String**| SPDX IDs such as &#x60;MIT&#x60;, case-insensitive. | [optional] |
| **licensesExclude** | **String**|  | [optional] |
| **openSource** | **Boolean**| True: every license is open source. False: anything else, including no license. | [optional] |
| **licenseCategories** | **String**| &#x60;permissive&#x60;, &#x60;copyleft&#x60;, &#x60;public_domain&#x60;, &#x60;attribution&#x60;, &#x60;restrictive&#x60;, &#x60;other&#x60;, &#x60;none&#x60;. | [optional] |
| **licenseCategoriesExclude** | **String**|  | [optional] |
| **hasSource** | **Boolean**| Only projects with a source code link. | [optional] |
| **hasWiki** | **Boolean**| Only projects with a wiki link. | [optional] |
| **updatedSince** | **String**| Last updated at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. | [optional] |
| **updatedBefore** | **String**| Last updated before (exclusive). | [optional] |
| **sort** | **String**| &#x60;bayesian_rating&#x60; (default), &#x60;relevance&#x60; (default with &#x60;q&#x60;; needs &#x60;q&#x60;), &#x60;average_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;downloads_count&#x60;, &#x60;published_at&#x60;, &#x60;last_updated_at&#x60;, &#x60;dependencies_count&#x60;, &#x60;dependents_count&#x60;, &#x60;modpack_dependents_count&#x60;, &#x60;name&#x60;. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. Defaults to &#x60;asc&#x60; for &#x60;name&#x60;, &#x60;desc&#x60; otherwise; &#x60;relevance&#x60; ignores it. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**ProjectListResponse**](ProjectListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **422** | Unknown value |  -  |
| **503** | Search unavailable |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListAndSearchProjectsWithHttpInfo

> ApiResponse<ProjectListResponse> v2ListAndSearchProjects v2ListAndSearchProjectsWithHttpInfo(q, type, featured, loaders, loadersExclude, genres, genresExclude, genresMode, features, featuresExclude, featuresMode, themes, themesExclude, themesMode, minecraftVersions, minecraftVersionsExclude, mcMode, mcExact, environment, environmentExclude, platforms, platformsExclude, minRating, maxRating, minReviews, maxReviews, minDownloads, maxDownloads, packSize, minModpackUsage, authors, authorsExclude, curseforgeAuthors, curseforgeAuthorsExclude, modrinthAuthors, modrinthAuthorsExclude, usesMods, usesModsExclude, usesModsMode, licenses, licensesExclude, openSource, licenseCategories, licenseCategoriesExclude, hasSource, hasWiki, updatedSince, updatedBefore, sort, direction, perPage, page)

List and search projects.

The catalog, as a guest sees it on the website: listed projects only (no delisted projects and no merged loader-specific listings), with every filter and sort the catalog page has. &#x60;/v2/catalog/filters&#x60; lists every parameter and its valid values; an unknown parameter or value is a 422.  Most list filters have an &#x60;_exclude&#x60; twin (&#x60;genres_exclude&#x3D;&#x60;); &#x60;genres&#x60;, &#x60;features&#x60;, &#x60;themes&#x60;, &#x60;minecraft_versions&#x60; (&#x60;mc_mode&#x60;) and &#x60;uses_mods&#x60; take an any/all mode. Searches (&#x60;q&#x60;) and filtered requests count against a separate, lower rate limit; paging, sorting and &#x60;type&#x60; don&#39;t.  A search returns at most 1,000 matches and needs the search engine: while it is down, &#x60;q&#x60; gets a 503 and listing without &#x60;q&#x60; still works. Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.  A page can hold fewer than &#x60;per_page&#x60; projects while the search index catches up with a project that was just removed; &#x60;meta.total&#x60; still counts it until then.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String q = "q_example"; // String | Full-text search, 3 to 200 characters. Sorts by `relevance` unless `sort` is given.
        String type = "type_example"; // String | `mod` or `modpack`.
        Boolean featured = true; // Boolean | Only staff picks.
        String loaders = "loaders_example"; // String | Loader slugs (see `/v2/loaders`). With `minecraft_versions`, one file must match both.
        String loadersExclude = "loadersExclude_example"; // String | 
        String genres = "genres_example"; // String | Genre slugs (see `/v2/tags?type=genre`).
        String genresExclude = "genresExclude_example"; // String | 
        String genresMode = "genresMode_example"; // String | `any` (default) or `all`.
        String features = "features_example"; // String | Feature slugs.
        String featuresExclude = "featuresExclude_example"; // String | 
        String featuresMode = "featuresMode_example"; // String | `any` (default) or `all`.
        String themes = "themes_example"; // String | Theme slugs.
        String themesExclude = "themesExclude_example"; // String | 
        String themesMode = "themesMode_example"; // String | `any` (default) or `all`.
        String minecraftVersions = "minecraftVersions_example"; // String | Exact versions (see `/v2/minecraft-versions`), or version groups such as `1.20` with `mc_exact=0`.
        String minecraftVersionsExclude = "minecraftVersionsExclude_example"; // String | 
        String mcMode = "mcMode_example"; // String | `any` (default) or `all`.
        Boolean mcExact = true; // Boolean | Default true. False matches `minecraft_versions` as version groups.
        String environment = "environment_example"; // String | Where it installs: `client-only`, `server-only`, `client-and-server`, `either-side`, …
        String environmentExclude = "environmentExclude_example"; // String | 
        String platforms = "platforms_example"; // String | `curseforge`, `modrinth`.
        String platformsExclude = "platformsExclude_example"; // String | 
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | 0 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | 0 to 5.
        Integer minReviews = 56; // Integer | Minimum ratings (quick and written).
        Integer maxReviews = 56; // Integer | 
        Integer minDownloads = 56; // Integer | Compared against the download count rounded to 2 significant figures.
        Integer maxDownloads = 56; // Integer | Exclusive, against the rounded count.
        String packSize = "packSize_example"; // String | `small`, `medium`, `large`, `xlarge` (modpacks by mod count).
        Integer minModpackUsage = 56; // Integer | Minimum number of modpacks that include the project.
        String authors = "authors_example"; // String | Up to 10 author names or handles on either platform, case-insensitive.
        String authorsExclude = "authorsExclude_example"; // String | 
        String curseforgeAuthors = "curseforgeAuthors_example"; // String | Up to 10 CurseForge usernames (`authors[].curseforge_handle`), case-insensitive.
        String curseforgeAuthorsExclude = "curseforgeAuthorsExclude_example"; // String | 
        String modrinthAuthors = "modrinthAuthors_example"; // String | Up to 10 Modrinth usernames (`authors[].modrinth_handle`) or display names, case-insensitive.
        String modrinthAuthorsExclude = "modrinthAuthorsExclude_example"; // String | 
        String usesMods = "usesMods_example"; // String | Up to 10 ModDex mod IDs the project depends on.
        String usesModsExclude = "usesModsExclude_example"; // String | 
        String usesModsMode = "usesModsMode_example"; // String | `any` (default) or `all`.
        String licenses = "licenses_example"; // String | SPDX IDs such as `MIT`, case-insensitive.
        String licensesExclude = "licensesExclude_example"; // String | 
        Boolean openSource = true; // Boolean | True: every license is open source. False: anything else, including no license.
        String licenseCategories = "licenseCategories_example"; // String | `permissive`, `copyleft`, `public_domain`, `attribution`, `restrictive`, `other`, `none`.
        String licenseCategoriesExclude = "licenseCategoriesExclude_example"; // String | 
        Boolean hasSource = true; // Boolean | Only projects with a source code link.
        Boolean hasWiki = true; // Boolean | Only projects with a wiki link.
        String updatedSince = "updatedSince_example"; // String | Last updated at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone.
        String updatedBefore = "updatedBefore_example"; // String | Last updated before (exclusive).
        String sort = "sort_example"; // String | `bayesian_rating` (default), `relevance` (default with `q`; needs `q`), `average_rating`, `total_ratings`, `downloads_count`, `published_at`, `last_updated_at`, `dependencies_count`, `dependents_count`, `modpack_dependents_count`, `name`.
        String direction = "direction_example"; // String | `asc` or `desc`. Defaults to `asc` for `name`, `desc` otherwise; `relevance` ignores it.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<ProjectListResponse> response = apiInstance.v2ListAndSearchProjectsWithHttpInfo(q, type, featured, loaders, loadersExclude, genres, genresExclude, genresMode, features, featuresExclude, featuresMode, themes, themesExclude, themesMode, minecraftVersions, minecraftVersionsExclude, mcMode, mcExact, environment, environmentExclude, platforms, platformsExclude, minRating, maxRating, minReviews, maxReviews, minDownloads, maxDownloads, packSize, minModpackUsage, authors, authorsExclude, curseforgeAuthors, curseforgeAuthorsExclude, modrinthAuthors, modrinthAuthorsExclude, usesMods, usesModsExclude, usesModsMode, licenses, licensesExclude, openSource, licenseCategories, licenseCategoriesExclude, hasSource, hasWiki, updatedSince, updatedBefore, sort, direction, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListAndSearchProjects");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **q** | **String**| Full-text search, 3 to 200 characters. Sorts by &#x60;relevance&#x60; unless &#x60;sort&#x60; is given. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **featured** | **Boolean**| Only staff picks. | [optional] |
| **loaders** | **String**| Loader slugs (see &#x60;/v2/loaders&#x60;). With &#x60;minecraft_versions&#x60;, one file must match both. | [optional] |
| **loadersExclude** | **String**|  | [optional] |
| **genres** | **String**| Genre slugs (see &#x60;/v2/tags?type&#x3D;genre&#x60;). | [optional] |
| **genresExclude** | **String**|  | [optional] |
| **genresMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **features** | **String**| Feature slugs. | [optional] |
| **featuresExclude** | **String**|  | [optional] |
| **featuresMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **themes** | **String**| Theme slugs. | [optional] |
| **themesExclude** | **String**|  | [optional] |
| **themesMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **minecraftVersions** | **String**| Exact versions (see &#x60;/v2/minecraft-versions&#x60;), or version groups such as &#x60;1.20&#x60; with &#x60;mc_exact&#x3D;0&#x60;. | [optional] |
| **minecraftVersionsExclude** | **String**|  | [optional] |
| **mcMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **mcExact** | **Boolean**| Default true. False matches &#x60;minecraft_versions&#x60; as version groups. | [optional] |
| **environment** | **String**| Where it installs: &#x60;client-only&#x60;, &#x60;server-only&#x60;, &#x60;client-and-server&#x60;, &#x60;either-side&#x60;, … | [optional] |
| **environmentExclude** | **String**|  | [optional] |
| **platforms** | **String**| &#x60;curseforge&#x60;, &#x60;modrinth&#x60;. | [optional] |
| **platformsExclude** | **String**|  | [optional] |
| **minRating** | **BigDecimal**| 0 to 5. | [optional] |
| **maxRating** | **BigDecimal**| 0 to 5. | [optional] |
| **minReviews** | **Integer**| Minimum ratings (quick and written). | [optional] |
| **maxReviews** | **Integer**|  | [optional] |
| **minDownloads** | **Integer**| Compared against the download count rounded to 2 significant figures. | [optional] |
| **maxDownloads** | **Integer**| Exclusive, against the rounded count. | [optional] |
| **packSize** | **String**| &#x60;small&#x60;, &#x60;medium&#x60;, &#x60;large&#x60;, &#x60;xlarge&#x60; (modpacks by mod count). | [optional] |
| **minModpackUsage** | **Integer**| Minimum number of modpacks that include the project. | [optional] |
| **authors** | **String**| Up to 10 author names or handles on either platform, case-insensitive. | [optional] |
| **authorsExclude** | **String**|  | [optional] |
| **curseforgeAuthors** | **String**| Up to 10 CurseForge usernames (&#x60;authors[].curseforge_handle&#x60;), case-insensitive. | [optional] |
| **curseforgeAuthorsExclude** | **String**|  | [optional] |
| **modrinthAuthors** | **String**| Up to 10 Modrinth usernames (&#x60;authors[].modrinth_handle&#x60;) or display names, case-insensitive. | [optional] |
| **modrinthAuthorsExclude** | **String**|  | [optional] |
| **usesMods** | **String**| Up to 10 ModDex mod IDs the project depends on. | [optional] |
| **usesModsExclude** | **String**|  | [optional] |
| **usesModsMode** | **String**| &#x60;any&#x60; (default) or &#x60;all&#x60;. | [optional] |
| **licenses** | **String**| SPDX IDs such as &#x60;MIT&#x60;, case-insensitive. | [optional] |
| **licensesExclude** | **String**|  | [optional] |
| **openSource** | **Boolean**| True: every license is open source. False: anything else, including no license. | [optional] |
| **licenseCategories** | **String**| &#x60;permissive&#x60;, &#x60;copyleft&#x60;, &#x60;public_domain&#x60;, &#x60;attribution&#x60;, &#x60;restrictive&#x60;, &#x60;other&#x60;, &#x60;none&#x60;. | [optional] |
| **licenseCategoriesExclude** | **String**|  | [optional] |
| **hasSource** | **Boolean**| Only projects with a source code link. | [optional] |
| **hasWiki** | **Boolean**| Only projects with a wiki link. | [optional] |
| **updatedSince** | **String**| Last updated at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. | [optional] |
| **updatedBefore** | **String**| Last updated before (exclusive). | [optional] |
| **sort** | **String**| &#x60;bayesian_rating&#x60; (default), &#x60;relevance&#x60; (default with &#x60;q&#x60;; needs &#x60;q&#x60;), &#x60;average_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;downloads_count&#x60;, &#x60;published_at&#x60;, &#x60;last_updated_at&#x60;, &#x60;dependencies_count&#x60;, &#x60;dependents_count&#x60;, &#x60;modpack_dependents_count&#x60;, &#x60;name&#x60;. | [optional] |
| **direction** | **String**| &#x60;asc&#x60; or &#x60;desc&#x60;. Defaults to &#x60;asc&#x60; for &#x60;name&#x60;, &#x60;desc&#x60; otherwise; &#x60;relevance&#x60; ignores it. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**ProjectListResponse**](ProjectListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **422** | Unknown value |  -  |
| **503** | Search unavailable |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListMinecraftVersions

> MinecraftVersionListResponse v2ListMinecraftVersions(type)

List Minecraft versions.

Every version the catalog knows, newest first. Each &#x60;version&#x60; is a valid &#x60;minecraft_versions&#x60; filter value.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String type = "type_example"; // String | Only this release type, such as `release` or `snapshot`.
        try {
            MinecraftVersionListResponse result = apiInstance.v2ListMinecraftVersions(type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListMinecraftVersions");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **type** | **String**| Only this release type, such as &#x60;release&#x60; or &#x60;snapshot&#x60;. | [optional] |

### Return type

[**MinecraftVersionListResponse**](MinecraftVersionListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListMinecraftVersionsWithHttpInfo

> ApiResponse<MinecraftVersionListResponse> v2ListMinecraftVersions v2ListMinecraftVersionsWithHttpInfo(type)

List Minecraft versions.

Every version the catalog knows, newest first. Each &#x60;version&#x60; is a valid &#x60;minecraft_versions&#x60; filter value.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String type = "type_example"; // String | Only this release type, such as `release` or `snapshot`.
        try {
            ApiResponse<MinecraftVersionListResponse> response = apiInstance.v2ListMinecraftVersionsWithHttpInfo(type);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListMinecraftVersions");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **type** | **String**| Only this release type, such as &#x60;release&#x60; or &#x60;snapshot&#x60;. | [optional] |

### Return type

ApiResponse<[**MinecraftVersionListResponse**](MinecraftVersionListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListModLoaders

> LoaderListResponse v2ListModLoaders()

List mod loaders.



### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            LoaderListResponse result = apiInstance.v2ListModLoaders();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListModLoaders");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**LoaderListResponse**](LoaderListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListModLoadersWithHttpInfo

> ApiResponse<LoaderListResponse> v2ListModLoaders v2ListModLoadersWithHttpInfo()

List mod loaders.



### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            ApiResponse<LoaderListResponse> response = apiInstance.v2ListModLoadersWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListModLoaders");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**LoaderListResponse**](LoaderListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListPublicReviewIDs

> ReviewIdListResponse v2ListPublicReviewIDs()

List public review IDs.

The ID of every review the reviews feed would serve right now, ascending, unpaginated. If you store reviews, delete any that isn&#39;t listed. Refreshed every 5 minutes.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            ReviewIdListResponse result = apiInstance.v2ListPublicReviewIDs();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListPublicReviewIDs");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**ReviewIdListResponse**](ReviewIdListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | IDs |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListPublicReviewIDsWithHttpInfo

> ApiResponse<ReviewIdListResponse> v2ListPublicReviewIDs v2ListPublicReviewIDsWithHttpInfo()

List public review IDs.

The ID of every review the reviews feed would serve right now, ascending, unpaginated. If you store reviews, delete any that isn&#39;t listed. Refreshed every 5 minutes.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            ApiResponse<ReviewIdListResponse> response = apiInstance.v2ListPublicReviewIDsWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListPublicReviewIDs");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**ReviewIdListResponse**](ReviewIdListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | IDs |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListReviews

> ReviewListResponse v2ListReviews(projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page)

List reviews.

Every public review on ModDex, newest first: approved written reviews of projects that have a page. Add quick ratings (stars only) with &#x60;written_only&#x3D;0&#x60;. Takes the same filters as a project&#39;s review list, plus &#x60;project_ids&#x60;, &#x60;type&#x60; and &#x60;since&#x60;, for \&quot;latest reviews\&quot; widgets and authors watching their own projects. To post every new review as it appears, follow the reviews sync feed instead.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;. Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String projectIds = "projectIds_example"; // String | Up to 50 comma-separated ModDex project IDs. A merged listing's ID means its project's reviews.
        String type = "type_example"; // String | `mod` or `modpack`.
        String since = "since_example"; // String | Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. A review held for moderation keeps its writing date when it is approved, so to catch every newly public review, follow the reviews sync feed instead.
        Boolean writtenOnly = true; // Boolean | Default true. False adds quick ratings.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        String minecraftVersions = "minecraftVersions_example"; // String | Comma-separated versions the reviewer played; `1.20` matches every 1.20.x.
        String playStatuses = "playStatuses_example"; // String | Comma-separated: `playing`, `played`, `completed`, `on_hold`, `dropped`.
        Integer playtimeMin = 56; // Integer | Minimum hours played.
        String media = "media_example"; // String | `all` (default), `with_images` or `text_only`.
        Boolean verifiedOnly = true; // Boolean | Only reviews by the project's verified developers.
        Boolean hasDeveloperResponse = true; // Boolean | Only reviews the developer answered.
        String packVersion = "packVersion_example"; // String | Comma-separated pack versions, matched exactly.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ReviewListResponse result = apiInstance.v2ListReviews(projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectIds** | **String**| Up to 50 comma-separated ModDex project IDs. A merged listing&#39;s ID means its project&#39;s reviews. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **since** | **String**| Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. A review held for moderation keeps its writing date when it is approved, so to catch every newly public review, follow the reviews sync feed instead. | [optional] |
| **writtenOnly** | **Boolean**| Default true. False adds quick ratings. | [optional] |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **minRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **maxRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **minecraftVersions** | **String**| Comma-separated versions the reviewer played; &#x60;1.20&#x60; matches every 1.20.x. | [optional] |
| **playStatuses** | **String**| Comma-separated: &#x60;playing&#x60;, &#x60;played&#x60;, &#x60;completed&#x60;, &#x60;on_hold&#x60;, &#x60;dropped&#x60;. | [optional] |
| **playtimeMin** | **Integer**| Minimum hours played. | [optional] |
| **media** | **String**| &#x60;all&#x60; (default), &#x60;with_images&#x60; or &#x60;text_only&#x60;. | [optional] |
| **verifiedOnly** | **Boolean**| Only reviews by the project&#39;s verified developers. | [optional] |
| **hasDeveloperResponse** | **Boolean**| Only reviews the developer answered. | [optional] |
| **packVersion** | **String**| Comma-separated pack versions, matched exactly. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**ReviewListResponse**](ReviewListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListReviewsWithHttpInfo

> ApiResponse<ReviewListResponse> v2ListReviews v2ListReviewsWithHttpInfo(projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page)

List reviews.

Every public review on ModDex, newest first: approved written reviews of projects that have a page. Add quick ratings (stars only) with &#x60;written_only&#x3D;0&#x60;. Takes the same filters as a project&#39;s review list, plus &#x60;project_ids&#x60;, &#x60;type&#x60; and &#x60;since&#x60;, for \&quot;latest reviews\&quot; widgets and authors watching their own projects. To post every new review as it appears, follow the reviews sync feed instead.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;. Pages deeper than &#x60;page × per_page&#x60; &#x3D; 10,000 are a 422.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String projectIds = "projectIds_example"; // String | Up to 50 comma-separated ModDex project IDs. A merged listing's ID means its project's reviews.
        String type = "type_example"; // String | `mod` or `modpack`.
        String since = "since_example"; // String | Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. A review held for moderation keeps its writing date when it is approved, so to catch every newly public review, follow the reviews sync feed instead.
        Boolean writtenOnly = true; // Boolean | Default true. False adds quick ratings.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        BigDecimal minRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        BigDecimal maxRating = new BigDecimal(78); // BigDecimal | From 0.5 to 5.
        String minecraftVersions = "minecraftVersions_example"; // String | Comma-separated versions the reviewer played; `1.20` matches every 1.20.x.
        String playStatuses = "playStatuses_example"; // String | Comma-separated: `playing`, `played`, `completed`, `on_hold`, `dropped`.
        Integer playtimeMin = 56; // Integer | Minimum hours played.
        String media = "media_example"; // String | `all` (default), `with_images` or `text_only`.
        Boolean verifiedOnly = true; // Boolean | Only reviews by the project's verified developers.
        Boolean hasDeveloperResponse = true; // Boolean | Only reviews the developer answered.
        String packVersion = "packVersion_example"; // String | Comma-separated pack versions, matched exactly.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<ReviewListResponse> response = apiInstance.v2ListReviewsWithHttpInfo(projectIds, type, since, writtenOnly, sort, minRating, maxRating, minecraftVersions, playStatuses, playtimeMin, media, verifiedOnly, hasDeveloperResponse, packVersion, unmasked, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectIds** | **String**| Up to 50 comma-separated ModDex project IDs. A merged listing&#39;s ID means its project&#39;s reviews. | [optional] |
| **type** | **String**| &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **since** | **String**| Written at or after: an ISO 8601 date (midnight UTC) or a date-time with a time zone. A review held for moderation keeps its writing date when it is approved, so to catch every newly public review, follow the reviews sync feed instead. | [optional] |
| **writtenOnly** | **Boolean**| Default true. False adds quick ratings. | [optional] |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **minRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **maxRating** | **BigDecimal**| From 0.5 to 5. | [optional] |
| **minecraftVersions** | **String**| Comma-separated versions the reviewer played; &#x60;1.20&#x60; matches every 1.20.x. | [optional] |
| **playStatuses** | **String**| Comma-separated: &#x60;playing&#x60;, &#x60;played&#x60;, &#x60;completed&#x60;, &#x60;on_hold&#x60;, &#x60;dropped&#x60;. | [optional] |
| **playtimeMin** | **Integer**| Minimum hours played. | [optional] |
| **media** | **String**| &#x60;all&#x60; (default), &#x60;with_images&#x60; or &#x60;text_only&#x60;. | [optional] |
| **verifiedOnly** | **Boolean**| Only reviews by the project&#39;s verified developers. | [optional] |
| **hasDeveloperResponse** | **Boolean**| Only reviews the developer answered. | [optional] |
| **packVersion** | **String**| Comma-separated pack versions, matched exactly. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**ReviewListResponse**](ReviewListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListSimilarProjects

> SimilarProjectListResponse v2ListSimilarProjects(projectId, perPage, page)

List similar projects.

The project&#39;s Similar tab: up to 100 listed projects of the same type, most similar first, from a list ModDex computes ahead of time.  A newly added project has no list yet: the response is &#x60;computed: false&#x60; with an empty &#x60;data&#x60; and a &#x60;Retry-After&#x60; (seconds). ModDex computes new projects every 15 minutes. Delisted projects aren&#39;t computed. They return &#x60;computed: true&#x60;, &#x60;computed_at: null&#x60; and no &#x60;Retry-After&#x60;, since there&#39;s nothing to wait for.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        Integer perPage = 56; // Integer | 1 to 50. Default 12.
        Integer page = 56; // Integer | Default 1.
        try {
            SimilarProjectListResponse result = apiInstance.v2ListSimilarProjects(projectId, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListSimilarProjects");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **perPage** | **Integer**| 1 to 50. Default 12. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**SimilarProjectListResponse**](SimilarProjectListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Computed; Not computed yet |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListSimilarProjectsWithHttpInfo

> ApiResponse<SimilarProjectListResponse> v2ListSimilarProjects v2ListSimilarProjectsWithHttpInfo(projectId, perPage, page)

List similar projects.

The project&#39;s Similar tab: up to 100 listed projects of the same type, most similar first, from a list ModDex computes ahead of time.  A newly added project has no list yet: the response is &#x60;computed: false&#x60; with an empty &#x60;data&#x60; and a &#x60;Retry-After&#x60; (seconds). ModDex computes new projects every 15 minutes. Delisted projects aren&#39;t computed. They return &#x60;computed: true&#x60;, &#x60;computed_at: null&#x60; and no &#x60;Retry-After&#x60;, since there&#39;s nothing to wait for.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer projectId = 56; // Integer | The ModDex project ID.
        Integer perPage = 56; // Integer | 1 to 50. Default 12.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<SimilarProjectListResponse> response = apiInstance.v2ListSimilarProjectsWithHttpInfo(projectId, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListSimilarProjects");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **projectId** | **Integer**| The ModDex project ID. | |
| **perPage** | **Integer**| 1 to 50. Default 12. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**SimilarProjectListResponse**](SimilarProjectListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Computed; Not computed yet |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListTags

> TagListResponse v2ListTags(type)

List tags.

Genres, features, themes and environments: every value the matching &#x60;/v2/projects&#x60; filter takes. Not paginated.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String type = "type_example"; // String | `genre`, `feature`, `theme` or `environment`.
        try {
            TagListResponse result = apiInstance.v2ListTags(type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListTags");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **type** | **String**| &#x60;genre&#x60;, &#x60;feature&#x60;, &#x60;theme&#x60; or &#x60;environment&#x60;. | [optional] |

### Return type

[**TagListResponse**](TagListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListTagsWithHttpInfo

> ApiResponse<TagListResponse> v2ListTags v2ListTagsWithHttpInfo(type)

List tags.

Genres, features, themes and environments: every value the matching &#x60;/v2/projects&#x60; filter takes. Not paginated.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String type = "type_example"; // String | `genre`, `feature`, `theme` or `environment`.
        try {
            ApiResponse<TagListResponse> response = apiInstance.v2ListTagsWithHttpInfo(type);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListTags");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **type** | **String**| &#x60;genre&#x60;, &#x60;feature&#x60;, &#x60;theme&#x60; or &#x60;environment&#x60;. | [optional] |

### Return type

ApiResponse<[**TagListResponse**](TagListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ListTheCatalogFilters

> CatalogFiltersResponse v2ListTheCatalogFilters()

List the catalog filters.

Every &#x60;/v2/projects&#x60; parameter, with:  - its type - whether it takes a comma-separated list, and how many values - its &#x60;_exclude&#x60; and any/all &#x60;mode&#x60; companions - for small vocabularies, every valid value as &#x60;{slug, name}&#x60;  Also every sort with its default direction, and the paging limits. Minecraft versions are listed by &#x60;/v2/minecraft-versions&#x60;; &#x60;minecraft_version_groups&#x60; are the values &#x60;mc_exact&#x3D;0&#x60; takes.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            CatalogFiltersResponse result = apiInstance.v2ListTheCatalogFilters();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListTheCatalogFilters");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**CatalogFiltersResponse**](CatalogFiltersResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ListTheCatalogFiltersWithHttpInfo

> ApiResponse<CatalogFiltersResponse> v2ListTheCatalogFilters v2ListTheCatalogFiltersWithHttpInfo()

List the catalog filters.

Every &#x60;/v2/projects&#x60; parameter, with:  - its type - whether it takes a comma-separated list, and how many values - its &#x60;_exclude&#x60; and any/all &#x60;mode&#x60; companions - for small vocabularies, every valid value as &#x60;{slug, name}&#x60;  Also every sort with its default direction, and the paging limits. Minecraft versions are listed by &#x60;/v2/minecraft-versions&#x60;; &#x60;minecraft_version_groups&#x60; are the values &#x60;mc_exact&#x3D;0&#x60; takes.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        try {
            ApiResponse<CatalogFiltersResponse> response = apiInstance.v2ListTheCatalogFiltersWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ListTheCatalogFilters");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**CatalogFiltersResponse**](CatalogFiltersResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2LookUpAFile

> FileLookupResponse v2LookUpAFile(sha1, curseforgeFileId)

Look up a file.

Map a file (from a mods folder or a crash log) to its ModDex project. Modrinth files are found by SHA1, CurseForge files by file ID. Files aren&#39;t indexed by CurseForge fingerprint, so a CurseForge jar can&#39;t be found by its content.  Pass exactly one of &#x60;sha1&#x60; or &#x60;curseforge_file_id&#x60;. A Modrinth file returns its version&#39;s row: the version&#39;s primary file at the top level and the rest in &#x60;secondary_files&#x60;. &#x60;secondary&#x60; is true when the SHA1 you sent is one of those secondary files.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String sha1 = "sha1_example"; // String | A Modrinth file's SHA1 (40 hex characters, any case).
        Integer curseforgeFileId = 56; // Integer | A CurseForge file ID.
        try {
            FileLookupResponse result = apiInstance.v2LookUpAFile(sha1, curseforgeFileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpAFile");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sha1** | **String**| A Modrinth file&#39;s SHA1 (40 hex characters, any case). | [optional] |
| **curseforgeFileId** | **Integer**| A CurseForge file ID. | [optional] |

### Return type

[**FileLookupResponse**](FileLookupResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2LookUpAFileWithHttpInfo

> ApiResponse<FileLookupResponse> v2LookUpAFile v2LookUpAFileWithHttpInfo(sha1, curseforgeFileId)

Look up a file.

Map a file (from a mods folder or a crash log) to its ModDex project. Modrinth files are found by SHA1, CurseForge files by file ID. Files aren&#39;t indexed by CurseForge fingerprint, so a CurseForge jar can&#39;t be found by its content.  Pass exactly one of &#x60;sha1&#x60; or &#x60;curseforge_file_id&#x60;. A Modrinth file returns its version&#39;s row: the version&#39;s primary file at the top level and the rest in &#x60;secondary_files&#x60;. &#x60;secondary&#x60; is true when the SHA1 you sent is one of those secondary files.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String sha1 = "sha1_example"; // String | A Modrinth file's SHA1 (40 hex characters, any case).
        Integer curseforgeFileId = 56; // Integer | A CurseForge file ID.
        try {
            ApiResponse<FileLookupResponse> response = apiInstance.v2LookUpAFileWithHttpInfo(sha1, curseforgeFileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpAFile");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sha1** | **String**| A Modrinth file&#39;s SHA1 (40 hex characters, any case). | [optional] |
| **curseforgeFileId** | **Integer**| A CurseForge file ID. | [optional] |

### Return type

ApiResponse<[**FileLookupResponse**](FileLookupResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2LookUpAUserByUsername

> UserResponse v2LookUpAUserByUsername(username)

Look up a user by username.

The username from a profile link (&#x60;https://moddex.gg/user/{username}&#x60;), matched exactly. Returns the same body as Show a user. Members can change their username, so keep the &#x60;id&#x60; it returns.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String username = "username_example"; // String | The username, case-sensitive.
        try {
            UserResponse result = apiInstance.v2LookUpAUserByUsername(username);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpAUserByUsername");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **username** | **String**| The username, case-sensitive. | |

### Return type

[**UserResponse**](UserResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No such public user |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2LookUpAUserByUsernameWithHttpInfo

> ApiResponse<UserResponse> v2LookUpAUserByUsername v2LookUpAUserByUsernameWithHttpInfo(username)

Look up a user by username.

The username from a profile link (&#x60;https://moddex.gg/user/{username}&#x60;), matched exactly. Returns the same body as Show a user. Members can change their username, so keep the &#x60;id&#x60; it returns.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String username = "username_example"; // String | The username, case-sensitive.
        try {
            ApiResponse<UserResponse> response = apiInstance.v2LookUpAUserByUsernameWithHttpInfo(username);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpAUserByUsername");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **username** | **String**| The username, case-sensitive. | |

### Return type

ApiResponse<[**UserResponse**](UserResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No such public user |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2LookUpByExplicitKeysOrALink

> ExplicitLookupResponse v2LookUpByExplicitKeysOrALink(moddexId, moddexSlug, curseforgeId, curseforgeSlug, modrinthId, modrinthSlug, url, type, include)

Look up by explicit keys or a link.

Pass any combination of the six keys and &#x60;url&#x60;. Each is resolved on its own, then:  - every hit is the same project: 200, with &#x60;matched&#x60; reporting each parameter - only some keys hit: still 200, since ModDex may not have linked the two platforms - hits on different projects: 409 &#x60;conflict&#x60;, with &#x60;matches&#x60; giving the ModDex project ID each   parameter matched - no hits: 404  &#x60;url&#x60; accepts &#x60;modrinth.com/{mod|modpack|plugin|datapack}/{id or slug}&#x60;, &#x60;curseforge.com/minecraft/{mc-mods|modpacks}/{slug}&#x60;, &#x60;curseforge.com/projects/{id}&#x60; and ModDex &#x60;/{mod|modpack}/{slug}&#x60; links, with or without the scheme, &#x60;www.&#x60;, a trailing slash, query string or fragment. A CurseForge or Modrinth sub-page (&#x60;/files&#x60;, &#x60;/files/{id}&#x60;, &#x60;/versions&#x60;, &#x60;/version/{v}&#x60;, &#x60;/gallery&#x60;) resolves to its project, so the current tab&#39;s URL can be passed as it is. The link&#39;s type wins over &#x60;type&#x60;: a modpack link means a modpack, and any other a mod (Modrinth lists a mod under &#x60;/plugin/&#x60; or &#x60;/datapack/&#x60; when those are its only loaders). A &#x60;curseforge.com/projects/{id or slug}&#x60; link has no type, so &#x60;type&#x60; applies to it. A Modrinth shader or resource-pack link is a 404 with a &#x60;hint&#x60;: ModDex lists neither. ModDex doesn&#39;t fetch the link.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer moddexId = 56; // Integer | ModDex project ID.
        String moddexSlug = "moddexSlug_example"; // String | ModDex slug; old slugs resolve too.
        Integer curseforgeId = 56; // Integer | CurseForge project ID.
        String curseforgeSlug = "curseforgeSlug_example"; // String | CurseForge slug.
        String modrinthId = "modrinthId_example"; // String | Modrinth project ID (8 characters, case-sensitive).
        String modrinthSlug = "modrinthSlug_example"; // String | Modrinth slug.
        String url = "url_example"; // String | A ModDex, CurseForge or Modrinth project link, URL-encoded.
        String type = "type_example"; // String | Restrict to `mod` or `modpack`.
        String include = "include_example"; // String | Comma-separated blocks to add, as on \"Show a project\".
        try {
            ExplicitLookupResponse result = apiInstance.v2LookUpByExplicitKeysOrALink(moddexId, moddexSlug, curseforgeId, curseforgeSlug, modrinthId, modrinthSlug, url, type, include);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpByExplicitKeysOrALink");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **moddexId** | **Integer**| ModDex project ID. | [optional] |
| **moddexSlug** | **String**| ModDex slug; old slugs resolve too. | [optional] |
| **curseforgeId** | **Integer**| CurseForge project ID. | [optional] |
| **curseforgeSlug** | **String**| CurseForge slug. | [optional] |
| **modrinthId** | **String**| Modrinth project ID (8 characters, case-sensitive). | [optional] |
| **modrinthSlug** | **String**| Modrinth slug. | [optional] |
| **url** | **String**| A ModDex, CurseForge or Modrinth project link, URL-encoded. | [optional] |
| **type** | **String**| Restrict to &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **include** | **String**| Comma-separated blocks to add, as on \&quot;Show a project\&quot;. | [optional] |

### Return type

[**ExplicitLookupResponse**](ExplicitLookupResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **409** | Different projects |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2LookUpByExplicitKeysOrALinkWithHttpInfo

> ApiResponse<ExplicitLookupResponse> v2LookUpByExplicitKeysOrALink v2LookUpByExplicitKeysOrALinkWithHttpInfo(moddexId, moddexSlug, curseforgeId, curseforgeSlug, modrinthId, modrinthSlug, url, type, include)

Look up by explicit keys or a link.

Pass any combination of the six keys and &#x60;url&#x60;. Each is resolved on its own, then:  - every hit is the same project: 200, with &#x60;matched&#x60; reporting each parameter - only some keys hit: still 200, since ModDex may not have linked the two platforms - hits on different projects: 409 &#x60;conflict&#x60;, with &#x60;matches&#x60; giving the ModDex project ID each   parameter matched - no hits: 404  &#x60;url&#x60; accepts &#x60;modrinth.com/{mod|modpack|plugin|datapack}/{id or slug}&#x60;, &#x60;curseforge.com/minecraft/{mc-mods|modpacks}/{slug}&#x60;, &#x60;curseforge.com/projects/{id}&#x60; and ModDex &#x60;/{mod|modpack}/{slug}&#x60; links, with or without the scheme, &#x60;www.&#x60;, a trailing slash, query string or fragment. A CurseForge or Modrinth sub-page (&#x60;/files&#x60;, &#x60;/files/{id}&#x60;, &#x60;/versions&#x60;, &#x60;/version/{v}&#x60;, &#x60;/gallery&#x60;) resolves to its project, so the current tab&#39;s URL can be passed as it is. The link&#39;s type wins over &#x60;type&#x60;: a modpack link means a modpack, and any other a mod (Modrinth lists a mod under &#x60;/plugin/&#x60; or &#x60;/datapack/&#x60; when those are its only loaders). A &#x60;curseforge.com/projects/{id or slug}&#x60; link has no type, so &#x60;type&#x60; applies to it. A Modrinth shader or resource-pack link is a 404 with a &#x60;hint&#x60;: ModDex lists neither. ModDex doesn&#39;t fetch the link.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer moddexId = 56; // Integer | ModDex project ID.
        String moddexSlug = "moddexSlug_example"; // String | ModDex slug; old slugs resolve too.
        Integer curseforgeId = 56; // Integer | CurseForge project ID.
        String curseforgeSlug = "curseforgeSlug_example"; // String | CurseForge slug.
        String modrinthId = "modrinthId_example"; // String | Modrinth project ID (8 characters, case-sensitive).
        String modrinthSlug = "modrinthSlug_example"; // String | Modrinth slug.
        String url = "url_example"; // String | A ModDex, CurseForge or Modrinth project link, URL-encoded.
        String type = "type_example"; // String | Restrict to `mod` or `modpack`.
        String include = "include_example"; // String | Comma-separated blocks to add, as on \"Show a project\".
        try {
            ApiResponse<ExplicitLookupResponse> response = apiInstance.v2LookUpByExplicitKeysOrALinkWithHttpInfo(moddexId, moddexSlug, curseforgeId, curseforgeSlug, modrinthId, modrinthSlug, url, type, include);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpByExplicitKeysOrALink");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **moddexId** | **Integer**| ModDex project ID. | [optional] |
| **moddexSlug** | **String**| ModDex slug; old slugs resolve too. | [optional] |
| **curseforgeId** | **Integer**| CurseForge project ID. | [optional] |
| **curseforgeSlug** | **String**| CurseForge slug. | [optional] |
| **modrinthId** | **String**| Modrinth project ID (8 characters, case-sensitive). | [optional] |
| **modrinthSlug** | **String**| Modrinth slug. | [optional] |
| **url** | **String**| A ModDex, CurseForge or Modrinth project link, URL-encoded. | [optional] |
| **type** | **String**| Restrict to &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **include** | **String**| Comma-separated blocks to add, as on \&quot;Show a project\&quot;. | [optional] |

### Return type

ApiResponse<[**ExplicitLookupResponse**](ExplicitLookupResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **409** | Different projects |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2LookUpByPlatformAndValue

> LookupResponse v2LookUpByPlatformAndValue(platform, value, type, include)

Look up by platform and value.

The value is auto-detected: on &#x60;moddex&#x60; and &#x60;curseforge&#x60; an all-digit value is tried as an ID first, then as a slug; on &#x60;modrinth&#x60; an 8-character value is tried as a project ID (exact, case-sensitive) first, then as a slug. An ID hit beats a slug hit. CurseForge and Modrinth slugs are matched case-insensitively; a ModDex slug is matched exactly first (some have a case-sensitive suffix), then lowercased.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String platform = "platform_example"; // String | One of `moddex`, `curseforge`, `modrinth`.
        String value = "value_example"; // String | A project ID or slug on that platform, at most 255 characters.
        String type = "type_example"; // String | Restrict to `mod` or `modpack`. Needed when a slug is shared by a mod and a modpack.
        String include = "include_example"; // String | Comma-separated blocks to add, as on \"Show a project\".
        try {
            LookupResponse result = apiInstance.v2LookUpByPlatformAndValue(platform, value, type, include);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpByPlatformAndValue");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **platform** | **String**| One of &#x60;moddex&#x60;, &#x60;curseforge&#x60;, &#x60;modrinth&#x60;. | |
| **value** | **String**| A project ID or slug on that platform, at most 255 characters. | |
| **type** | **String**| Restrict to &#x60;mod&#x60; or &#x60;modpack&#x60;. Needed when a slug is shared by a mod and a modpack. | [optional] |
| **include** | **String**| Comma-separated blocks to add, as on \&quot;Show a project\&quot;. | [optional] |

### Return type

[**LookupResponse**](LookupResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **422** | Shared by a mod and a modpack |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2LookUpByPlatformAndValueWithHttpInfo

> ApiResponse<LookupResponse> v2LookUpByPlatformAndValue v2LookUpByPlatformAndValueWithHttpInfo(platform, value, type, include)

Look up by platform and value.

The value is auto-detected: on &#x60;moddex&#x60; and &#x60;curseforge&#x60; an all-digit value is tried as an ID first, then as a slug; on &#x60;modrinth&#x60; an 8-character value is tried as a project ID (exact, case-sensitive) first, then as a slug. An ID hit beats a slug hit. CurseForge and Modrinth slugs are matched case-insensitively; a ModDex slug is matched exactly first (some have a case-sensitive suffix), then lowercased.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String platform = "platform_example"; // String | One of `moddex`, `curseforge`, `modrinth`.
        String value = "value_example"; // String | A project ID or slug on that platform, at most 255 characters.
        String type = "type_example"; // String | Restrict to `mod` or `modpack`. Needed when a slug is shared by a mod and a modpack.
        String include = "include_example"; // String | Comma-separated blocks to add, as on \"Show a project\".
        try {
            ApiResponse<LookupResponse> response = apiInstance.v2LookUpByPlatformAndValueWithHttpInfo(platform, value, type, include);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpByPlatformAndValue");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **platform** | **String**| One of &#x60;moddex&#x60;, &#x60;curseforge&#x60;, &#x60;modrinth&#x60;. | |
| **value** | **String**| A project ID or slug on that platform, at most 255 characters. | |
| **type** | **String**| Restrict to &#x60;mod&#x60; or &#x60;modpack&#x60;. Needed when a slug is shared by a mod and a modpack. | [optional] |
| **include** | **String**| Comma-separated blocks to add, as on \&quot;Show a project\&quot;. | [optional] |

### Return type

ApiResponse<[**LookupResponse**](LookupResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **422** | Shared by a mod and a modpack |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2LookUpByPlatformAndValueWithTheProjectsReviews

> LookupReviewListResponse v2LookUpByPlatformAndValueWithTheProjectsReviews(platform, value, type, sort, unmasked, perPage, page)

Look up by platform and value, with the project&#39;s reviews.

The project&#39;s review list (same parameters and response as &#x60;/v2/projects/{id}/reviews&#x60;), with the project in &#x60;meta.project&#x60; (summary shape) and the match in &#x60;meta.matched&#x60; (as on the path lookup). One request gives a browser extension the rating, the links and the reviews.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String platform = "platform_example"; // String | One of `moddex`, `curseforge`, `modrinth`.
        String value = "value_example"; // String | A project ID or slug on that platform.
        String type = "type_example"; // String | Restrict to `mod` or `modpack`.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            LookupReviewListResponse result = apiInstance.v2LookUpByPlatformAndValueWithTheProjectsReviews(platform, value, type, sort, unmasked, perPage, page);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpByPlatformAndValueWithTheProjectsReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **platform** | **String**| One of &#x60;moddex&#x60;, &#x60;curseforge&#x60;, &#x60;modrinth&#x60;. | |
| **value** | **String**| A project ID or slug on that platform. | |
| **type** | **String**| Restrict to &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

[**LookupReviewListResponse**](LookupReviewListResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2LookUpByPlatformAndValueWithTheProjectsReviewsWithHttpInfo

> ApiResponse<LookupReviewListResponse> v2LookUpByPlatformAndValueWithTheProjectsReviews v2LookUpByPlatformAndValueWithTheProjectsReviewsWithHttpInfo(platform, value, type, sort, unmasked, perPage, page)

Look up by platform and value, with the project&#39;s reviews.

The project&#39;s review list (same parameters and response as &#x60;/v2/projects/{id}/reviews&#x60;), with the project in &#x60;meta.project&#x60; (summary shape) and the match in &#x60;meta.matched&#x60; (as on the path lookup). One request gives a browser extension the rating, the links and the reviews.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String platform = "platform_example"; // String | One of `moddex`, `curseforge`, `modrinth`.
        String value = "value_example"; // String | A project ID or slug on that platform.
        String type = "type_example"; // String | Restrict to `mod` or `modpack`.
        String sort = "sort_example"; // String | `newest` (default), `oldest`, `rating` or `helpful`. `helpful` ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        Integer perPage = 56; // Integer | 1 to 50. Default 20.
        Integer page = 56; // Integer | Default 1.
        try {
            ApiResponse<LookupReviewListResponse> response = apiInstance.v2LookUpByPlatformAndValueWithTheProjectsReviewsWithHttpInfo(platform, value, type, sort, unmasked, perPage, page);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2LookUpByPlatformAndValueWithTheProjectsReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **platform** | **String**| One of &#x60;moddex&#x60;, &#x60;curseforge&#x60;, &#x60;modrinth&#x60;. | |
| **value** | **String**| A project ID or slug on that platform. | |
| **type** | **String**| Restrict to &#x60;mod&#x60; or &#x60;modpack&#x60;. | [optional] |
| **sort** | **String**| &#x60;newest&#x60; (default), &#x60;oldest&#x60;, &#x60;rating&#x60; or &#x60;helpful&#x60;. &#x60;helpful&#x60; ranks by helpful vs unhelpful votes, and a review loses weight once the project releases updates after it. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 20. | [optional] |
| **page** | **Integer**| Default 1. | [optional] |

### Return type

ApiResponse<[**LookupReviewListResponse**](LookupReviewListResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No match |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ShowAProject

> ProjectResponse v2ShowAProject(id, include)

Show a project.

The full project. Heavy blocks are left out unless you ask for them with &#x60;include&#x60;:  - &#x60;description&#x60;: the CurseForge and Modrinth descriptions - &#x60;ratings&#x60;: rating histograms and rank - &#x60;counts&#x60;: followers, stacks and library entries - &#x60;completion&#x60;: average hours to complete a modpack  Only fields named &#x60;*_html&#x60; are HTML; escape everything else (see [Output safety](#output-safety)).

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer id = 56; // Integer | The ModDex project ID.
        String include = "include_example"; // String | Comma-separated blocks to add: `description`, `ratings`, `counts`, `completion`.
        try {
            ProjectResponse result = apiInstance.v2ShowAProject(id, include);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ShowAProject");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Integer**| The ModDex project ID. | |
| **include** | **String**| Comma-separated blocks to add: &#x60;description&#x60;, &#x60;ratings&#x60;, &#x60;counts&#x60;, &#x60;completion&#x60;. | [optional] |

### Return type

[**ProjectResponse**](ProjectResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **301** | Merged listing |  * Location - Where the project now lives. The query string is kept. <br>  |
| **404** | No such project |  -  |
| **422** | Unknown include |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ShowAProjectWithHttpInfo

> ApiResponse<ProjectResponse> v2ShowAProject v2ShowAProjectWithHttpInfo(id, include)

Show a project.

The full project. Heavy blocks are left out unless you ask for them with &#x60;include&#x60;:  - &#x60;description&#x60;: the CurseForge and Modrinth descriptions - &#x60;ratings&#x60;: rating histograms and rank - &#x60;counts&#x60;: followers, stacks and library entries - &#x60;completion&#x60;: average hours to complete a modpack  Only fields named &#x60;*_html&#x60; are HTML; escape everything else (see [Output safety](#output-safety)).

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer id = 56; // Integer | The ModDex project ID.
        String include = "include_example"; // String | Comma-separated blocks to add: `description`, `ratings`, `counts`, `completion`.
        try {
            ApiResponse<ProjectResponse> response = apiInstance.v2ShowAProjectWithHttpInfo(id, include);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ShowAProject");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Integer**| The ModDex project ID. | |
| **include** | **String**| Comma-separated blocks to add: &#x60;description&#x60;, &#x60;ratings&#x60;, &#x60;counts&#x60;, &#x60;completion&#x60;. | [optional] |

### Return type

ApiResponse<[**ProjectResponse**](ProjectResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **301** | Merged listing |  * Location - Where the project now lives. The query string is kept. <br>  |
| **404** | No such project |  -  |
| **422** | Unknown include |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ShowAReview

> ReviewResponse v2ShowAReview(id, unmasked)

Show a review.

One approved review, written or a quick rating (stars only). Pending, rejected and deleted reviews, and reviews of a project that no longer has a page, are 404.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer id = 56; // Integer | The review ID.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        try {
            ReviewResponse result = apiInstance.v2ShowAReview(id, unmasked);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ShowAReview");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Integer**| The review ID. | |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |

### Return type

[**ReviewResponse**](ReviewResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | Not public |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ShowAReviewWithHttpInfo

> ApiResponse<ReviewResponse> v2ShowAReview v2ShowAReviewWithHttpInfo(id, unmasked)

Show a review.

One approved review, written or a quick rating (stars only). Pending, rejected and deleted reviews, and reviews of a project that no longer has a page, are 404.  Text is profanity-masked unless &#x60;unmasked&#x3D;1&#x60;.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer id = 56; // Integer | The review ID.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        try {
            ApiResponse<ReviewResponse> response = apiInstance.v2ShowAReviewWithHttpInfo(id, unmasked);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ShowAReview");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Integer**| The review ID. | |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |

### Return type

ApiResponse<[**ReviewResponse**](ReviewResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | Not public |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2ShowAUser

> UserResponse v2ShowAUser(id)

Show a user.

A public profile: the same fields as a review&#39;s &#x60;author&#x60;, plus the bio, the social links and counts of the member&#39;s public reviews. &#x60;bio&#x60; and every social link&#39;s &#x60;text&#x60; are plain text.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer id = 56; // Integer | The user ID, as in a review's `author.id`.
        try {
            UserResponse result = apiInstance.v2ShowAUser(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ShowAUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Integer**| The user ID, as in a review&#39;s &#x60;author.id&#x60;. | |

### Return type

[**UserResponse**](UserResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No such public user |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2ShowAUserWithHttpInfo

> ApiResponse<UserResponse> v2ShowAUser v2ShowAUserWithHttpInfo(id)

Show a user.

A public profile: the same fields as a review&#39;s &#x60;author&#x60;, plus the bio, the social links and counts of the member&#39;s public reviews. &#x60;bio&#x60; and every social link&#39;s &#x60;text&#x60; are plain text.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        Integer id = 56; // Integer | The user ID, as in a review's `author.id`.
        try {
            ApiResponse<UserResponse> response = apiInstance.v2ShowAUserWithHttpInfo(id);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2ShowAUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Integer**| The user ID, as in a review&#39;s &#x60;author.id&#x60;. | |

### Return type

ApiResponse<[**UserResponse**](UserResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Found |  -  |
| **404** | No such public user |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2SyncProjects

> ProjectSyncResponse v2SyncProjects(since, cursor, perPage)

Sync projects.

Every project change in order. Each row is one of:  - a project that still has a page on ModDex, in the list shape (as in \&quot;List and search   projects\&quot;), including delisted projects (&#x60;available: false&#x60;) - a tombstone, &#x60;{id, removed: true, reason}&#x60;, for a project that no longer resolves. &#x60;reason&#x60; is   &#x60;deleted&#x60;, or &#x60;merged&#x60; with &#x60;canonical_id&#x60;, the project the listing now belongs to (which has   its own row in the feed)  If you store projects, delete a tombstoned one and its reviews.  Tag, loader and Minecraft version changes bump a project back into the feed. Rating, download and other counts change often, so expect popular projects to come round regularly.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String since = "since_example"; // String | Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change.
        String cursor = "cursor_example"; // String | `meta.next_cursor` from the previous page.
        Integer perPage = 56; // Integer | 1 to 100. Default 100.
        try {
            ProjectSyncResponse result = apiInstance.v2SyncProjects(since, cursor, perPage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2SyncProjects");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **since** | **String**| Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change. | [optional] |
| **cursor** | **String**| &#x60;meta.next_cursor&#x60; from the previous page. | [optional] |
| **perPage** | **Integer**| 1 to 100. Default 100. | [optional] |

### Return type

[**ProjectSyncResponse**](ProjectSyncResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Two live rows and a tombstone |  -  |
| **422** | Edited cursor |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2SyncProjectsWithHttpInfo

> ApiResponse<ProjectSyncResponse> v2SyncProjects v2SyncProjectsWithHttpInfo(since, cursor, perPage)

Sync projects.

Every project change in order. Each row is one of:  - a project that still has a page on ModDex, in the list shape (as in \&quot;List and search   projects\&quot;), including delisted projects (&#x60;available: false&#x60;) - a tombstone, &#x60;{id, removed: true, reason}&#x60;, for a project that no longer resolves. &#x60;reason&#x60; is   &#x60;deleted&#x60;, or &#x60;merged&#x60; with &#x60;canonical_id&#x60;, the project the listing now belongs to (which has   its own row in the feed)  If you store projects, delete a tombstoned one and its reviews.  Tag, loader and Minecraft version changes bump a project back into the feed. Rating, download and other counts change often, so expect popular projects to come round regularly.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String since = "since_example"; // String | Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change.
        String cursor = "cursor_example"; // String | `meta.next_cursor` from the previous page.
        Integer perPage = 56; // Integer | 1 to 100. Default 100.
        try {
            ApiResponse<ProjectSyncResponse> response = apiInstance.v2SyncProjectsWithHttpInfo(since, cursor, perPage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2SyncProjects");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **since** | **String**| Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change. | [optional] |
| **cursor** | **String**| &#x60;meta.next_cursor&#x60; from the previous page. | [optional] |
| **perPage** | **Integer**| 1 to 100. Default 100. | [optional] |

### Return type

ApiResponse<[**ProjectSyncResponse**](ProjectSyncResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Two live rows and a tombstone |  -  |
| **422** | Edited cursor |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |


## v2SyncReviews

> ReviewSyncResponse v2SyncReviews(since, cursor, perPage, unmasked)

Sync reviews.

Every public written review that changed, in order, in the review shape (as in \&quot;Show a review\&quot;). Quick ratings (stars only) count toward each project&#39;s &#x60;rating&#x60; but aren&#39;t in this feed.  This feed has no tombstones. A review leaves ModDex when it is unapproved, deleted, its author deletes their account, or its project is removed, and some of those leave no trace to send. If you store reviews, check them against \&quot;List public review IDs\&quot; at least daily and delete every one it doesn&#39;t list. A project tombstone in the projects feed removes that project&#39;s reviews too.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String since = "since_example"; // String | Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change.
        String cursor = "cursor_example"; // String | `meta.next_cursor` from the previous page.
        Integer perPage = 56; // Integer | 1 to 50. Default 50.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        try {
            ReviewSyncResponse result = apiInstance.v2SyncReviews(since, cursor, perPage, unmasked);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2SyncReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **since** | **String**| Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change. | [optional] |
| **cursor** | **String**| &#x60;meta.next_cursor&#x60; from the previous page. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 50. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |

### Return type

[**ReviewSyncResponse**](ReviewSyncResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

## v2SyncReviewsWithHttpInfo

> ApiResponse<ReviewSyncResponse> v2SyncReviews v2SyncReviewsWithHttpInfo(since, cursor, perPage, unmasked)

Sync reviews.

Every public written review that changed, in order, in the review shape (as in \&quot;Show a review\&quot;). Quick ratings (stars only) count toward each project&#39;s &#x60;rating&#x60; but aren&#39;t in this feed.  This feed has no tombstones. A review leaves ModDex when it is unapproved, deleted, its author deletes their account, or its project is removed, and some of those leave no trace to send. If you store reviews, check them against \&quot;List public review IDs\&quot; at least daily and delete every one it doesn&#39;t list. A project tombstone in the projects feed removes that project&#39;s reviews too.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V2Api;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");

        V2Api apiInstance = new V2Api(defaultClient);
        String since = "since_example"; // String | Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change.
        String cursor = "cursor_example"; // String | `meta.next_cursor` from the previous page.
        Integer perPage = 56; // Integer | 1 to 50. Default 50.
        Boolean unmasked = true; // Boolean | Return text without profanity masking.
        try {
            ApiResponse<ReviewSyncResponse> response = apiInstance.v2SyncReviewsWithHttpInfo(since, cursor, perPage, unmasked);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V2Api#v2SyncReviews");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **since** | **String**| Only changes at or after this time: an ISO 8601 date (midnight UTC) or a date-time with a time zone. Omit it to start from the oldest change. | [optional] |
| **cursor** | **String**| &#x60;meta.next_cursor&#x60; from the previous page. | [optional] |
| **perPage** | **Integer**| 1 to 50. Default 50. | [optional] |
| **unmasked** | **Boolean**| Return text without profanity masking. | [optional] |

### Return type

ApiResponse<[**ReviewSyncResponse**](ReviewSyncResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Reviews |  -  |
| **429** | Rate limited (&#x60;rate_limited&#x60;). See the &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before retrying. <br>  |
| **503** | Temporarily unavailable (&#x60;service_unavailable&#x60;): overloaded, timed out, or switched off. |  * Retry-After - Seconds to wait before retrying. <br>  |

