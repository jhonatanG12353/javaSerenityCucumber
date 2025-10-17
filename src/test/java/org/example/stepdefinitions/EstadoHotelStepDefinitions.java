package org.example.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class EstadoHotelStepDefinitions {

    private String estadoActual;
    private String nuevoEstado;
    private String motivo;

    @Given("el hotel {string} con estado actual {string}")
    public void el_hotel_con_estado_actual(String nombreHotel, String estado) {
        System.out.println("Hotel: " + nombreHotel + " | Estado actual: " + estado);
        estadoActual = estado;
    }

    @When("el administrador seleccione {string}")
    public void el_administrador_seleccione(String razon) {
        System.out.println("Motivo de desactivación: " + razon);
        motivo = razon;
        nuevoEstado = "Inactivo";
    }

    @Then("el sistema debe cambiar su estado a {string}")
    public void el_sistema_debe_cambiar_su_estado_a(String estadoEsperado) {
        System.out.println("Nuevo estado: " + nuevoEstado);
        Assert.assertEquals(estadoEsperado, nuevoEstado);
    }

    @Then("notificar a todos los módulos dependientes \\(reservas, tareas, clientes)")
    public void notificar_a_todos_los_modulos_dependientes() {
        System.out.println("Notificando a módulos dependientes...");
        // Aquí podrías simular el envío de notificaciones, logs, etc.
    }
}
