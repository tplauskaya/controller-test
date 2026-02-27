package model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlayerUpdateRequest {

    private final Integer age;
    private final String password;
    private final String screenName;

    private PlayerUpdateRequest(Builder builder) {
        this.age = builder.age;
        this.password = builder.password;
        this.screenName = builder.screenName;
    }

    public Integer getAge() {
        return age;
    }

    public String getPassword() {
        return password;
    }

    public String getScreenName() {
        return screenName;
    }

    public static class Builder {

        private Integer age;
        private String password;
        private String screenName;

        public Builder age(Integer age) {
            this.age = age;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder screenName(String screenName) {
            this.screenName = screenName;
            return this;
        }

        public PlayerUpdateRequest build() {
            return new PlayerUpdateRequest(this);
        }
    }
}
