package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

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

    public WsCartPage openComputersCategory(){
        topMenuLinks.get(1).hover();
        return this;
    }
    public WsCartPage openDesktopsCategory() {
        desktopsLink.click();
        return this;
    }

    public WsCartPage openFirstProduct() {
        productCards.get(0).click();
        return this;
    }

    public String getItemName() {
        return itemName.getText();
    }

    public String getItemPrice() {
        return itemPrice.getText();
    }

    public WsCartPage selectProcessor(int index) {
        $$("dl dd ul").get(0).$$("li input").get(index).click();
        return this;
    }

    public WsCartPage setQuantity(String quantity) {
        qtyInput.setValue(quantity);
        return this;
    }

    public WsCartPage addToCart() {
        addToCartButton.click();
        successBar.shouldBe(visible);
        return this;
    }

    public WsCartPage checkCartQuantity(String quantity) {
        cartQty.shouldHave(text("(" + quantity + ")"));
        return this;
    }

    public WsCartPage openCart() {
        cartLink.click();
        return this;
    }

    public WsCartPage checkProductNameInCart(String name) {
        cartProductName.shouldHave(text(name));
        return this;
    }

    public String getItemQuantityInCart() {
        return cartQtyInput.getAttribute("value");
    }

    public WsCartPage checkSubtotal(String subtotal) {
        cartSubtotal.shouldHave(text(subtotal));
        return this;
    }

    public String getCartUnitPrice() {
        return cartUnitPrice.getText();
    }
}
