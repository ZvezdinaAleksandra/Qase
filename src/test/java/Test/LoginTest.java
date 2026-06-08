package Test;

import org.testng.annotations.Test;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginTest extends BaseTest {
    @Test
    public void checkCreateProject() {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage()
                .login("karyz230921@gmail.com", "zUyP-xRm3DcxBte");
        $("h1").shouldHave(text("Projects"));
    }
    @Test
    public void checkLoginWithWrongPassword() {
        LoginPage loginPage = new LoginPage();

        loginPage.openPage()
                .login("karyz230921@gmail.com", "AbsoluteWrongPassword123!");
        loginPage.errorMessage.shouldBe(visible)
                .shouldHave(text("These credentials do not match our records."));
    }
    @Test
    public void checkLoginWithInvalidEmail() {
        LoginPage loginPage = new LoginPage();

        loginPage.openPage()
                .login("karyz230921_not_email", "zUyP-xRm3DcxBte");
        loginPage.errorMessage.shouldBe(visible)
                .shouldHave(text("Value 'karyz230921_not_email' does not match format email of type string"));
    }
    @Test
    public void checkLoginWithEmptyFields() {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage.clickSignIn();
        loginPage.requiredFieldError.shouldBe(visible)
                .shouldHave(text("This field is required"));
    }
}
