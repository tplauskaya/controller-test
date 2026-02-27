package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.PlayerResponse;
import model.PlayerUpdateRequest;
import model.Role;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class UpdatePlayerPositiveTest extends BaseTest {

    private PlayerResponse createdUser;
    private String createdUserLogin;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodActions() {
        createdUserLogin = uniqueLogin();
        createdUser = playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), createdUserLogin,
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("Supervisor updates user's age — 200, age changed")
    public void testSupervisorUpdatesUserAge() {
        int newAge = validAge();

        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .age(newAge)
                .build();

        var response = playerService.updatePlayerSuccess(Role.SUPERVISOR.getValue(), createdUser.id(), update);
        assertEquals(response.age(), Integer.valueOf(newAge), "Age should be updated");
    }

    @Test
    @Description("User updates own screenName — 200")
    public void testUserUpdatesOwnScreenName() {
        String newScreenName = uniqueScreenName();

        PlayerUpdateRequest update = new PlayerUpdateRequest.Builder()
                .screenName(newScreenName)
                .build();

        var response = playerService.updatePlayerSuccess(createdUserLogin, createdUser.id(), update);
        assertEquals(response.screenName(), newScreenName, "ScreenName should be updated");
    }
}
