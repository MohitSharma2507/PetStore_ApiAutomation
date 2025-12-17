package Base;

import Actions.ApiActions;
import Endpoints.Routes;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeMethod;
import Module.PayloadManager;


public class BaseTest {

    protected RequestSpecification request;
    protected PayloadManager payloadManager;
    protected ApiActions apiActions;
    
   @BeforeMethod
    public void setUp(){
    request = new RequestSpecBuilder()
         .setBaseUri(Routes.Base_url)
         .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
         .build();

    apiActions = new ApiActions();
    payloadManager = new PayloadManager();
    }
}
