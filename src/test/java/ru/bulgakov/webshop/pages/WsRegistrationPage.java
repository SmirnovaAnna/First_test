package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WsRegistrationPage {
    private final SelenideElement femaleGenderRadio = $("input#gender-female");
    private final SelenideElement  PageTitle = $("div.page-title");
    private final SelenideElement  firstNameInput = $("input#FirstName");
    private final SelenideElement  lastNameInput = $("input#LastName");
    private final SelenideElement  emailInput = $("input#Email");
    private final SelenideElement  passwordInput = $("input#Password");
    private final SelenideElement  confirmPasswordInput = $("input#ConfirmPassword");
    private final SelenideElement  submitRegistrationButton = $("input#register-button");
    private final SelenideElement  resultText = $("div.result");
    private final ElementsCollection headerLinks = $$("div.header-links ul li a");


    public WsRegistrationPage register(String firstName, String lastName, String email, String password) {

                selectFemaleGender()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(email)
                .enterPassword(password)
                .confirmPassword(password)
                .submitRegistration()
                .checkRegistrationCompleted();
                //.cheсkEmailIsShown(email);

        return this;
    }

    public WsRegistrationPage verifyRegistrationOpened(){
        PageTitle.shouldHave(text("Register"));
        return this;
    }

    public WsRegistrationPage selectFemaleGender(){
        femaleGenderRadio.click();
        return this;
    }
    public WsRegistrationPage enterFirstName(String firstName){
        firstNameInput.setValue(firstName);
        return this;
    }

    public WsRegistrationPage enterLastName(String lastName){
        lastNameInput.setValue(lastName);
        return this;
    }
    public WsRegistrationPage enterEmail(String email){
        emailInput.setValue(email);
        return this;
    }
    public WsRegistrationPage enterPassword(String password){
        passwordInput.setValue(password);
        return this;
    }
    public WsRegistrationPage confirmPassword(String password){
        confirmPasswordInput.setValue(password);
        return this;
    }
    public WsRegistrationPage submitRegistration(){
        submitRegistrationButton.click();
        return this;
    }
    public WsRegistrationPage checkRegistrationCompleted(){
        resultText.shouldHave(text("Your registration completed"));
        return this;
    }
    public WsRegistrationPage cheсkEmailIsShown(String email){
        headerLinks.get(0).shouldHave(text(email));
        return this;
    }
}
