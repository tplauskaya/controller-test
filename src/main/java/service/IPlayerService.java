package service;

import model.CreatePlayerRequest;
import model.PlayerListResponse;
import model.PlayerResponse;
import model.PlayerUpdateRequest;

public interface IPlayerService {

    PlayerResponse createPlayerSuccess(CreatePlayerRequest request);

    void createPlayerForbidden(CreatePlayerRequest request);

    void createPlayerBadRequest(CreatePlayerRequest request);

    PlayerResponse getPlayerByIdSuccess(long playerId);

    void getPlayerByIdNotFound(long playerId);

    PlayerListResponse getAllPlayers();

    PlayerResponse updatePlayerSuccess(String editor, long id, PlayerUpdateRequest request);

    void updatePlayerForbidden(String editor, long id, PlayerUpdateRequest request);

    void deletePlayerSuccess(String editor, long playerId);

    void deletePlayerForbidden(String editor, long playerId);

    long nonExistentPlayerId();
}
