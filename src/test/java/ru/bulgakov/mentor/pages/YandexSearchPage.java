package ru.bulgakov.mentor.pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class YandexSearchPage {
    private final SelenideElement searchInput = $("#text");
    private final SelenideElement submitButton = $("[type=submit]");

    public YandexSearchPage search (String query){
        searchInput.shouldBe(visible).setValue(query);
        return this;
    }

    public YandexSearchResultPage submit (){
        submitButton.shouldBe(visible).click();
        return new YandexSearchResultPage();
    }
}
