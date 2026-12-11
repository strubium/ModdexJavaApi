package com.strubium.moddex;

import com.strubium.moddex.api.V2Api;
import com.strubium.moddex.model.RootResponse;

public class Main {
    public static void main(String[] args) {
        ApiClient client = new ApiClient();
        // Verify base URI does not end in /api since paths start with /api/v2
        System.out.println("Base URI: " + client.getBaseUri());

        V2Api api = new V2Api(client);
        try {
            RootResponse root = api.v2APIRoot();
            System.out.println(root);
        } catch (ApiException e) {
            System.err.println("HTTP " + e.getCode() + ": " + e.getResponseBody());
        }
    }
}
