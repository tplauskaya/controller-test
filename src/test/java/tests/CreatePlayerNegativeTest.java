package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.Role;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

import static utils.TestDataGenerator.UNDEFINED;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class CreatePlayerNegativeTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(CreatePlayerNegativeTest.class);

    @Test
    @Description("User role tries to create a player — 403")
    public void testUserRoleCannotCreatePlayer() {
        playerService.createPlayerForbidden(new CreatePlayerRequest(
                Role.USER.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("Admin role tries to create a player — 403")
    public void testAdminRoleCannotCreatePlayer() {
        playerService.createPlayerForbidden(new CreatePlayerRequest(
                Role.ADMIN.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test(dataProviderClass = TestDataGenerator.class, dataProvider = "Invalid ages for create")
    @Description("Invalid age — 400")
    public void testInvalidAge(int age, String description) {
        log.info("Scenario: {} | age={}", description, age);

        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), age, validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("Empty gender — 400")
    public void testEmptyGender() {
        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), "", uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("Creating supervisor role — 400")
    public void testCannotCreateSupervisorRole() {
        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.SUPERVISOR, uniqueScreenName(), validPassword()));
    }

    @Test(dataProviderClass = TestDataGenerator.class, dataProvider = "Invalid passwords")
    @Description("Invalid password on create — should be 400")
    public void testInvalidPassword(String description, String password) {
        log.info("Scenario: {} | password={}", description, password);

        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), password));
    }

    @Test
    @Description("Invalid gender on create — should be 400")
    public void testInvalidGender() {
        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), UNDEFINED, uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("Duplicate login — should be 400")
    public void testDuplicateLogin() {
        String login = uniqueLogin();

        playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), login,
                Role.USER, uniqueScreenName(), validPassword()));

        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), login,
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test(description = "Duplicate screenName is accepted")
    @Description("Duplicate screenName accepted — should be 400 but returns 200")
    public void testDuplicateScreenNameAccepted() {
        String screenName = uniqueScreenName();

        playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, screenName, validPassword()));

        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, screenName, validPassword()));
    }

    @Test(description = "Age 60 is accepted but spec says younger than 60")
    @Description("Boundary age 60 accepted — should be 400 per spec 'younger than 60'")
    public void testBoundaryAge60Accepted() {
        playerService.createPlayerBadRequest(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), 60, validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test(description = "Create response missing fields")
    @Description("Create response only returns id and login, all other fields null")
    public void testCreateResponseMissingFields() {
        var response = playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), 25, validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));

        org.testng.Assert.assertNotNull(response.screenName(),
                "screenName is null in create response");
    }
}
