package com.saucedemo.stepdefinitions;

import com.saucedemo.questions.TituloProductos;
import com.saucedemo.tasks.AbrirPagina;
import com.saucedemo.tasks.IniciarSesion;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginSteps {

    // private final Actor usuario = Actor.named("Miguel");

    @Dado("que el usuario se encuentra en la página de inicio")
    public void queElUsuarioSeEncuentraEnLaPaginaDeInicio() {

        OnStage.theActorCalled("Miguel")
            .wasAbleTo(
                AbrirPagina.saucedemo()
            );
    }

    @Cuando("inicia sesión con el usuario {string} y la contraseña {string}")
    public void iniciaSesion(String usuarioLogin, String password) {

        OnStage.theActorInTheSpotlight()
            .attemptsTo(
                IniciarSesion.conCredenciales(usuarioLogin, password)
            );
    }

    @Entonces("debe mostrarse el título {string}")
    public void debeMostrarseElTitulo(String tituloEsperado) {

        OnStage.theActorInTheSpotlight()
            .should(
                seeThat(
                    TituloProductos.es(),
                    equalTo(tituloEsperado)
                )
            );

    }

}