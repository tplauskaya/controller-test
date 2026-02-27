package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import model.CreatePlayerRequest;
import model.PlayerResponse;
import model.Role;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static utils.TestDataGenerator.SCREEN_NAME_SUPERVISOR;
import static utils.TestDataGenerator.uniqueLogin;
import static utils.TestDataGenerator.uniqueScreenName;
import static utils.TestDataGenerator.validAge;
import static utils.TestDataGenerator.validGender;
import static utils.TestDataGenerator.validPassword;

public class DeletePlayerTest extends BaseTest {

    private PlayerResponse createdUser;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodActions() {
        createdUser = playerService.createPlayerSuccess(new CreatePlayerRequest(
                Role.SUPERVISOR.getValue(), validAge(), validGender(), uniqueLogin(),
                Role.USER, uniqueScreenName(), validPassword()));
    }

    @Test
    @Description("Supervisor deletes user-role player — 204")
    public void testSupervisorDeletesUser() {
        playerService.deletePlayerSuccess(Role.SUPERVISOR.getValue(), createdUser.id());
    }

    @Test
    @Description("Admin deletes user-role player — 204")
    public void testAdminDeletesUser() {
        playerService.deletePlayerSuccess(Role.ADMIN.getValue(), createdUser.id());
    }

    @Test
    @Description("Any role cannot delete supervisor — 403")
    public void testCannotDeleteSupervisor() {
        var supervisor = playerService.getAllPlayers().players().stream()
                .filter(p -> SCREEN_NAME_SUPERVISOR.equals(p.screenName()))
                .findFirst();

        playerService.deletePlayerForbidden(Role.ADMIN.getValue(), supervisor.get().id());
    }

    @Test
    @Description("Delete non-existent player — 403")
    public void testDeleteNonExistentPlayer() {
        playerService.deletePlayerForbidden(Role.SUPERVISOR.getValue(), playerService.nonExistentPlayerId());
    }

    @Test(description = "User role can delete players, should return 403")
    @Description("User role deletes a player — returns 204 but should be 403")
    public void testUserRoleCanDelete() {
        playerService.deletePlayerForbidden(Role.USER.getValue(), createdUser.id());
    }
}
