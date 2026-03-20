package stellarburgers.Utils;
import stellarburgers.POJO.User;
import java.util.UUID;

public class TestData {

    public static User createUser() {
        String randomPart = UUID.randomUUID().toString().substring(0, 8);
        return new User(
                "user" + randomPart + "@mail.com",
                "password123",
                "name" + randomPart
        );
    }
}