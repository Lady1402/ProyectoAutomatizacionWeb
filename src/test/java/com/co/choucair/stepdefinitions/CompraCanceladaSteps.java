package com.co.choucair.stepdefinitions;


import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.actors.OnStage;
import com.co.choucair.tasks.CompraCancelada;

public class CompraCanceladaSteps {

    @And("selecciona checkout y cancela la compra")
    public void seleccionacheckoutycancelaLaCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo
                (CompraCancelada.cancelarLaCompraDelProductoSeleccionado());

    }

    @And("continua la compra")
    public void continuaLaCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo
                (CompraCancelada.seguirComprandoProductos());
    }
}


