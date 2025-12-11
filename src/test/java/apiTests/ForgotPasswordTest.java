package apiTests;

import base.AuthService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ForgotPasswordTest {
    @Test(description = "Verify forgot password functionality")
    public void forgotPassword(){
        AuthService authService = new AuthService();
        Response response = authService.forgotPassword("aida_aleksanyan@yahoo.com");
        Assert.assertEquals(response.asPrettyString(), "message text");
    }
}
