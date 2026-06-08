package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {
    private final SelenideElement emailField = $("[name=email]");
    private final SelenideElement passwordField = $("[name=password]");
    private final SelenideElement signInButton = $(byText("Sign in"));
    public LoginPage openPage() {
        open("https://app.qase.io/login");
        return this;
    }
    public LoginPage enterEmail(String email) {
        emailField.setValue(email);
        return this;
    }
    public LoginPage enterPassword(String password) {
        passwordField.setValue(password);
        return this;
    }
    public void clickSignIn() {
        signInButton.click();
    }
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
    }
    public final SelenideElement errorMessage = $(".mF0fFk");
    public final SelenideElement requiredFieldError = $(".Kkpqjk");
}
