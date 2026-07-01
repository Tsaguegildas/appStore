package com.gildas.microservices.product_service;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Import(TestcontainersConfiguration.class)
@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductServiceApplicationTests {

	@Container
	@ServiceConnection
	static MongoDBContainer mongoDBContainer= new MongoDBContainer("mongo:7.0.5");
	@LocalServerPort
	private Integer port;

	@BeforeEach
	void setup(){
		RestAssured.baseURI="http://localhost";
		RestAssured.port=port;
	}
//	static {
//		mongoDBContainer.start();
//	}
	@Test
	void schouldCreateProduct() {
		String requestBody = """
				{
				        "name": "Google Pixel gildas loll",
				        "description": "neues Handy",
				        "price": 20
				    }
				""";
		RestAssured.given()
				.contentType("application/json")
				.body(requestBody)
				.when()
				.post("api/products")
				.then()
				.statusCode(201)
				.body("id", Matchers.notNullValue())
				.body("name",Matchers.equalTo("Google Pixel gildas loll"))
				.body("description",Matchers.equalTo("neues Handy"))
				.body("price",Matchers.equalTo(20));

	}

	@Test
	void shouldGetAllProducts() {

		String requestBody = """
    {
        "name": "Apple",
        "description": "Neues Rechner",
        "price": 2000
    }
    """;

		RestAssured.given()
				.contentType("application/json")
				.body(requestBody)
				.post("/api/products");

		RestAssured.given()
				.when()
				.get("/api/products")
				.then()
				.log().all();
	}
}
