package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.Gender;
import model.PlayerResponse;
import model.Role;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class GetPlayerTest extends BaseTest {

    private long createdUserId;
    private String password;
    private Gender gender;
    private int age;
    private String login;
    private String screenName;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodActions() {
        password = validPassword();
        gender = validGender();
        age = validAge();
        login = uniqueLogin();
        screenName = uniqueScreenName();

        createdUserId = playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), age, gender, login,
                Role.USER, screenName, password)).id();
    }

    @Test
    @Description("Get existing player by ID — 200, fields match")
    public void testGetExistingPlayerById() {
        PlayerResponse response = playerService.getPlayerByIdSuccess(createdUserId);

        assertNotNull(response.id(), "Player ID should not be null");
        assertEquals(response.login(), login, "Login mismatch");
        assertEquals(response.screenName(), screenName, "Screen name mismatch");
        assertEquals(response.gender(), gender.getValue(), "Gender mismatch");
        assertEquals(response.age().intValue(), age, "Age mismatch");
        assertEquals(response.role(), Role.USER.getValue(), "Role mismatch");
    }

    @Test(description = "Non-existent player returns 200 instead of 404")
    @Description("Get non-existent player returns 200 — should be 404")
    public void testGetNonExistentPlayerReturns200() {
        playerService.getPlayerByIdNotFound(playerService.nonExistentPlayerId());
    }
}
