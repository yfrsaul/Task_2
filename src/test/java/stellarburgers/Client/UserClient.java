package stellarburgers.Client;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import stellarburgers.POJO.LoginRequest;
import stellarburgers.POJO.User;

import static io.restassured.RestAssured.given;
import static stellarburgers.Utils.BaseUrls.*;

public class UserClient {

    public Response register(User user) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .body(user)
                .post(REGISTER);
    }

    public Response login(LoginRequest loginRequest) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .body(loginRequest)
                .post(LOGIN);
    }

    public Response update(String token, User user) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .body(user)
                .patch(USER);
    }

    public Response updateWithoutAuth(User user) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .body(user)
                .patch(USER);
    }

    public Response delete(String token) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Authorization", token)
                .delete(USER);
    }
}