package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PlayerItem(
        Long id,
        String screenName,
        String gender,
        Integer age,
        String role
) {}
