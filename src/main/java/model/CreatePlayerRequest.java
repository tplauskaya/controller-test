package model;

public record CreatePlayerRequest(
        String editor,
        int age,
        String gender,
        String login,
        Role role,
        String screenName,
        String password
) {
    public CreatePlayerRequest(String editor, int age, Gender gender,
                               String login, Role role, String screenName, String password) {
        this(editor, age, gender.getValue(), login, role, screenName, password);
    }
}
