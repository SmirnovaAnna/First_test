package ru.bulgakov.mentor.pages;
import io.qameta.allure.Step;

import java.time.Duration;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class PaymentPage {
    @Step("Проверить, что на странице есть текст Трудоустройство")
    public PaymentPage checkPageIsLoaded() {
        $("body").shouldHave(text("Трудоустройство"), Duration.ofSeconds(20));
        return this;
    }

    @Step("Проверить цену")
    public PaymentPage checkPrice(String expectedPrice) {
        $$("h3[class*='price']").filterBy(visible).first().shouldHave(exactText(expectedPrice));
        return this;
    }
}