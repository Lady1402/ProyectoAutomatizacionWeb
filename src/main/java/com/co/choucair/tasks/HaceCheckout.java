package com.co.choucair.tasks;

import com.co.choucair.models.UserLoombokData;
import com.co.choucair.userinterfaces.LoginPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompraExitosa implements Task {

    UserLoombokData userLoombokData;

    public CompraExitosa() {

    }

    @Override
    public <T extends Actor> void performAs(T actor) {
          actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_ADD_TO_CAR, isVisible()).forNoMoreThan(10).seconds(),
                  Click.on(LoginPage.BTN_ADD_TO_CAR),
                  WaitUntil.the(LoginPage.BTN_CAR, isVisible()).forNoMoreThan(10).seconds(),
                  Click.on(LoginPage.BTN_CAR),
                  WaitUntil.the(LoginPage.BTN_CHECKOUT, isVisible()).forNoMoreThan(10).seconds(),
                  Click.on(LoginPage.BTN_CHECKOUT),
                  WaitUntil.the(LoginPage.TEXTBOXFIRSTNAME, isVisible()).forNoMoreThan(10).seconds(),
                  SendKeys.of("Alejandra").into(LoginPage.TEXTBOXFIRSTNAME),
                  WaitUntil.the(LoginPage.TEXTBOXLASTNAME, isVisible()).forNoMoreThan(10).seconds(),
                  SendKeys.of("Morales").into(LoginPage.TEXTBOXLASTNAME),
                  WaitUntil.the(LoginPage.TEXTBOXPOSTALCODE, isVisible()).forNoMoreThan(10).seconds(),
                  SendKeys.of("Calle 81 20 32").into(LoginPage.TEXTBOXPOSTALCODE),
                  WaitUntil.the(LoginPage.BTN_CONTINUE, isVisible()).forNoMoreThan(10).seconds(),
                  Click.on(LoginPage.BTN_CONTINUE),
                  WaitUntil.the(LoginPage.BTN_FINISSH, isVisible()).forNoMoreThan(10).seconds(),
                  Click.on(LoginPage.BTN_FINISSH),
                  WaitUntil.the(LoginPage.BTN_BACK_HOME, isVisible()).forNoMoreThan(10).seconds(),
                  Click.on(LoginPage.BTN_BACK_HOME)
        );
          /*
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                Click.on(LoginPage.BTN_CAR)
        );
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                Click.on(LoginPage.BTN_CHECKOUT)
        );*/
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public static CompraExitosa onTheSite(UserLoombokData userLoombokData){
        return Instrumented.instanceOf(CompraExitosa.class).withProperties(userLoombokData);
    }
}
