# V1DeprecatedApi

All URIs are relative to *https://moddex.gg*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**listModReviews**](V1DeprecatedApi.md#listModReviews) | **GET** /api/v1/mods/{project_slug}/reviews | List mod reviews. |
| [**listModReviewsWithHttpInfo**](V1DeprecatedApi.md#listModReviewsWithHttpInfo) | **GET** /api/v1/mods/{project_slug}/reviews | List mod reviews. |
| [**listModpackReviews**](V1DeprecatedApi.md#listModpackReviews) | **GET** /api/v1/modpacks/{project_slug}/reviews | List modpack reviews. |
| [**listModpackReviewsWithHttpInfo**](V1DeprecatedApi.md#listModpackReviewsWithHttpInfo) | **GET** /api/v1/modpacks/{project_slug}/reviews | List modpack reviews. |
| [**listProjects**](V1DeprecatedApi.md#listProjects) | **GET** /api/v1/projects | List projects. |
| [**listProjectsWithHttpInfo**](V1DeprecatedApi.md#listProjectsWithHttpInfo) | **GET** /api/v1/projects | List projects. |
| [**listTags**](V1DeprecatedApi.md#listTags) | **GET** /api/v1/tags | List tags. |
| [**listTagsWithHttpInfo**](V1DeprecatedApi.md#listTagsWithHttpInfo) | **GET** /api/v1/tags | List tags. |
| [**showAMod**](V1DeprecatedApi.md#showAMod) | **GET** /api/v1/mods/{project_slug} | Show a mod. |
| [**showAModWithHttpInfo**](V1DeprecatedApi.md#showAModWithHttpInfo) | **GET** /api/v1/mods/{project_slug} | Show a mod. |
| [**showAModpack**](V1DeprecatedApi.md#showAModpack) | **GET** /api/v1/modpacks/{project_slug} | Show a modpack. |
| [**showAModpackWithHttpInfo**](V1DeprecatedApi.md#showAModpackWithHttpInfo) | **GET** /api/v1/modpacks/{project_slug} | Show a modpack. |
| [**showAReview**](V1DeprecatedApi.md#showAReview) | **GET** /api/v1/reviews/{id} | Show a review. |
| [**showAReviewWithHttpInfo**](V1DeprecatedApi.md#showAReviewWithHttpInfo) | **GET** /api/v1/reviews/{id} | Show a review. |



## listModReviews

> ListModReviews200Response listModReviews(projectSlug, sort, direction, perPage)

List mod reviews.

A mod&#39;s approved written reviews, paginated. Quick ratings (stars only) and pending or rejected reviews aren&#39;t listed. Each review has its category ratings, the Minecraft version and hours the author played, and vote counts.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The mod slug.
        String sort = "sort_example"; // String | Sort field (`created_at`, `rating`, `helpful_votes`, `unhelpful_votes`). Default: `created_at`.
        String direction = "direction_example"; // String | Sort direction (`asc` or `desc`). Default: `desc`.
        Integer perPage = 56; // Integer | Results per page (max 50). Default: 15.
        try {
            ListModReviews200Response result = apiInstance.listModReviews(projectSlug, sort, direction, perPage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listModReviews");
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
| **projectSlug** | **String**| The mod slug. | |
| **sort** | **String**| Sort field (&#x60;created_at&#x60;, &#x60;rating&#x60;, &#x60;helpful_votes&#x60;, &#x60;unhelpful_votes&#x60;). Default: &#x60;created_at&#x60;. | [optional] |
| **direction** | **String**| Sort direction (&#x60;asc&#x60; or &#x60;desc&#x60;). Default: &#x60;desc&#x60;. | [optional] |
| **perPage** | **Integer**| Results per page (max 50). Default: 15. | [optional] |

### Return type

[**ListModReviews200Response**](ListModReviews200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |

## listModReviewsWithHttpInfo

> ApiResponse<ListModReviews200Response> listModReviews listModReviewsWithHttpInfo(projectSlug, sort, direction, perPage)

List mod reviews.

A mod&#39;s approved written reviews, paginated. Quick ratings (stars only) and pending or rejected reviews aren&#39;t listed. Each review has its category ratings, the Minecraft version and hours the author played, and vote counts.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The mod slug.
        String sort = "sort_example"; // String | Sort field (`created_at`, `rating`, `helpful_votes`, `unhelpful_votes`). Default: `created_at`.
        String direction = "direction_example"; // String | Sort direction (`asc` or `desc`). Default: `desc`.
        Integer perPage = 56; // Integer | Results per page (max 50). Default: 15.
        try {
            ApiResponse<ListModReviews200Response> response = apiInstance.listModReviewsWithHttpInfo(projectSlug, sort, direction, perPage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listModReviews");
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
| **projectSlug** | **String**| The mod slug. | |
| **sort** | **String**| Sort field (&#x60;created_at&#x60;, &#x60;rating&#x60;, &#x60;helpful_votes&#x60;, &#x60;unhelpful_votes&#x60;). Default: &#x60;created_at&#x60;. | [optional] |
| **direction** | **String**| Sort direction (&#x60;asc&#x60; or &#x60;desc&#x60;). Default: &#x60;desc&#x60;. | [optional] |
| **perPage** | **Integer**| Results per page (max 50). Default: 15. | [optional] |

### Return type

ApiResponse<[**ListModReviews200Response**](ListModReviews200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |


## listModpackReviews

> ListModpackReviews200Response listModpackReviews(projectSlug, sort, direction, perPage)

List modpack reviews.

A modpack&#39;s approved written reviews, paginated. Quick ratings (stars only) and pending or rejected reviews aren&#39;t listed. Each review has its category ratings, the Minecraft version and hours the author played, and vote counts.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The modpack slug.
        String sort = "sort_example"; // String | Sort field (`created_at`, `rating`, `helpful_votes`, `unhelpful_votes`). Default: `created_at`.
        String direction = "direction_example"; // String | Sort direction (`asc` or `desc`). Default: `desc`.
        Integer perPage = 56; // Integer | Results per page (max 50). Default: 15.
        try {
            ListModpackReviews200Response result = apiInstance.listModpackReviews(projectSlug, sort, direction, perPage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listModpackReviews");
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
| **projectSlug** | **String**| The modpack slug. | |
| **sort** | **String**| Sort field (&#x60;created_at&#x60;, &#x60;rating&#x60;, &#x60;helpful_votes&#x60;, &#x60;unhelpful_votes&#x60;). Default: &#x60;created_at&#x60;. | [optional] |
| **direction** | **String**| Sort direction (&#x60;asc&#x60; or &#x60;desc&#x60;). Default: &#x60;desc&#x60;. | [optional] |
| **perPage** | **Integer**| Results per page (max 50). Default: 15. | [optional] |

### Return type

[**ListModpackReviews200Response**](ListModpackReviews200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |

## listModpackReviewsWithHttpInfo

> ApiResponse<ListModpackReviews200Response> listModpackReviews listModpackReviewsWithHttpInfo(projectSlug, sort, direction, perPage)

List modpack reviews.

A modpack&#39;s approved written reviews, paginated. Quick ratings (stars only) and pending or rejected reviews aren&#39;t listed. Each review has its category ratings, the Minecraft version and hours the author played, and vote counts.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The modpack slug.
        String sort = "sort_example"; // String | Sort field (`created_at`, `rating`, `helpful_votes`, `unhelpful_votes`). Default: `created_at`.
        String direction = "direction_example"; // String | Sort direction (`asc` or `desc`). Default: `desc`.
        Integer perPage = 56; // Integer | Results per page (max 50). Default: 15.
        try {
            ApiResponse<ListModpackReviews200Response> response = apiInstance.listModpackReviewsWithHttpInfo(projectSlug, sort, direction, perPage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listModpackReviews");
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
| **projectSlug** | **String**| The modpack slug. | |
| **sort** | **String**| Sort field (&#x60;created_at&#x60;, &#x60;rating&#x60;, &#x60;helpful_votes&#x60;, &#x60;unhelpful_votes&#x60;). Default: &#x60;created_at&#x60;. | [optional] |
| **direction** | **String**| Sort direction (&#x60;asc&#x60; or &#x60;desc&#x60;). Default: &#x60;desc&#x60;. | [optional] |
| **perPage** | **Integer**| Results per page (max 50). Default: 15. | [optional] |

### Return type

ApiResponse<[**ListModpackReviews200Response**](ListModpackReviews200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |


## listProjects

> ListProjects200Response listProjects(type, sort, direction, featured, perPage)

List projects.

Active mods and modpacks, paginated, with ratings, download counts, tags and Minecraft versions. &#x60;type&#x60; picks mods or modpacks, &#x60;sort&#x60; ranks by rating or popularity, and &#x60;featured&#x60; keeps only staff picks.  &#x60;bayesian_rating&#x60; pulls a project with few reviews toward the site-wide average, so one 5-star review can&#39;t outrank a project with hundreds.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String type = "type_example"; // String | Filter by project type (`mod` or `modpack`).
        String sort = "sort_example"; // String | Sort field (`name`, `average_rating`, `bayesian_rating`, `total_ratings`, `total_reviews`, `downloads_count`, `last_updated_at`). `total_ratings` and `total_reviews` both rank by total ratings (quick ratings plus written reviews). `last_updated_at` ranks by the newer of the CurseForge and Modrinth update dates. Default: `name`.
        String direction = "direction_example"; // String | Sort direction (`asc` or `desc`). Default: `desc`.
        Boolean featured = true; // Boolean | Return only featured projects.
        Integer perPage = 56; // Integer | Results per page (max 50). Default: 15.
        try {
            ListProjects200Response result = apiInstance.listProjects(type, sort, direction, featured, perPage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listProjects");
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
| **type** | **String**| Filter by project type (&#x60;mod&#x60; or &#x60;modpack&#x60;). | [optional] |
| **sort** | **String**| Sort field (&#x60;name&#x60;, &#x60;average_rating&#x60;, &#x60;bayesian_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;total_reviews&#x60;, &#x60;downloads_count&#x60;, &#x60;last_updated_at&#x60;). &#x60;total_ratings&#x60; and &#x60;total_reviews&#x60; both rank by total ratings (quick ratings plus written reviews). &#x60;last_updated_at&#x60; ranks by the newer of the CurseForge and Modrinth update dates. Default: &#x60;name&#x60;. | [optional] |
| **direction** | **String**| Sort direction (&#x60;asc&#x60; or &#x60;desc&#x60;). Default: &#x60;desc&#x60;. | [optional] |
| **featured** | **Boolean**| Return only featured projects. | [optional] |
| **perPage** | **Integer**| Results per page (max 50). Default: 15. | [optional] |

### Return type

[**ListProjects200Response**](ListProjects200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |

## listProjectsWithHttpInfo

> ApiResponse<ListProjects200Response> listProjects listProjectsWithHttpInfo(type, sort, direction, featured, perPage)

List projects.

Active mods and modpacks, paginated, with ratings, download counts, tags and Minecraft versions. &#x60;type&#x60; picks mods or modpacks, &#x60;sort&#x60; ranks by rating or popularity, and &#x60;featured&#x60; keeps only staff picks.  &#x60;bayesian_rating&#x60; pulls a project with few reviews toward the site-wide average, so one 5-star review can&#39;t outrank a project with hundreds.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String type = "type_example"; // String | Filter by project type (`mod` or `modpack`).
        String sort = "sort_example"; // String | Sort field (`name`, `average_rating`, `bayesian_rating`, `total_ratings`, `total_reviews`, `downloads_count`, `last_updated_at`). `total_ratings` and `total_reviews` both rank by total ratings (quick ratings plus written reviews). `last_updated_at` ranks by the newer of the CurseForge and Modrinth update dates. Default: `name`.
        String direction = "direction_example"; // String | Sort direction (`asc` or `desc`). Default: `desc`.
        Boolean featured = true; // Boolean | Return only featured projects.
        Integer perPage = 56; // Integer | Results per page (max 50). Default: 15.
        try {
            ApiResponse<ListProjects200Response> response = apiInstance.listProjectsWithHttpInfo(type, sort, direction, featured, perPage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listProjects");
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
| **type** | **String**| Filter by project type (&#x60;mod&#x60; or &#x60;modpack&#x60;). | [optional] |
| **sort** | **String**| Sort field (&#x60;name&#x60;, &#x60;average_rating&#x60;, &#x60;bayesian_rating&#x60;, &#x60;total_ratings&#x60;, &#x60;total_reviews&#x60;, &#x60;downloads_count&#x60;, &#x60;last_updated_at&#x60;). &#x60;total_ratings&#x60; and &#x60;total_reviews&#x60; both rank by total ratings (quick ratings plus written reviews). &#x60;last_updated_at&#x60; ranks by the newer of the CurseForge and Modrinth update dates. Default: &#x60;name&#x60;. | [optional] |
| **direction** | **String**| Sort direction (&#x60;asc&#x60; or &#x60;desc&#x60;). Default: &#x60;desc&#x60;. | [optional] |
| **featured** | **Boolean**| Return only featured projects. | [optional] |
| **perPage** | **Integer**| Results per page (max 50). Default: 15. | [optional] |

### Return type

ApiResponse<[**ListProjects200Response**](ListProjects200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |


## listTags

> ListTags200Response listTags(type, perPage)

List tags.

The tags projects are categorized by. &#x60;type&#x60; picks one kind: &#x60;genre&#x60; (Technology, Magic, Adventure...), &#x60;feature&#x60; (Redstone, Worldgen, Mobs...), &#x60;theme&#x60; (Automation, Exploration...), or &#x60;dev_environment&#x60;. Mod loaders and Minecraft versions are not tags. Read the &#x60;mod_loaders&#x60; and &#x60;minecraft_versions&#x60; fields on project responses instead.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String type = "type_example"; // String | Filter by tag type (`genre`, `feature`, `theme`, `dev_environment`).
        Integer perPage = 56; // Integer | Results per page (max 100). Default: 50.
        try {
            ListTags200Response result = apiInstance.listTags(type, perPage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listTags");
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
| **type** | **String**| Filter by tag type (&#x60;genre&#x60;, &#x60;feature&#x60;, &#x60;theme&#x60;, &#x60;dev_environment&#x60;). | [optional] |
| **perPage** | **Integer**| Results per page (max 100). Default: 50. | [optional] |

### Return type

[**ListTags200Response**](ListTags200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |

## listTagsWithHttpInfo

> ApiResponse<ListTags200Response> listTags listTagsWithHttpInfo(type, perPage)

List tags.

The tags projects are categorized by. &#x60;type&#x60; picks one kind: &#x60;genre&#x60; (Technology, Magic, Adventure...), &#x60;feature&#x60; (Redstone, Worldgen, Mobs...), &#x60;theme&#x60; (Automation, Exploration...), or &#x60;dev_environment&#x60;. Mod loaders and Minecraft versions are not tags. Read the &#x60;mod_loaders&#x60; and &#x60;minecraft_versions&#x60; fields on project responses instead.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String type = "type_example"; // String | Filter by tag type (`genre`, `feature`, `theme`, `dev_environment`).
        Integer perPage = 56; // Integer | Results per page (max 100). Default: 50.
        try {
            ApiResponse<ListTags200Response> response = apiInstance.listTagsWithHttpInfo(type, perPage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#listTags");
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
| **type** | **String**| Filter by tag type (&#x60;genre&#x60;, &#x60;feature&#x60;, &#x60;theme&#x60;, &#x60;dev_environment&#x60;). | [optional] |
| **perPage** | **Integer**| Results per page (max 100). Default: 50. | [optional] |

### Return type

ApiResponse<[**ListTags200Response**](ListTags200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |


## showAMod

> ShowAMod200Response showAMod(projectSlug)

Show a mod.

One mod: category ratings (gameplay, performance, aesthetics), each platform&#39;s description, authors, screenshots and downloads, its genres, features and themes, and its external links.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The mod slug.
        try {
            ShowAMod200Response result = apiInstance.showAMod(projectSlug);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#showAMod");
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
| **projectSlug** | **String**| The mod slug. | |

### Return type

[**ShowAMod200Response**](ShowAMod200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Not Found |  -  |

## showAModWithHttpInfo

> ApiResponse<ShowAMod200Response> showAMod showAModWithHttpInfo(projectSlug)

Show a mod.

One mod: category ratings (gameplay, performance, aesthetics), each platform&#39;s description, authors, screenshots and downloads, its genres, features and themes, and its external links.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The mod slug.
        try {
            ApiResponse<ShowAMod200Response> response = apiInstance.showAModWithHttpInfo(projectSlug);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#showAMod");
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
| **projectSlug** | **String**| The mod slug. | |

### Return type

ApiResponse<[**ShowAMod200Response**](ShowAMod200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Not Found |  -  |


## showAModpack

> ShowAMod200Response showAModpack(projectSlug)

Show a modpack.

One modpack: category ratings (gameplay, performance, aesthetics), each platform&#39;s description, authors, screenshots and downloads, its genres, features and themes, and its external links.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The modpack slug.
        try {
            ShowAMod200Response result = apiInstance.showAModpack(projectSlug);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#showAModpack");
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
| **projectSlug** | **String**| The modpack slug. | |

### Return type

[**ShowAMod200Response**](ShowAMod200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Not Found |  -  |

## showAModpackWithHttpInfo

> ApiResponse<ShowAMod200Response> showAModpack showAModpackWithHttpInfo(projectSlug)

Show a modpack.

One modpack: category ratings (gameplay, performance, aesthetics), each platform&#39;s description, authors, screenshots and downloads, its genres, features and themes, and its external links.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        String projectSlug = "projectSlug_example"; // String | The modpack slug.
        try {
            ApiResponse<ShowAMod200Response> response = apiInstance.showAModpackWithHttpInfo(projectSlug);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#showAModpack");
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
| **projectSlug** | **String**| The modpack slug. | |

### Return type

ApiResponse<[**ShowAMod200Response**](ShowAMod200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Not Found |  -  |


## showAReview

> ShowAReview200Response showAReview(id)

Show a review.

One approved review by ID, with its author, project, category ratings, Minecraft version, hours played and vote counts. Pending and rejected reviews, and reviews of a removed project, return 404.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        Integer id = 56; // Integer | The review ID.
        try {
            ShowAReview200Response result = apiInstance.showAReview(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#showAReview");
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

### Return type

[**ShowAReview200Response**](ShowAReview200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Not Found |  -  |

## showAReviewWithHttpInfo

> ApiResponse<ShowAReview200Response> showAReview showAReviewWithHttpInfo(id)

Show a review.

One approved review by ID, with its author, project, category ratings, Minecraft version, hours played and vote counts. Pending and rejected reviews, and reviews of a removed project, return 404.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.V1DeprecatedApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        V1DeprecatedApi apiInstance = new V1DeprecatedApi(defaultClient);
        Integer id = 56; // Integer | The review ID.
        try {
            ApiResponse<ShowAReview200Response> response = apiInstance.showAReviewWithHttpInfo(id);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling V1DeprecatedApi#showAReview");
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

### Return type

ApiResponse<[**ShowAReview200Response**](ShowAReview200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Not Found |  -  |

