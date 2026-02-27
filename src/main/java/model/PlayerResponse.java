package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PlayerResponse(
        Long id,
        String login,
        String password,
        String screenName,
        Integer age,
        String gender,
        String role
) {}
