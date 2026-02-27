package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import model.CreatePlayerRequest;
import model.PlayerIdRequest;
import model.PlayerListResponse;
import model.PlayerResponse;
import model.PlayerUpdateRequest;

import static config.RestConfig.with;
import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_NO_CONTENT;
import static org.apache.http.HttpStatus.SC_OK;

public class PlayerApi {

    private static final String PLAYER = "/player/";

    public PlayerResponse createPlayerSuccess(CreatePlayerRequest req) {
        return createPlayer(req)
                .then()
                .statusCode(SC_OK)
                .extract()
                .as(PlayerResponse.class);
    }

    public void createPlayerForbidden(CreatePlayerRequest req) {
        createPlayer(req)
                .then()
                .statusCode(SC_FORBIDDEN);
    }

    public void createPlayerBadRequest(CreatePlayerRequest req) {
        createPlayer(req)
                .then()
                .statusCode(SC_BAD_REQUEST);
    }

    public void deletePlayerSuccess(String editor, long playerId) {
        deletePlayer(editor, playerId)
                .then()
                .statusCode(SC_NO_CONTENT);
    }

    public void deletePlayerForbidden(String editor, long playerId) {
        deletePlayer(editor, playerId)
                .then()
                .statusCode(SC_FORBIDDEN);
    }

    public PlayerResponse getPlayerByIdSuccess(long playerId) {
        return getPlayerById(playerId)
                .then()
                .statusCode(SC_OK)
                .extract()
                .as(PlayerResponse.class);
    }

    public void getPlayerByIdNotFound(long playerId) {
        getPlayerById(playerId)
                .then()
                .statusCode(SC_NOT_FOUND);
    }

    public PlayerListResponse getAllPlayers() {
        return with()
                .basePath(PLAYER)
                .get("/get/all")
                .then()
                .statusCode(SC_OK)
                .extract()
                .as(PlayerListResponse.class);
    }

    public PlayerResponse updatePlayerSuccess(String editor, long id, PlayerUpdateRequest requestBody) {
        return updatePlayer(editor, id, requestBody)
                .then().statusCode(SC_OK)
                .extract().as(PlayerResponse.class);
    }

    public void updatePlayerForbidden(String editor, long id, PlayerUpdateRequest requestBody) {
        updatePlayer(editor, id, requestBody)
                .then()
                .statusCode(SC_FORBIDDEN);
    }

    private Response createPlayer(CreatePlayerRequest req) {
        RequestSpecification spec = with()
                .basePath(PLAYER)
                .queryParam("age", req.age())
                .queryParam("gender", req.gender())
                .queryParam("login", req.login())
                .queryParam("role", req.role().getValue())
                .queryParam("screenName", req.screenName());

        if (req.password() != null) {
            spec.queryParam("password", req.password());
        }

        return spec.get("create/" + req.editor());
    }

    private Response deletePlayer(String editor, long playerId) {
        return with()
                .basePath(PLAYER)
                .body(new PlayerIdRequest(playerId))
                .delete("/delete/" + editor);
    }

    private Response getPlayerById(long playerId) {
        return with()
                .basePath(PLAYER)
                .body(new PlayerIdRequest(playerId))
                .post("/get");
    }

    private Response updatePlayer(String editor, long id, PlayerUpdateRequest requestBody) {
        return with()
                .basePath(PLAYER)
                .body(requestBody)
                .patch("/update/" + editor + "/" + id);
    }
}
