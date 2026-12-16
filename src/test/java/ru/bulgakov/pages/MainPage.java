package ru.bulgakov.pages;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {
    private final SelenideElement searchAutoTest = $("#searchInput");
    private final SelenideElement searchSuggestion = $$(".cdx-menu-item").findBy(text("Автоматизированное тестирование"));
    private final SelenideElement checkHeading = $("h1#firstHeading");

    public MainPage search(String query) {
        $("#searchInput").setValue(query);
        return this;
    }
    public WikipediaArticlePage chooseSuggestion(String title) {
        $$(".cdx-menu-item").filterBy(text(title)).first().click();
      return new WikipediaArticlePage();

    }
}