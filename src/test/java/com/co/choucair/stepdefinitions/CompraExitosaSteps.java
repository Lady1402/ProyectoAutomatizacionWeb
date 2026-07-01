package com.co.choucair.stepdefinitions;

import com.co.choucair.tasks.CompraExitosa;
import com.co.choucair.tasks.FinalizaCompra;
import com.co.choucair.tasks.SeleccionaCarrito;
import com.co.choucair.tasks.SeleccionaProductos;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actors.OnStage;

public class CompraExitosaSteps {

    @And("selecciona los productos")
    public void SeleccionaLosProductos() {
        OnStage.theActorInTheSpotlight().attemptsTo
                (SeleccionaProductos.escogeProducto());
    }

   @Then("selecciona boton de carrito")
    public void seleccionaBotonDeCarrito() {
         OnStage.theActorInTheSpotlight().attemptsTo
                 (SeleccionaCarrito.verCarritoDeCompras());
    }

    @And("ingresa información de envio")
    public void ingresaInformacionDeEnvio(){
        OnStage.theActorInTheSpotlight().attemptsTo
                (CompraExitosa.digitaInformacionDeEnvio());
    }

    @And("finaliza la compra y retorna al home")
    public void finalizaLaCompraYRetornaAlHome() {
        OnStage.theActorInTheSpotlight().attemptsTo
                (FinalizaCompra.finalizaCompraYRetornaAlHome());
    }
}
