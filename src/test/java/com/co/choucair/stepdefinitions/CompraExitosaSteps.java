package com.co.choucair.stepdefinitions;

import com.co.choucair.models.UserLoombokData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.Performable;

public class CompraExitosa {
    
    @And("El usuario selecciona los productos")
    public void elUsuarioSeleccionaLosProductos() {
        CompraExitosa DatabaseAdministrator = new CompraExitosa();
        OnStage.theActorInTheSpotlight().attemptsTo((Performable) DatabaseAdministrator);
    }

   /*  @Then("selecciona boton de carrito")
    public void seleccionaBotonDeCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(VerCarritoCompra.verCarritoDeCompras());
    }

   @And("ingresa información de envio")
    public void ingresaInformacionDeEnvio((List<DataCheckout> informacionPersonal) throws DatosIncompletos {
        OnStage.theActorInTheSpotlight().attemptsTo(HacerCheckout.ingresarDatosPersonales(informacionPersonal.get(0)));
    }

    @And("finaliza la compra")
    public void finalizaLaCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo(FinalizaCompra.Finalizando());
    }*/
}
