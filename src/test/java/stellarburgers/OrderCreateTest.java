package stellarburgers;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import stellarburgers.POJO.User;
import stellarburgers.Steps.OrderSteps;
import stellarburgers.Steps.UserSteps;
import stellarburgers.Utils.TestData;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class OrderCreateTest {

    private final UserSteps userSteps = new UserSteps();
    private final OrderSteps orderSteps = new OrderSteps();

    private User user;
    private String accessToken;
    private List<String> ingredientIds;

    @BeforeEach
    void setUp() {
        user = TestData.createUser();
        Response response = userSteps.createUser(user);
        accessToken = response.then().extract().path("accessToken");
        ingredientIds = orderSteps.getIngredientIds(2);
    }

    @AfterEach
    void tearDown() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    void shouldCreateOrderWithAuth() {
        Response response = orderSteps.createOrderWithAuth(accessToken, ingredientIds);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    void shouldCreateOrderWithoutAuth() {
        Response response = orderSteps.createOrder(ingredientIds);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    void shouldNotCreateOrderWithoutIngredients() {
        Response response = orderSteps.createOrder(new ArrayList<>());

        response.then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    void shouldNotCreateOrderWithInvalidIngredientHash() {
        List<String> ingredients = new ArrayList<>();
        ingredients.add("invalid_hash");

        Response response = orderSteps.createOrder(ingredients);

        response.then()
                .statusCode(500);
    }
}