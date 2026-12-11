# TokenApi

All URIs are relative to *https://moddex.gg*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**showTheAuthenticatedUser**](TokenApi.md#showTheAuthenticatedUser) | **GET** /api/user | Show the authenticated user. |
| [**showTheAuthenticatedUserWithHttpInfo**](TokenApi.md#showTheAuthenticatedUserWithHttpInfo) | **GET** /api/user | Show the authenticated user. |



## showTheAuthenticatedUser

> ShowTheAuthenticatedUser200Response showTheAuthenticatedUser()

Show the authenticated user.

The profile of the token&#39;s owner: reputation rank, social links, and whether their library, follows and user-directory listing are public.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.TokenApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        TokenApi apiInstance = new TokenApi(defaultClient);
        try {
            ShowTheAuthenticatedUser200Response result = apiInstance.showTheAuthenticatedUser();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling TokenApi#showTheAuthenticatedUser");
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

[**ShowTheAuthenticatedUser200Response**](ShowTheAuthenticatedUser200Response.md)


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthenticated |  -  |
| **403** |  |  -  |

## showTheAuthenticatedUserWithHttpInfo

> ApiResponse<ShowTheAuthenticatedUser200Response> showTheAuthenticatedUser showTheAuthenticatedUserWithHttpInfo()

Show the authenticated user.

The profile of the token&#39;s owner: reputation rank, social links, and whether their library, follows and user-directory listing are public.

### Example

```java
// Import classes:
import com.strubium.moddex.ApiClient;
import com.strubium.moddex.ApiException;
import com.strubium.moddex.ApiResponse;
import com.strubium.moddex.Configuration;
import com.strubium.moddex.auth.*;
import com.strubium.moddex.models.*;
import com.strubium.moddex.api.TokenApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://moddex.gg");
        
        // Configure HTTP bearer authorization: default
        HttpBearerAuth default = (HttpBearerAuth) defaultClient.getAuthentication("default");
        default.setBearerToken("BEARER TOKEN");

        TokenApi apiInstance = new TokenApi(defaultClient);
        try {
            ApiResponse<ShowTheAuthenticatedUser200Response> response = apiInstance.showTheAuthenticatedUserWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling TokenApi#showTheAuthenticatedUser");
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

ApiResponse<[**ShowTheAuthenticatedUser200Response**](ShowTheAuthenticatedUser200Response.md)>


### Authorization

[default](../README.md#default)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthenticated |  -  |
| **403** |  |  -  |

