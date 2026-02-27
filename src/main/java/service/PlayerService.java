package service;

import api.PlayerApi;
import model.CreatePlayerRequest;
import model.PlayerItem;
import model.PlayerListResponse;
import model.PlayerResponse;
import model.PlayerUpdateRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class PlayerService implements IPlayerService {

    private static final Logger log = LoggerFactory.getLogger(PlayerService.class);

    private final PlayerApi playerClient;

    private PlayerService() {
        playerClient = new PlayerApi();
    }

    private static class Holder {
        private static final PlayerService INSTANCE = new PlayerService();
    }

    public static PlayerService getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public PlayerResponse createPlayerSuccess(CreatePlayerRequest req) {
        log.info("Creating player: login={}, role={}, editor={}", req.login(), req.role(), req.editor());

        PlayerResponse response = playerClient.createPlayerSuccess(req);

        log.info("Player created successfully. id={}", response.id());
        return response;
    }

    @Override
    public void createPlayerForbidden(CreatePlayerRequest req) {
        log.info("Attempt to create player (expecting FORBIDDEN): login={}, role={}, editor={}",
                req.login(), req.role(), req.editor());

        playerClient.createPlayerForbidden(req);

        log.info("Create player correctly returned 403 FORBIDDEN");
    }

    @Override
    public void createPlayerBadRequest(CreatePlayerRequest req) {
        log.info("Attempt to create player (expecting BAD_REQUEST): login={}, role={}, editor={}",
                req.login(), req.role(), req.editor());

        playerClient.createPlayerBadRequest(req);

        log.info("Create player correctly returned 400 BAD_REQUEST");
    }

    @Override
    public PlayerResponse getPlayerByIdSuccess(long playerId) {
        log.info("Fetching player by id={}", playerId);

        PlayerResponse response = playerClient.getPlayerByIdSuccess(playerId);

        log.info("Player fetched successfully. id={}, login={}",
                response.id(), response.login());
        return response;
    }

    @Override
    public void getPlayerByIdNotFound(long playerId) {
        log.info("Fetching player (expecting NOT_FOUND) id={}", playerId);

        playerClient.getPlayerByIdNotFound(playerId);

        log.info("Get player correctly returned 404 NOT_FOUND");
    }

    @Override
    public PlayerListResponse getAllPlayers() {
        log.info("Fetching all players");

        PlayerListResponse response = playerClient.getAllPlayers();

        log.info("Total players received: {}", response.players().size());
        return response;
    }

    @Override
    public PlayerResponse updatePlayerSuccess(String editor, long id, PlayerUpdateRequest request) {
        log.info("Updating player id={} by editor={}", id, editor);
        log.debug("Update payload: {}", request);

        PlayerResponse response = playerClient.updatePlayerSuccess(editor, id, request);

        log.info("Player updated successfully. id={}", response.id());
        return response;
    }

    @Override
    public void updatePlayerForbidden(String editor, long id, PlayerUpdateRequest request) {
        log.info("Attempt to update player (expecting FORBIDDEN): id={}, editor={}", id, editor);

        playerClient.updatePlayerForbidden(editor, id, request);

        log.info("Update player correctly returned 403 FORBIDDEN");
    }

    @Override
    public void deletePlayerSuccess(String editor, long playerId) {
        log.info("Deleting player: id={}, editor={}", playerId, editor);

        playerClient.deletePlayerSuccess(editor, playerId);

        log.info("Player deleted successfully. id={}", playerId);
    }

    @Override
    public void deletePlayerForbidden(String editor, long playerId) {
        log.info("Attempt to delete player (expecting FORBIDDEN): id={}, editor={}",
                playerId, editor);

        playerClient.deletePlayerForbidden(editor, playerId);

        log.info("Delete player correctly returned 403 FORBIDDEN");
    }

    @Override
    public long nonExistentPlayerId() {
        return getAllPlayers().players().stream()
                .mapToLong(PlayerItem::id)
                .max()
                .orElse(0L) + 1;
    }
}
