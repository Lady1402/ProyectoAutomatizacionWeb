package com.co.choucair.stepdefinitions;


import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.actors.OnStage;

public class CompraCancelada {

   /* @And("selecciona los productos")
    public void SeleccionaLosProductos() {
        OnStage.theActorInTheSpotlight().attemptsTo
                (CompraCancelada.cancelarLaCompraDelProductoSeleccionado());
    }*/

    @And("cancela la compra")
    public void cancelaLaCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo
                (com.co.choucair.tasks.CompraCancelada.cancelarLaCompraDelProductoSeleccionado());

    }

    @And("continua la compra")
    public void continuaLaCompra() {
    }
}


