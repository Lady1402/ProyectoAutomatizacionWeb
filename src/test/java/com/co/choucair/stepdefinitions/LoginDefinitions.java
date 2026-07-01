package com.co.choucair.stepdefinitions;

import com.co.choucair.models.UserLoombokData;
import com.co.choucair.tasks.Login;
import com.co.choucair.tasks.Logout;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;

import static com.co.choucair.utils.GlobalData.ACTOR;
import static com.co.choucair.utils.GlobalData.URL;

public class LoginDefinitions {

    @Given("Que el usuario se encuentra en la pagina de inicio de sesión")
    public void queElUsuarioSeEncuentraEnLaPaginaDeInicioDeSesion() {
        OnStage.theActorCalled(ACTOR).wasAbleTo(Open.url(URL)); }

    @When("El usuario ingresa sus datos")
    public void elUsuarioIngresaSusDatos(DataTable dataTable) {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Login.onTheSite(UserLoombokData.setData(dataTable).get(0)));
    }

    @Then("el usuario genera el logout")
    public void elUsuarioGeneraElLogout() {
        Logout logout = new Logout();
        OnStage.theActorInTheSpotlight().attemptsTo(
                logout);
    }
}
