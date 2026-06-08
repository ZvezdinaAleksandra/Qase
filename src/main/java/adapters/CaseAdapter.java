package adapters;

import dto.CaseRequest;
import models.CaseResponse;

import static io.restassured.RestAssured.given;

public class CaseAdapter extends BaseAdapter {

    public static CaseResponse createCase(CaseRequest caseRequest, String projectCode) {

        return given()
                .spec(spec)
                .pathParam("code", projectCode)
                .body(caseRequest)
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(CaseResponse.class);
    }

    public static void deleteCase(String projectCode, String caseId) {

        given()
                .spec(spec)
                .pathParam("code", projectCode)
                .pathParam("id", caseId)
                .log().all()
                .when()
                .delete("/case/{code}/{id}")
                .then()
                .log().all()
                .spec(ok200);
    }
    public static CaseResponse getCase(String projectCode, String caseId) {
        return given()
                .spec(spec)
                .pathParam("code", projectCode)
                .pathParam("id", caseId)
                .log().all()
                .when()
                .get("/case/{code}/{id}")
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(CaseResponse.class);
    }
}
