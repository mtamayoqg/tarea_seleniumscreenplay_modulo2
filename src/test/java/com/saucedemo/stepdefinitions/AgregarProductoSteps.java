package com.saucedemo.stepdefinitions;

import com.saucedemo.questions.CantidadProductosCarrito;
import com.saucedemo.questions.ProductoEnCarrito;
import com.saucedemo.tasks.AbrirCarrito;
import com.saucedemo.tasks.AbrirPagina;
import com.saucedemo.tasks.AgregarProducto;
import com.saucedemo.tasks.IniciarSesion;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class AgregarProductoSteps {
    @Dado("que el usuario ha iniciado sesión con el usuario {string} y la contraseña {string}")
    public void queElUsuarioHaIniciadoSesion(String usuario, String password) {

        OnStage.theActorCalled("Miguel")
                .wasAbleTo(
                        AbrirPagina.saucedemo(),
                        IniciarSesion.conCredenciales(usuario, password)
                );

    }

    @Cuando("agrega el producto {string}")
    public void agregaElProducto(String producto) {

        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        AgregarProducto.llamado(producto)
                );

    }
    @Cuando("abre el carrito de compras")
    public void abreElCarritoDeCompras() {

        OnStage.theActorInTheSpotlight()
            .attemptsTo(
                    AbrirCarrito.ahora()
            );

    }
    @Entonces("debe visualizar el producto {string}")
    public void debeVisualizarElProducto(String productoEsperado) {

        OnStage.theActorInTheSpotlight()
                .should(
                        seeThat(    
                                ProductoEnCarrito.es(),
                                equalTo(productoEsperado)
                        )
                );

    }

    @Entonces("el carrito debe contener {int} producto")
    public void elCarritoDebeContenerProducto(int cantidadEsperada) {

        OnStage.theActorInTheSpotlight()
                .should(
                        seeThat(
                                CantidadProductosCarrito.es(),
                                equalTo(String.valueOf(cantidadEsperada))
                        )
                );

    }
}
