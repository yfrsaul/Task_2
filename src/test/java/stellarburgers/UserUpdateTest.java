package stellarburgers;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import stellarburgers.POJO.User;
import stellarburgers.Steps.UserSteps;
import stellarburgers.Utils.TestData;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;

class UserUpdateTest {

    private final UserSteps userSteps = new UserSteps();
    private User user;
    private String accessToken;

    @BeforeEach
    void setUp() {
        user = TestData.createUser();
        Response response = userSteps.createUser(user);
        accessToken = response.then().extract().path("accessToken");
    }

    @AfterEach
    void tearDown() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    void shouldUpdateUserWithAuth() {
        String newName = "name_" + UUID.randomUUID().toString().substring(0, 6);
        User updatedUser = new User(user.getEmail(), user.getPassword(), newName);

        Response response = userSteps.updateUser(accessToken, updatedUser);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(newName));
    }

    @Test
    void shouldNotUpdateUserWithoutAuth() {
        User updatedUser = new User(user.getEmail(), user.getPassword(), "newName");

        Response response = userSteps.updateUserWithoutAuth(updatedUser);

        response.then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo("You should be authorised"));
    }
}