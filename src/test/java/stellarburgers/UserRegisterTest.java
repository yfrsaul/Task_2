package stellarburgers;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import stellarburgers.POJO.User;
import stellarburgers.Steps.UserSteps;
import stellarburgers.Utils.TestData;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class UserRegisterTest {

    private final UserSteps userSteps = new UserSteps();
    private User user;
    private String accessToken;

    @BeforeEach
    void setUp() {
        user = TestData.createUser();
    }

    @AfterEach
    void tearDown() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    void shouldCreateUser() {
        Response response = userSteps.createUser(user);
        accessToken = response.then().extract().path("accessToken");

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    void shouldNotCreateExistingUser() {
        Response firstResponse = userSteps.createUser(user);
        accessToken = firstResponse.then().extract().path("accessToken");

        Response secondResponse = userSteps.createUser(user);

        secondResponse.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    void shouldNotCreateUserWithoutName() {
        User invalidUser = new User(user.getEmail(), user.getPassword(), null);

        Response response = userSteps.createUser(invalidUser);

        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }
}