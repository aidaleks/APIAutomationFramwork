package apiTests;

import base.AuthService;
import io.restassured.response.Response;
import models.requests.SignUpRequest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(listeners.TestListener.class)
public class AccountCreationTest {
    @Test(description = "Verify account creation functionality")
    public void accountCreation() {
       SignUpRequest signUpRequest = new SignUpRequest.Builder()
                .username("Lilia")
                .password("lilia")
                .email("lilia@yahoo.com")
                .firstName("Lilia")
                .lastName("Aramyan")
                .mobileNumber("7777777777").build();
        AuthService authService = new AuthService();
        Response response = authService.signup(signUpRequest);
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.statusCode(), 200);
    }
}
