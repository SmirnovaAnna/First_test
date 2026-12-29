package ru.bulgakov.webshop.test;

import io.qameta.allure.*;
import io.qameta.allure.Severity;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsRegistrationPage;
import ru.bulgakov.webshop.pages.WsWelcomePage;
import ru.bulgakov.webshop.pages.WsLoginPage;
import static com.codeborne.selenide.Selenide.*;
import static ru.bulgakov.webshop.config.Config.*;

import net.datafaker.Faker;

public class LoginTest extends TestBase {
    private static final Faker faker = new Faker();
    private String email;
    private String password;

    @Nested
    public class PositiveTests {
        @BeforeEach
        void beforeAll() {
            password = faker.harryPotter().character()+faker.number().positive();
            email = faker.internet().emailAddress();

            open (WEB_SHOP_REGISTRATION_URL, WsRegistrationPage.class)
                    .register(
                            faker.name().firstName(),
                            faker.name().lastName(),
                            email,
                            password);
            //WsRegistrationPage.checkEmailIsShown(email);
            new WsLoginPage().checkUserLoggedIn(email);

            clearBrowserCookies();
            clearBrowserLocalStorage();

        }


        @Test

        @DisplayName("Вход под логином и паролем зарег. пользователя")
        @Severity(SeverityLevel.BLOCKER)
        @Owner("a.smirnova")
        @Link(name = "TASK-120", url = "https://...")
        @Epic("Авторизация")
        @Feature("Авторизация")
        @Story("Авторизация уже существующего пользователя")
        @Tag("positive")
        void successLoginTest(){

            open (WEB_SHOP_URL, WsWelcomePage.class);
            new WsLoginPage()
                    .openLoginPage()
                    .checkLoginPageOpened()
                    .enterEmail(email)
                    .enterPassword(password)
                    .checkRememberMe()
                    .submitLogin()
                    .checkUserLoggedIn(email);
        }
    }

    @ParameterizedTest(name = "Авторизация с невалидным email: {0}")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("a.smirnova")
    @Link(name = "TASK-121", url = "https://...")
    @CsvFileSource (resources = "/email.csv")
    void invalidEmailLoginTest(String email){
        open (WEB_SHOP_LOGIN_URL, WsLoginPage.class);
        new WsLoginPage()
                .enterEmail(email)
                .enterPassword("password")
                .verifyEmailValidationErrorAppear()
                .submitLogin();
    }
}


