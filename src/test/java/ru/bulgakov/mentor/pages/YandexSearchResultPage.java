package ru.bulgakov.mentor.pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import java.time.Duration;

public class YandexSearchResultPage {
    private final SelenideElement notNow = $(byText("Не сейчас"));
    private final SelenideElement buttonContinue = $$("button").findBy(text("Продолжить"));

    @Step("Закрыть всплывающие окна, если появились")
    public YandexSearchResultPage closePopupsIfAppeared() {
        Duration timeout = Duration.ofSeconds(3);
        if (notNow.is(visible, timeout)) notNow.click();
        if (buttonContinue.is(visible, timeout)) buttonContinue.click();
        return this;
    }

    @Step("Открыть ссылку на сайт: {host}")
    public YandexSearchResultPage openLink(String host) {
        $$("a[href*='" + host + "']")
                .filterBy(visible).first().click();
        return this;
    }
}

