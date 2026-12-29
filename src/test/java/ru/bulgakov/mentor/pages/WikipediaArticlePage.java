package ru.bulgakov.mentor.pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;


public class WikipediaArticlePage {
    @Step("Проверить заголовок статьи: {title}")
    public WikipediaArticlePage checkTitle(String title) {
        $("h1#firstHeading").shouldHave(text(title));
        return this;
    }
}