package api;

import data.User;
import io.qameta.allure.Step; // <-- Добавлена импортная строка
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class AuthApi {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String API_PATH = "/api";
    private static final String AUTH_PATH = "/auth";

    private static final String REGISTER_ENDPOINT = API_PATH + AUTH_PATH + "/register";
    private static final String LOGIN_ENDPOINT = API_PATH + AUTH_PATH + "/login";
    private static final String USER_ENDPOINT = API_PATH + AUTH_PATH + "/user";

    static {
        RestAssured.baseURI = BASE_URL;
    }

    /**
     * Регистрация нового пользователя.
     * @param user Объект пользователя для регистрации.
     * @return Ответ сервера.
     */
    @Step("Регистрация пользователя: {user.email}")
    public static Response registerUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user) // сериализация
                .when()
                .post(REGISTER_ENDPOINT);
    }

    /**
     * Авторизация пользователя.
     * @param user Объект пользователя для входа.
     * @return Ответ сервера.
     */
    @Step("Авторизация пользователя: {user.email}")
    public static Response loginUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user) // сериализация
                .when()
                .post(LOGIN_ENDPOINT);
    }

    /**
     * Удаление пользователя по токену.
     * @param accessToken Токен авторизации пользователя.
     */
    @Step("Удаление пользователя по токену")
    public static void deleteUser(String accessToken) {
        given()
                .header("Authorization", accessToken)
                .when()
                .delete(USER_ENDPOINT);
    }
}