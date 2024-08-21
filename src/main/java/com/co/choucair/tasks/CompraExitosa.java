package com.co.choucair.tasks;

import com.co.choucair.models.UserLoombokData;
import com.co.choucair.userinterfaces.LoginPage;
import com.co.choucair.userinterfaces.SerenityLoginPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Login implements Task {

    UserLoombokData userLoombokData;

    public Login(UserLoombokData userLoombokData) {
        this.userLoombokData = userLoombokData;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
          actor.attemptsTo(
                WaitUntil.the(LoginPage.TXT_USER, isVisible()).forNoMoreThan(10).seconds(),
                SendKeys.of("standard_user").into(LoginPage.TXT_USER),
                WaitUntil.the(LoginPage.TXT_PASS, isVisible()).forNoMoreThan(10).seconds(),
                SendKeys.of("secret_sauce").into(LoginPage.TXT_PASS),
                Click.on(LoginPage.BTN_SUBMIT)
        );
    }
    public static Login onTheSite(UserLoombokData userLoombokData){
        return Instrumented.instanceOf(Login.class).withProperties(userLoombokData);
    }
}
