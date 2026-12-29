package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WsCartPage {
    private final ElementsCollection  topMenuLinks = $$("ul.top-menu li a");
    private final SelenideElement desktopsLink = $(byText("Desktops"));
    private final ElementsCollection productCards = $$("div.product-grid div");
    private final SelenideElement itemName = $("[itemprop=name]");
    private final SelenideElement itemPrice = $("[itemprop=price]");
    private final SelenideElement qtyInput = $("input.qty-input");
    private final SelenideElement addToCartButton = $("input.add-to-cart-button");
    private final SelenideElement successBar = $("div.bar-notification.success");
    private final SelenideElement cartQty = $("span.cart-qty");
    private final SelenideElement cartLink = $("a.ico-cart");
    private final SelenideElement cartProductName = $("a.product-name");
    private final SelenideElement cartQtyInput = $("input.qty-input");
    private final SelenideElement cartSubtotal = $("span.product-subtotal");
    private final SelenideElement cartUnitPrice = $("td.unit-price");

    @Step("Навести курсор на категорию «Компьютеры»")
    public WsCartPage openComputersCategory(){
        topMenuLinks.get(1).hover();
        return this;
    }

    @Step("Открыть категорию «Desktop»")
    public WsCartPage openDesktopsCategory() {
        desktopsLink.click();
        return this;
    }

    @Step("Открыть первый товар в списке")
    public WsCartPage openFirstProduct() {
        productCards.get(0).click();
        return this;
    }

    @Step("Получить название товара")
    public String getItemName() {
        return itemName.getText();
    }

    @Step("Получить цену товара")
    public String getItemPrice() {
        return itemPrice.getText();
    }

    @Step("Выбрать процессор с индексом {index}")
    public WsCartPage selectProcessor(int index) {
        $$("dl dd ul").get(0).$$("li input").get(index).click();
        return this;
    }

    @Step("Установить количество: {quantity}")
    public WsCartPage setQuantity(String quantity) {
        qtyInput.setValue(quantity);
        return this;
    }

    @Step("Добавить товар в корзину")
    public WsCartPage addToCart() {
        addToCartButton.click();
        successBar.shouldBe(visible);
        return this;
    }

    @Step("Проверить количество в корзине: {quantity}")
    public WsCartPage checkCartQuantity(String quantity) {
        cartQty.shouldHave(text("(" + quantity + ")"));
        return this;
    }

    @Step("Открыть корзину")
    public WsCartPage openCart() {
        cartLink.click();
        return this;
    }

    @Step("Проверить название товара в корзине: {name}")
    public WsCartPage checkProductNameInCart(String name) {
        cartProductName.shouldHave(text(name));
        return this;
    }

    @Step("Получить количество товара в корзине")
    public String getItemQuantityInCart() {
        return cartQtyInput.getAttribute("value");
    }

    @Step("Проверить сумму: {subtotal}")
    public WsCartPage checkSubtotal(String subtotal) {
        cartSubtotal.shouldHave(text(subtotal));
        return this;
    }

    @Step("Получить цену за единицу товара в корзине")
    public String getCartUnitPrice() {
        return cartUnitPrice.getText();
    }
}
