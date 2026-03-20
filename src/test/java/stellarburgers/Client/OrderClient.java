package stellarburgers.Client;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import stellarburgers.POJO.OrderRequest;

import static io.restassured.RestAssured.given;
import static stellarburgers.Utils.BaseUrls.*;

public class OrderClient {

    public Response getIngredients() {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .get(INGREDIENTS);
    }

    public Response create(OrderRequest orderRequest) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .body(orderRequest)
                .post(ORDERS);
    }

    public Response createWithAuth(String token, OrderRequest orderRequest) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .body(orderRequest)
                .post(ORDERS);
    }

    public Response getOrders(String token) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Authorization", token)
                .get(ORDERS);
    }

    public Response getOrdersWithoutAuth() {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .get(ORDERS);
    }
}