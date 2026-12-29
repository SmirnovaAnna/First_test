package ru.bulgakov.webshop.test;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import net.datafaker.Faker;
import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.steps.AuthSteps;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bulgakov.webshop.config.Config.WEB_SHOP_URL;
import ru.bulgakov.webshop.pages.WsCartPage;

public class CartTest extends TestBase {
    private static final Faker faker = new Faker();
    private final AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    void beforeEach() {
        authSteps.registerNewUser();

    }

    @DisplayName("Добавление продукта в корзину")
    @Tag("cart")
    @Tag("positive")
    @Severity(SeverityLevel.BLOCKER)
    @Owner("a.smirnova")
    @Link(name = "TASK-122", url = "https://...")
    @Test
    void addItemToCardTest()
    {
        open (WEB_SHOP_URL, WsCartPage.class);
        WsCartPage page = new WsCartPage()
                .openComputersCategory()
                .openDesktopsCategory()
                .openFirstProduct()
                .selectProcessor(0); //// index 0 = slow, 1 = medium, 2 = fast
        String itemName =page.getItemName();
        String itemPrice =page.getItemPrice();
        String itemQuantity = "2";

        page.setQuantity(itemQuantity)
                .addToCart()
                .checkCartQuantity(itemQuantity)
                .openCart()
                .checkProductNameInCart(itemName);

        String itemQuantityInCart = page.getItemQuantityInCart();
        assertEquals(itemQuantity, itemQuantityInCart);

        String unitPrice = page.getCartUnitPrice();

        String expectedSubtotal = String.format(java.util.Locale.US, "%.2f",
                Float.parseFloat(unitPrice) * Float.parseFloat(itemQuantity));
        page.checkSubtotal(expectedSubtotal);

    }
}
