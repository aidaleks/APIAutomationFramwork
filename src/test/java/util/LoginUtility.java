package util;

import base.AuthService;
import io.restassured.response.Response;
import models.requests.LoginRequest;
import models.response.LoginResponse;

public class LoginUtility {
    public static String getToken(){
        LoginRequest loginRequest = new LoginRequest("aida", "aida1234");
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        System.out.println(response.asPrettyString());
        LoginResponse loginResponse = response.as(LoginResponse.class);
        return loginResponse.getToken();
    }
}
