package stellarburgers.Steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import stellarburgers.Client.OrderClient;
import stellarburgers.POJO.OrderRequest;

import java.util.ArrayList;
import java.util.List;

public class OrderSteps {

    private final OrderClient orderClient = new OrderClient();

    @Step("Получить ингредиенты")
    public Response getIngredients() {
        return orderClient.getIngredients();
    }

    @Step("Получить валидные id ингредиентов")
    public List<String> getIngredientIds(int count) {
        List<String> ids = getIngredients()
                .then()
                .extract()
                .path("data._id");
        return new ArrayList<>(ids.subList(0, count));
    }

    @Step("Создать заказ без авторизации")
    public Response createOrder(List<String> ingredients) {
        return orderClient.create(new OrderRequest(ingredients));
    }

    @Step("Создать заказ с авторизацией")
    public Response createOrderWithAuth(String token, List<String> ingredients) {
        return orderClient.createWithAuth(token, new OrderRequest(ingredients));
    }

    @Step("Получить заказы пользователя")
    public Response getUserOrders(String token) {
        return orderClient.getOrders(token);
    }

    @Step("Получить заказы без авторизации")
    public Response getUserOrdersWithoutAuth() {
        return orderClient.getOrdersWithoutAuth();
    }
}