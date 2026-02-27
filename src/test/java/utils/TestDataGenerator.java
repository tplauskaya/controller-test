package utils;

import model.Gender;
import model.Role;
import org.testng.annotations.DataProvider;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class TestDataGenerator {

    private TestDataGenerator() {}

    private static final int MIN_AGE = 17;
    private static final int MAX_AGE = 59;
    private static final int MIN_PASS_LENGTH = 7;
    private static final int MAX_PASS_LENGTH = 15;

    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String ALPHANUMERIC = LETTERS + DIGITS;

    public static final String UNDEFINED = "undefined";
    public static final String SCREEN_NAME_SUPERVISOR = "testSupervisor";

    public static final String PASSWORD_TOO_SHORT = "Ab1234";
    public static final String PASSWORD_TOO_LONG = "Abcdefgh12345678";
    public static final String PASSWORD_NO_DIGITS = "Abcdefgh";
    public static final String PASSWORD_NO_LETTERS = "12345678";

    public static String uniqueLogin() {
        return "login_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String uniqueScreenName() {
        return "screen_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static int validAge() {
        return ThreadLocalRandom.current().nextInt(MIN_AGE, MAX_AGE + 1);
    }

    public static Gender validGender() {
        Gender[] genders = Gender.values();
        return genders[ThreadLocalRandom.current().nextInt(genders.length)];
    }

    public static String validPassword() {
        int length = ThreadLocalRandom.current().nextInt(MIN_PASS_LENGTH, MAX_PASS_LENGTH + 1);
        var random = ThreadLocalRandom.current();

        StringBuilder password = new StringBuilder(length);
        password.append(LETTERS.charAt(random.nextInt(LETTERS.length())));
        password.append(DIGITS.charAt(random.nextInt(DIGITS.length())));

        for (int i = 2; i < length; i++) {
            password.append(ALPHANUMERIC.charAt(random.nextInt(ALPHANUMERIC.length())));
        }

        return password.toString();
    }

    @DataProvider(name = "Supervisor creates player roles")
    public static Object[][] supervisorCreatesPlayerRoles() {
        return new Object[][]{
                {Role.USER},
                {Role.ADMIN}
        };
    }

    @DataProvider(name = "Supervisor and admin roles")
    public static Object[][] supervisorAndAdminRoles() {
        return new Object[][]{
                {Role.SUPERVISOR},
                {Role.ADMIN}
        };
    }

    @DataProvider(name = "Non-supervisor roles")
    public static Object[][] nonSupervisorRoles() {
        return new Object[][]{
                {Role.USER},
                {Role.ADMIN}
        };
    }

    @DataProvider(name = "Invalid passwords")
    public static Object[][] invalidPasswords() {
        return new Object[][]{
                {"Too short", PASSWORD_TOO_SHORT},
                {"Too long", PASSWORD_TOO_LONG},
                {"No digits", PASSWORD_NO_DIGITS},
                {"No letters", PASSWORD_NO_LETTERS}
        };
    }

    @DataProvider(name = "Invalid ages for create")
    public static Object[][] invalidAgesForCreate() {
        return new Object[][]{
                {16, "Boundary below minimum (16)"},
                {15, "Below minimum age"},
                {61, "Above maximum age"},
                {-5, "Negative age"},
                {0, "Zero age"}
        };
    }
}
