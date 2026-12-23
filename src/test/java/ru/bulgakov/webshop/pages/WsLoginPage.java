package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WsLoginPage {
    private final SelenideElement loginButton =  $("a.ico-login");
    private final SelenideElement SignInText = $("div.page-title h1");
    private final SelenideElement emailInput = $("input#Email");
    private final SelenideElement passwordInput = $("input#Password");
    private final SelenideElement rememberMeInput = $("input#RememberMe");
    private final SelenideElement submitLoginButton = $("input.login-button");
    private final SelenideElement accountLink = $("a.account");

    public WsLoginPage openLoginPage () {
        loginButton.click();
        return this;
    }

    public WsLoginPage checkLoginPageOpened () {
        SignInText.shouldHave(text("Welcome, Please Sign In!"));
        return this;
    }

    public WsLoginPage enterEmail(String email){
        emailInput.setValue(email);
        return this;
    }
    public WsLoginPage enterPassword(String password){
        passwordInput.setValue(password);
        return this;
    }
    public WsLoginPage checkRememberMe(){
        rememberMeInput.click();
        return this;
    }
    public WsLoginPage submitLogin(){
        submitLoginButton.click();
        return this;
    }
    public WsLoginPage checkUserLoggedIn(String email){
        accountLink.shouldHave(text(email));
        return this;
    }

}


