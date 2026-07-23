/**
 * Password check for viewing old patient records.
 * To change the password, just edit the text below.
 */
public class PasswordUtil {

    private static final String PASSWORD = "hello123";

    public static boolean isCorrect(String enteredPassword) {
        return enteredPassword.equals(PASSWORD);
    }
}