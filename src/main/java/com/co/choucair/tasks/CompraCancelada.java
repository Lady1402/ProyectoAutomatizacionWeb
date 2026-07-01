package com.co.choucair.tasks;

import com.co.choucair.models.UserLoombokData;
import com.co.choucair.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompraCancelada implements Task {

    public CompraCancelada(){

    }

    public static CompraCancelada cancelarLaCompraDelProductoSeleccionado(){
        return Tasks.instrumented(CompraCancelada.class);
    }

    public static CompraCancelada seguirComprandoProductos(){
        return Tasks.instrumented(CompraCancelada.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_CHECKOUT, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_CHECKOUT));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_CANCEL,isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_CANCEL));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_CONTINUE_SHOPPING, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_CONTINUE_SHOPPING));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        actor.attemptsTo(
                WaitUntil.the(LoginPage.BTN_ADD_TO_CAR_OTRO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_ADD_TO_CAR_OTRO));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

}


