package Test;

import adapters.ProjectAdapter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ProjectTest extends BaseTest {

    private String createdProjectCode; // запоминаем код созданного проекта

    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage()
                .login("karyz230921@gmail.com", "zUyP-xRm3DcxBte");
        $("h1").shouldHave(text("Projects"));
    }

    @Test
    public void checkCreateProject() {
        // Генерируем уникальный код и название (без пробелов и длиннее 10 символов)
        String uniqueCode = "PR" + System.currentTimeMillis();
        if (uniqueCode.length() > 10) {
            uniqueCode = uniqueCode.substring(0, 10);
        }
        String projectName = "Test Project " + uniqueCode;

        $(byText("Create new project")).click();
        $("#project-name").setValue(projectName);
        $("#project-code").setValue(uniqueCode);
        $(byText("Create project")).click();
        $(byText(projectName)).shouldBe(visible);
        createdProjectCode = uniqueCode;
    }

    @AfterMethod
    public void cleanup() {
        if (createdProjectCode != null) {
            ProjectAdapter.deleteProject(createdProjectCode);
            System.out.println("Cleaned up project: " + createdProjectCode);
        }
    }
}