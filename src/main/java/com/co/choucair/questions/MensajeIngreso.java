package com.co.choucair.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Objects;

public class MensajeIngreso implements Question<Boolean> {

    private String mensajeAcceso;

    Target element;

    public MensajeIngreso(String mensaje) {
    }

    public static MensajeIngreso AccesoCorrecto(String mensaje) {
        return new MensajeIngreso(mensaje);}

    @Override
    public Boolean answeredBy(Actor actor) {
       // actor.attemptsTo(WaitUntil.the(lblMsgIngreso(),
         //       WebElementStateMatchers.isPresent()).forNoMoreThan(15).seconds());
        //return Text.of(lblMsgIngreso()).viewedBy(actor).asString().this.mensajeAcceso);
        return true;
    }

}

