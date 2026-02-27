## Endpoints Under Test

| Endpoint | Method | Description |
|---|---|---|
| `/player/create/{editor}` | GET | Create a player |
| `/player/get` | POST | Get player by ID |
| `/player/get/all` | GET | Get all players |
| `/player/update/{editor}/{id}` | PATCH | Update player fields |
| `/player/delete/{editor}` | DELETE | Delete a player |

## Bugs Found

### Bug #1: Password validation not enforced on create

Passwords that violate the spec rules (7-15 chars, must contain letters and digits) are accepted.
All four invalid password scenarios return `200` instead of `400`.

### Bug #2: Invalid gender accepted on create

Gender value `"undefined"` is accepted and returns `200`. Only `"male"` and `"female"` should be valid.
Empty gender correctly returns `400`.

### Bug #3: Duplicate login accepted on create

Creating a player with an already existing login returns `200` instead of `400`/`409`.
The API returns the existing player's ID, behaving like an upsert rather than rejecting the duplicate.

### Bug #4: Duplicate screenName accepted on create

Creating a player with an already existing screenName returns `200` instead of `400`/`409`.

### Bug #5: Boundary age 60 accepted on create

Spec states age must be "older than 16 and younger than 60". Age `60` is accepted and returns `200`.
Expected: `400`. Age `16` correctly returns `400`.

### Bug #6: Create response returns incomplete data

The create endpoint (`/player/create/{editor}`) only returns `id` and `login` in the response.
All other fields (`screenName`, `gender`, `age`, `role`, `password`) are `null`.
The Swagger spec defines `PlayerCreateResponseDto` with all seven fields.

### Bug #7: Get non-existent player returns 200

`POST /player/get` with a non-existent `playerId` returns `200` with an empty body.
Expected: `404 Not Found`.

### Bug #8: No age validation on update

The update endpoint accepts any age value, including invalid ones (negative, zero, out-of-range).
Returns `200` with the invalid age saved. Expected: `400`.

### Bug #9: No password validation on update

The update endpoint accepts any password value, including those violating the spec rules.
Returns `200`. Expected: `400`.

### Bug #10: User role can delete players

Per spec, users should not be able to delete. However, `DELETE /player/delete/user` returns `204` (success).
Expected: `403 Forbidden`.