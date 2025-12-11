package apiTests;

import base.AuthService;
import io.restassured.response.Response;
import models.requests.LoginRequest;
import models.response.LoginResponse;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Listeners(listeners.TestListener.class)
public class LoginTest1 {

    String username = "aida";
    String password = "aida1234";


    @Test(description = "Verify login functionality")
    public void login(){
        LoginRequest loginRequest = new LoginRequest("aida", "aida1234");
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        LoginResponse loginResponse = response.as(LoginResponse.class);


        System.out.println(response.asPrettyString());
        System.out.println(loginResponse.getToken());
        System.out.println(loginResponse.getRoles());

        Assert.assertNotNull(loginResponse.getToken());
        Assert.assertEquals(loginResponse.getEmail(), "aida.aleksanyan1@gmail.com");




//        given()
//                .baseUri("https://swift.techwithjatin.com/api/auth/")
//                .header("Content-type","application/json")
//                .body("{\"username\": \"aida\", \"password\": \"aida1234\"}")
//                .when()
//                .post("/login")
//                .then()
//                .log().all()
//                .statusCode(200)
//                .time(lessThan(3000L));



    }




}
