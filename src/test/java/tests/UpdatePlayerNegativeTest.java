package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.PlayerResponse;
import model.PlayerUpdateRequest;
import model.Role;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

import static utils.TestDataGenerator.SCREEN_NAME_SUPERVISOR;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class UpdatePlayerNegativeTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(UpdatePlayerNegativeTest.class);
    private PlayerResponse createdUser;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodActions() {
        createdUser = playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("User updates another user — 403")
    public void testUserCannotUpdateAnotherUser() {
        int newAge = validAge();

        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .age(newAge)
                .build();

        playerService.updatePlayerForbidden(Role.USER.getValue(), createdUser.id(), update);
    }

    @Test
    @Description("Admin cannot update user — 403")
    public void testAdminCannotUpdateUser() {
        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .age(validAge())
                .build();

        playerService.updatePlayerForbidden(Role.ADMIN.getValue(), createdUser.id(), update);
    }

    @Test(dataProviderClass = TestDataGenerator.class, dataProvider = "Non-supervisor roles")
    @Description("Non-supervisor updates supervisor — 403")
    public void testNonSupervisorCannotUpdateSupervisor(Role role) {
        var allPlayers = playerService.getAllPlayers();
        var supervisor = allPlayers.players().stream()
                .filter(p -> SCREEN_NAME_SUPERVISOR.equals(p.screenName()))
                .findFirst();

        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .screenName(uniqueScreenName())
                .build();

        org.testng.Assert.assertTrue(supervisor.isPresent(), "Supervisor must exist");
        playerService.updatePlayerForbidden(role.getValue(), supervisor.get().id(), update);
    }

    @Test(dataProviderClass = TestDataGenerator.class, dataProvider = "Invalid ages for create",
            description = "Invalid age accepted on update")
    @Description("Invalid age on update — should be 400 but returns 200")
    public void testInvalidAgeOnUpdate(int age, String description) {
        log.info("Scenario: {} | age={}", description, age);

        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .age(age)
                .build();

        playerService.updatePlayerForbidden(Role.SUPERVISOR.getValue(), createdUser.id(), update);
    }

    @Test(dataProviderClass = TestDataGenerator.class, dataProvider = "Invalid passwords",
            description = "Invalid password accepted on update")
    @Description("Invalid password on update — should be 400 but returns 200")
    public void testInvalidPasswordOnUpdate(String description, String password) {
        log.info("Scenario: {} | password={}", description, password);

        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .password(password)
                .build();

        playerService.updatePlayerForbidden(Role.SUPERVISOR.getValue(), createdUser.id(), update);
    }
}
