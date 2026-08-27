package org.example;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserAPI {

    private static final String REGISTER_ENDPOINT = "/api/auth/register";
    private static final String LOGIN_ENDPOINT = "/api/auth/login";
    private static final String USER_ENDPOINT = "/api/auth/user";

    @Step("Регистрация пользователя")
    public Response registerUser(RegisterUserRequest request) {
        return given()
                .contentType(ContentType.JSON)
                .body(request)
                .post(REGISTER_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Step("Логин пользователя")
    public Response loginUser(LoginUserRequest request) {
        return given()
                .contentType(ContentType.JSON)
                .body(request)
                .post(LOGIN_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Step("Удаление пользователя по токену")
    public Response deleteUser(String token) {
        return given()
                .header("Authorization", "Bearer " + token)
                .delete(USER_ENDPOINT)
                .then()
                .statusCode(202)
                .extract()
                .response();
    }
}