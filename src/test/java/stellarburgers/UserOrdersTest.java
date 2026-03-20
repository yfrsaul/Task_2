package stellarburgers;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import stellarburgers.POJO.User;
import stellarburgers.Steps.OrderSteps;
import stellarburgers.Steps.UserSteps;
import stellarburgers.Utils.TestData;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class UserOrdersTest {

    private final UserSteps userSteps = new UserSteps();
    private final OrderSteps orderSteps = new OrderSteps();

    private User user;
    private String accessToken;

    @BeforeEach
    void setUp() {
        user = TestData.createUser();
        Response response = userSteps.createUser(user);
        accessToken = response.then().extract().path("accessToken");

        List<String> ingredientIds = orderSteps.getIngredientIds(2);
        orderSteps.createOrderWithAuth(accessToken, ingredientIds);
    }

    @AfterEach
    void tearDown() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    void shouldReturnOrdersForAuthorizedUser() {
        Response response = orderSteps.getUserOrders(accessToken);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("orders", notNullValue())
                .body("total", notNullValue())
                .body("totalToday", notNullValue());
    }

    @Test
    void shouldNotReturnOrdersWithoutAuth() {
        Response response = orderSteps.getUserOrdersWithoutAuth();

        response.then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo("You should be authorised"));
    }
}