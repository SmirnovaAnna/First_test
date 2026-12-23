package ru.bulgakov.mentor.pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class WikipediaArticlePage {
    public WikipediaArticlePage checkTitle(String title) {
        $("h1#firstHeading").shouldHave(text(title));
        return this;
    }
}