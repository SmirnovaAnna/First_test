package ru.bulgakov.mentor.pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class YandexSearchPage {
    private final SelenideElement searchInput = $("#text");
    private final SelenideElement submitButton = $("[type=submit]");

    @Step("Ввести поисковый запрос: {query}")
    public YandexSearchPage search (String query){
        searchInput.shouldBe(visible).setValue(query);
        return this;
    }

    @Step("Нажать кнопку «Найти»")
    public YandexSearchResultPage submit (){
        submitButton.shouldBe(visible).click();
        return new YandexSearchResultPage();
    }
}