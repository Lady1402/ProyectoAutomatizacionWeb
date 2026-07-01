package com.co.choucair.runners;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/CompraExitosaSteps.feature",
        glue = "com.co.choucair.stepdefinitions",
        tags = "@CompraDeProductos",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CompraExitosa {
    public CompraExitosa(){
    }
}
