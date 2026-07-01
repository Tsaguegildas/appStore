package com.gildas.microservices.order.stubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class InventoryClientStub {
    public static void stubInventoryCall(String skuCode,Integer quantity){
        stubFor(get(urlPathEqualTo("/api/inventory/isInStock"))
                .withQueryParam("skuCode",equalTo(skuCode))
                .withQueryParam("quantity",equalTo(String.valueOf(quantity)))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("content-type","application/json")
                        .withBody("true")));

    }
}
