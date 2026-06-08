package adapters;

import dto.ProjectRequest;
import models.ProjectResponse;
import static adapters.ProjectAdapter.getAllProjects;

import static adapters.BaseAdapter.ok200;
import static adapters.BaseAdapter.spec;
import static io.restassured.RestAssured.given;

public class ProjectAdapter extends BaseAdapter {

    public static ProjectResponse createProject(ProjectRequest projectRequest) {

        return given()
                .spec(spec)
                .body(projectRequest)
                .log().all()
                .when()
                .post("/project")
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(ProjectResponse.class);
    }

    public static void deleteProject(String code) {
        given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .delete("/project/{code}")
                .then()
                .log().all()
                .spec(ok200);
    }

    public static ProjectResponse getAllProjects() {
        return given()
                .spec(spec)
                .queryParam("limit", 100)
                .queryParam("offset", 0)
                .log().all()
                .when()
                .get("/project")
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(ProjectResponse.class);
    }
}