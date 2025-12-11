package base;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import loggingFilter.LoggingFilter;

import static io.restassured.RestAssured.given;

public class BaseService {


    {
        RestAssured.filters(new LoggingFilter());
    }
    // Base URi
    //Creating the request
    //Handling the response

    private static final String baseURL = "https://swift.techwithjatin.com/";
    private RequestSpecification requestSpecification;

    // Constructor 
    public BaseService() {
        requestSpecification = given().baseUri(baseURL);
    }

    protected void setAuthToken(String token){
        requestSpecification.header("Authorization", "Bearer " + token);

    }

    protected Response postRequest(Object payload, String endpoint){
       return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
    }

    protected Response getRequest(String endpoint){
        return requestSpecification.contentType(ContentType.JSON).get(endpoint);
    }
}
