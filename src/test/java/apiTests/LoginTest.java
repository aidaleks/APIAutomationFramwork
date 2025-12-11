package apiTests;

import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.responseSpecification;
import static org.hamcrest.Matchers.lessThan;

public class LoginTest {

    String username = "aida";
    String password = "aida1234";


    @Test(description = "Verify login functionality")
    public void login(){
        given()
                .baseUri("https://swift.techwithjatin.com/api/auth/")
                .header("Content-type","application/json")
                .body("{\"username\": \"aida\", \"password\": \"aida1234\"}")
                .when()
                .post("/login")
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(3000L));



    }




}
