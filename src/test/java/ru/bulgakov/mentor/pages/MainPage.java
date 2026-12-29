package ru.bulgakov.mentor.pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {
    private final SelenideElement searchAutoTest = $("#searchInput");
    private final SelenideElement searchSuggestion = $$(".cdx-menu-item").findBy(text("Автоматизированное тестирование"));
    private final SelenideElement checkHeading = $("h1#firstHeading");

    @Step("Ввести в поисковую строку: {query}")
    public MainPage search(String query) {
        $("#searchInput").setValue(query);
        return this;
    }
    @Step("Выбрать подсказку в выпадающем списке: {title}")
    public WikipediaArticlePage chooseSuggestion(String title) {
        $$(".cdx-menu-item").filterBy(text(title)).first().click();
        return new WikipediaArticlePage();

    }
}