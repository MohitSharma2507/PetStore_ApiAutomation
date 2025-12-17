package Tests;

import Base.BaseTest;
import Endpoints.Routes;
import Module.PayloadManager;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import java.io.File;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;


public class UserTests extends BaseTest {

    @Test
    public void testCreateUser(ITestContext iTestContext) throws JsonProcessingException {

        String username = "MohitSharma025";

        RequestSpecification req = request
                .basePath(Routes.Base_path_user);

        Response response = apiActions.post(
                req,
                payloadManager.createpayload("Mohit")
        );
        response.then().statusCode(200);

        // Store what YOU sent
        iTestContext.setAttribute("username", username);
    }
    @Test(dependsOnMethods = "testCreateUser")
    public void testGetUser(ITestContext iTestContext) {
      String userName =  iTestContext.getAttribute("username").toString();
        RequestSpecification req = request
                .basePath(Routes.Base_path_user + "/"+userName);

        apiActions.get(req)
                .then()
                .log().all()
                .statusCode(200)
                .body("username",equalTo("MohitSharma025"));
    }
    @Test(dependsOnMethods = "testGetUser")
    public void testUpdateUser(ITestContext iTestContext) throws JsonProcessingException {

        String userName =  iTestContext.getAttribute("username").toString();

        RequestSpecification req = request
                .basePath(Routes.Base_path_user + "/{username}")
                .pathParam("username", userName);

        apiActions.put(req,
                        payloadManager.createpayload("ROHIT"))
                .then()
                .log().all()
                .statusCode(200);

        iTestContext.setAttribute("PetId",101);

    }
    @Test(dependsOnMethods = "testUpdateUser")
    public void testDeleteUser(ITestContext iTestContext) {


        String userName =  iTestContext.getAttribute("username").toString();
        RequestSpecification req = request
                .basePath(Routes.Base_path_user + "/{username}")
                .pathParam("username", userName);

        apiActions.delete(req)
                .then()
                .log().all()
                .statusCode(200);
    }
    @Test(dependsOnMethods = "testUpdateUser")
    public void testUploadImage(ITestContext context) {

        Integer petId = (Integer) context.getAttribute("PetId");

        RequestSpecification req = RestAssured.given()
                .baseUri(Routes.Base_url)
                .basePath(Routes.Base_path_pet + "/{petId}/uploadImage")
                .pathParam("petId", petId)
                .contentType("multipart/form-data")
                .multiPart(
                        "file",
                        new File("C:\\Users\\acer\\Desktop\\PetStoreAPI\\TestData\\banner.jpg")
                )
                .multiPart("additionalMetadata", "test image");

        Response response = apiActions.post1(req);
        response.then()
                .log().all()
                .statusCode(200);
    }


}
