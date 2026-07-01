package com.co.choucair.tasks;

import com.co.choucair.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FinalizaCompra implements Task {

    public FinalizaCompra() {

    }

    public static FinalizaCompra finalizaCompraYRetornaAlHome(){
        return Tasks.instrumented(FinalizaCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_FINISSH, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_FINISSH));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_BACK_HOME, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_BACK_HOME)
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
