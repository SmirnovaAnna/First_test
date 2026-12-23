package ru.bulgakov.webshop.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.bulgakov.webshop.pages.WsRegistrationPage;
import ru.bulgakov.webshop.pages.WsWelcomePage;
import ru.bulgakov.webshop.pages.WsLoginPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static ru.bulgakov.webshop.config.Config.WEB_SHOP_REGISTRATION_URL;
import static ru.bulgakov.webshop.config.Config.WEB_SHOP_URL;

import net.datafaker.Faker;

public class LoginTest {
    private static final Faker faker = new Faker();
    private String email;
    private String password;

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

        System.out.println(1);



    }
}
