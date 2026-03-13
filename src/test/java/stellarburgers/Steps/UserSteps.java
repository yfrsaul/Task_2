package stellarburgers.Steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import stellarburgers.Client.UserClient;
import stellarburgers.POJO.LoginRequest;
import stellarburgers.POJO.User;

public class UserSteps {

    private final UserClient userClient = new UserClient();

    @Step("Создать пользователя")
    public Response createUser(User user) {
        return userClient.register(user);
    }

    @Step("Выполнить логин пользователя")
    public Response loginUser(User user) {
        return userClient.login(new LoginRequest(user.getEmail(), user.getPassword()));
    }

    @Step("Выполнить логин с email {email}")
    public Response loginUser(String email, String password) {
        return userClient.login(new LoginRequest(email, password));
    }

    @Step("Изменить пользователя с авторизацией")
    public Response updateUser(String token, User user) {
        return userClient.update(token, user);
    }

    @Step("Изменить пользователя без авторизации")
    public Response updateUserWithoutAuth(User user) {
        return userClient.updateWithoutAuth(user);
    }

    @Step("Получить access token")
    public String getAccessToken(User user) {
        return loginUser(user).then().extract().path("accessToken");
    }

    @Step("Удалить пользователя")
    public void deleteUser(String token) {
        userClient.delete(token);
    }
}