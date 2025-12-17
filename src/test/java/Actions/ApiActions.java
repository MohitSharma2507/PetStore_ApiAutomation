package Actions;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiActions {


    public Response post(RequestSpecification request, String payload){

    return RestAssured.given()
        .spec(request)
        .body(payload)
        .post();
    }
    public Response put(RequestSpecification request, String payload){

    return RestAssured.given()
        .spec(request)
        .body(payload)
        .put();
    }
    public Response get(RequestSpecification request) {
        return RestAssured.given()
                .spec(request)
                .when()
                .get();

    }
    public Response delete(RequestSpecification request) {
        return RestAssured.given()
                .spec(request)
                .when()
                .delete();
    }
    public Response post1(RequestSpecification request) {
        return request.when().post();
    }
}
