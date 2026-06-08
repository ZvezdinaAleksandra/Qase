package Test;

import adapters.ProjectAdapter;
import dto.ProjectRequest;
import models.ProjectResponse;
import org.testng.annotations.Test;

import java.util.UUID;

import static adapters.ProjectAdapter.createProject;
import static adapters.ProjectAdapter.getAllProjects;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectApiTest {

    @Test
    public void fullProjectFlowTest() {
        String rawCode = "PR" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        if (rawCode.length() > 10) {
            rawCode = rawCode.substring(0, 10);
        }
        ProjectRequest request = ProjectRequest.builder()
                .title("My Project")
                .code(rawCode)
                .description("Test")
                .access("all")
                .group("test")
                .build();
        ProjectResponse createResponse = createProject(request);
        assertTrue(createResponse.getStatus(), "Project creation failed");
        String actualCode = createResponse.getResult().getCode();
        assertEquals(actualCode, rawCode.toUpperCase(), "Project code mismatch");
        ProjectResponse getResponse = getAllProjects();
        assertTrue(getResponse.getStatus(), "Get all projects failed");

        boolean exists = getResponse.getResult()
                .getEntities()
                .stream()
                .anyMatch(e -> e.getCode().equals(actualCode));
        assertTrue(exists, "Created project not found in list");

        ProjectAdapter.deleteProject(actualCode);
    }
}