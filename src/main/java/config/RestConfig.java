package config;

import filter.FailedRequestFilter;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.config.ConnectionConfig;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.parsing.Parser;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

public final class RestConfig {

    private RestConfig() {}

    private static final Logger log = LoggerFactory.getLogger(RestConfig.class);

    static {
        RestAssured.config = RestAssuredConfig.config()
                .connectionConfig(
                        ConnectionConfig.connectionConfig()
                                .closeIdleConnectionsAfterEachResponseAfter(1, TimeUnit.MINUTES)
                )
                .httpClient(
                        HttpClientConfig.httpClientConfig()
                                .setParam("http.socket.timeout", 30000)
                                .setParam("http.connection.timeout", 30000)
                );

        if (AppConfig.getApiLogging()) {
            RestAssured.filters(
                    new AllureRestAssured(),
                    new FailedRequestFilter(),
                    new RequestLoggingFilter(),
                    new ResponseLoggingFilter()
            );
        } else {
            RestAssured.filters(new AllureRestAssured());
        }

        RestAssured.defaultParser = Parser.JSON;

        log.info("RestConfig initialized. Base URL: {}", AppConfig.getBaseUrl());
    }

    public static RequestSpecification with() {
        return RestAssured
                .given()
                .baseUri(AppConfig.getBaseUrl())
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON)
                .accept(ContentType.ANY);
    }
}
