package ru.bulgakov.mentor.qa;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.*;
import com.codeborne.selenide.Configuration;
import ru.bulgakov.mentor.pages.WelcomePage;
import ru.bulgakov.mentor.pages.YandexSearchPage;
import ru.bulgakov.mentor.pages.MainPage;
//import org.junit.jupiter.api.AfterEach;
import ru.bulgakov.webshop.TestBase;

public class SearchTest extends TestBase{
    /* @AfterEach
    void tearDown() {
        closeWebDriver();
    }*/
    // проверка цены

    @Test
    @DisplayName("Проверить, что цена обучения 47 000 р")
    @Severity(SeverityLevel.NORMAL)
    @Owner("a.smirnova")
    @Link(name = "TASK-123", url = "https://...")
    @Tag("POSITIVE")
    void mentoringPriceShouldBe47000Test() {
        //Тест-кейс - проверить, что предоплата 47 000 р
        Configuration.timeout = 4000;
        open("https://ya.ru/", YandexSearchPage.class)
                .search("bulgakov qa")
                .submit()
                .closePopupsIfAppeared()
                .openLink("ivanbulgakovqa.ru");
        switchTo().window(1);

        new WelcomePage()
                .clickPrice()
                .checkPageIsLoaded()
                .checkPrice("₽ 47 000.00");


    }
    //для Википедии
    @DisplayName("Поиск в Википедии")
    @Severity(SeverityLevel.NORMAL)
    @Owner("a.smirnova")
    @Link(name = "TASK-124", url = "https://...")
    @Test
    void wikipediaArticleShouldOpenFromYandex ()
    {
        /*
         * Тест - кейс
         * 1. Открыть поисковик (Яндекс)
         * 2. Ввести данные сайта Википедия
         * 3. Нажать кнопку Поиск
         * 4. Найти нужный сайт, кликнуть на него
         * 5. В поисковую строку ввести Автоматизированное тестирование
         * 6. В выпадающем списке выбрать нужную строку
         * 7. Проверить, что загрузилась нужная статья
         */
        open("https://ya.ru/", YandexSearchPage.class)
                .search("Википедия")
                .submit()
                .closePopupsIfAppeared()
                .openLink("ru.wikipedia.org");
        switchTo().window(1);

        new MainPage()
                .search("Автоматизированное тестирование") // <-- добавили ввод текста
                .chooseSuggestion("Автоматизированное тестирование")
                .checkTitle("Автоматизированное тестирование");

    }
}

