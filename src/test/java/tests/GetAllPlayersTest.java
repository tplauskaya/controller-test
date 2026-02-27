package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.PlayerResponse;
import model.Role;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;
import static utils.TestDataGenerator.SCREEN_NAME_SUPERVISOR;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class GetAllPlayersTest extends BaseTest {

    private long createdUserId;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodActions() {
        PlayerResponse created = playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
        createdUserId = created.id();
    }

    @Test
    @Description("All players list contains default supervisor")
    public void testGetAllPlayersContainsDefaults() {
        var response = playerService.getAllPlayers();

        assertNotNull(response.players(), "Players list should not be null");
        assertFalse(response.players().isEmpty(), "Players list should not be empty");
        assertTrue(response.players().stream()
                .anyMatch(p -> SCREEN_NAME_SUPERVISOR.equals(p.screenName())),
                "Default supervisor should exist");
    }

    @Test
    @Description("All players list contains the newly created user by ID")
    public void testGetAllPlayersContainsCreated() {
        var response = playerService.getAllPlayers();

        assertTrue(response.players().stream()
                .anyMatch(p -> p.id() == createdUserId),
                "Created user should exist in players list");
    }
}
