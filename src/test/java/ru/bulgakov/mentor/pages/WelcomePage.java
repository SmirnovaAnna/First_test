package ru.bulgakov.mentor.pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Condition.visible;


public class WelcomePage {
    private final SelenideElement lastMenuItem = $("a[href='#cost']");
    private final SelenideElement trainingLink = $("a[href='#zeropopup']");
    private final SelenideElement goToPaymentButton = $(byText("Бегу оплачивать"));

    @Step("Перейти на страницу оплаты обучения")
    public PaymentPage clickPrice() {
        lastMenuItem.shouldBe(visible).click();
        trainingLink.shouldBe(visible).click();
        goToPaymentButton.shouldBe(visible).click();
        switchTo().window(2); // Переключение на вкладку с оплатой
        return new PaymentPage();
    }
}