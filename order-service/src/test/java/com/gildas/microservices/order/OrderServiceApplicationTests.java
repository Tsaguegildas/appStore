package com.gildas.microservices.order;

import com.gildas.microservices.order.stubs.InventoryClientStub;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.testcontainers.containers.MySQLContainer;

import static org.hamcrest.Matchers.notNullValue;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWireMock(port = 0)
class OrderServiceApplicationTests {

	@ServiceConnection
	static MySQLContainer mySQLContainer= new MySQLContainer("mysql:8.3.0");
	@LocalServerPort
	private Integer port;

	@BeforeEach
	void setup(){
		RestAssured.baseURI="http://localhost";
		RestAssured.port=port;
	}
static {
		mySQLContainer.start();
}


	@Test
	void shoulAddOrder() {
		String requestBody= """
    			{
				       "skuCode": "Google Pixel",
				       "price": 12000,
				       "quantity": 10
				   }
				""";
		InventoryClientStub.stubInventoryCall("Google Pixel",10);

		var responseBodyString = RestAssured.given()
				.contentType("application/json")
				.body(requestBody)
				.when()
				.post("/api/order")
				.then()
				.log().all()
				.statusCode(200)
				.extract()
				.body().asString();
	}

	@Test
	void shouldGetAllOrder(){

		String requestBody= """
    			{
				       "skuCode": "Google Pixel",
				       "price": 12000,
				       "quantity": 10
				   }
				""";
		var responseBodyString = RestAssured.given()
				.contentType("application/json")
				.body(requestBody)
				.when()
				.post("/api/order")
				.then()
				.log().all()
				.statusCode(200)
				.extract()
				.body().asString();

			var responseBody=RestAssured.given()
					.when()
					.get("api/order")
					.then()
					.log()
					.all()
					.statusCode(200)
					.body("$",notNullValue())
					;

	}

}
