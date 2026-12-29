package ru.bulgakov.webshop.test;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.*;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsWelcomePage;


import static com.codeborne.selenide.Selenide.*;

public class RegistrationTest extends TestBase {
    private static final Faker faker = new Faker();


    @DisplayName("Регистрация нового пользователя")
    @Test
    @Owner("a.smirnova")
    @Tag("positive")
    @Severity(SeverityLevel.CRITICAL)
    @Epic("Авторизация")
    @Feature("Регистрация")
    @Story("Регистрация нового пользователя")
    @Link("TASK-120")
    @Description("Создаем нового пользователя со случайными данными через интерфейс")


    void registrationTest ()
    {

        String password = faker.harryPotter().character()+faker.number().positive();
        String email = faker.internet().emailAddress();

        open ("https://demowebshop.tricentis.com/");
        new WsWelcomePage()
                .openRegistration()
                .verifyRegistrationOpened()
                .selectFemaleGender()
                .enterFirstName(faker.name().firstName())
                .enterLastName(faker.name().lastName())
                .enterEmail(email)
                .enterPassword(password)
                .confirmPassword(password)
                .submitRegistration()
                .checkRegistrationCompleted()
                .cheсkEmailIsShown(email);

    }
}


