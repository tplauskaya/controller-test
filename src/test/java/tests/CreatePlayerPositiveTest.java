package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.PlayerResponse;
import model.Role;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

import static org.testng.Assert.assertNotNull;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class CreatePlayerPositiveTest extends BaseTest {

    @Test(dataProviderClass = TestDataGenerator.class, dataProvider = "Supervisor creates player roles")
    @Description("Supervisor creates a player with given role — 200")
    public void testSupervisorCreatesPlayer(Role targetRole) {
        String login = uniqueLogin();

        var request = new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), login,
                targetRole, uniqueScreenName(), validPassword());

        PlayerResponse response = playerService.createPlayerSuccess(request);

        assertNotNull(response.id(), "Player ID should not be null");
    }

    @Test
    @Description("Supervisor creates player with boundary age 17 (minimum valid) — 200")
    public void testCreatePlayerWithMinAge() {
        var request = new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), 17, validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword());

        PlayerResponse response = playerService.createPlayerSuccess(request);
        assertNotNull(response.id(), "Player ID should not be null");
    }

    @Test
    @Description("Supervisor creates player with boundary age 59 (maximum valid) — 200")
    public void testCreatePlayerWithMaxAge() {
        var request = new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), 59, validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword());

        PlayerResponse response = playerService.createPlayerSuccess(request);
        assertNotNull(response.id(), "Player ID should not be null");
    }
}
