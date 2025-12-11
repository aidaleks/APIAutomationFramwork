package apiTests;

import base.UserProfileManagmentService;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import util.LoginUtility;

public class GetProfileRequestTest {

    @Test
    public void getProfileInfo(){
        UserProfileManagmentService userProfileManagmentService = new UserProfileManagmentService();
        Response response = userProfileManagmentService.getProfile(LoginUtility.getToken());

    }
}
