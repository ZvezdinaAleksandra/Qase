package Test;

import adapters.CaseAdapter;
import dto.CaseRequest;
import dto.Step;
import models.CaseResponse;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;

public class CaseApiTest {
    private static final String PROJECT_CODE = "NOPO";
    @Test
    public void createCaseTest() {
        CaseRequest request = CaseRequest.builder()
                .title("Login form works with valid credentials")
                .description("User should be able to log in using correct email and password")
                .preconditions("User is registered in the system")
                .postconditions("User is redirected to dashboard")
                .severity(3).priority(2).type(1).layer(2)
                .is_flaky(1)
                .steps_type("classic")
                .steps(List.of(
                        Step.builder().action("Open login page").expected_result("Login page is displayed").build(),
                        Step.builder().action("Enter valid email and password").expected_result("Fields accept input").data("test.user@mail.com / Password123").build(),
                        Step.builder().action("Click Login button").expected_result("User is redirected to dashboard").build()
                ))
                .tags(List.of("login"))
                .build();
        CaseResponse response = CaseAdapter.createCase(request, PROJECT_CODE);
        assertTrue(response.getStatus(), "Case creation failed");
        Integer caseId = response.getResult().getId();
        System.out.println("Created case ID: " + caseId);

        CaseAdapter.deleteCase(PROJECT_CODE, caseId.toString());
        System.out.println("Case deleted successfully");
    }
}