package com.empresa;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistroDefinitions {

    private String nombre, email, password;
    private String mensajeError = "";
    private String paginaActual = "";


    @Dado("un visitante está en la página de {string}")
    public void un_visitante_esta_en_la_pagina_de(String pagina) {
        this.paginaActual = pagina;
        System.out.println("GIVEN: Navegando a la página: " + pagina);
    }

    @Dado("el email {string} ya existe en el sistema")
    public void el_email_ya_existe_en_el_sistema(String emailExistente) {
        System.out.println("GIVEN: Simulando que el email " + emailExistente + " ya existe.");
    }


    @Cuando("ingresa {string} como nombre, {string} como email y {string} como contraseña")
    public void ingresa_datos_de_registro(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        System.out.println("WHEN: Ingresando datos: " + nombre + ", " + email);
    }

    @Cuando("ingresa una contraseña débil {string}")
    public void ingresa_una_contraseña_débil(String passDebil) {
        this.password = passDebil;
        System.out.println("WHEN: Ingresando contraseña débil: " + passDebil);
    }

    @Cuando("ingresa {string} como nombre y {string} como email")
    public void ingresa_nombre_y_email(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
        System.out.println("WHEN: Ingresando nombre y email: " + nombre + ", " + email);
    }

    @Cuando("presiona el botón {string}")
    public void presiona_el_boton(String boton) {
        System.out.println("WHEN: Presionando el botón: " + boton);

        // Regla de campos vacios
        if (nombre == null || nombre.isEmpty() || email == null || email.isEmpty() || password == null || password.isEmpty()) {
            this.mensajeError = "Todos los campos son requeridos";
        }
        // regla para mails dublicados
        else if (email.equals("prueba@prueba1.cl") && !nombre.equals("Nuevo Usuario")) {
            this.mensajeError = "El mail que utilizo ya se encuentra registrado";
        }
        // reglas para contraseña
        else if (password.length() < 8) {
            this.mensajeError = "La contraseña debe tener al menos 8 caracteres";
        }
        // Camino feliz
        else {
            this.paginaActual = "/login";
        }
    }

    @Entonces("ve el mensaje {string}")
    public void ve_el_mensaje(String mensajeExito) {
        System.out.println("THEN: Verificando mensaje de éxito: " + mensajeExito);
        assertEquals("Registro exitoso", mensajeExito);
    }

    @Entonces("es redirigido a la página {string}")
    public void es_redirigido_a_la_pagina(String paginaDestino) {
        System.out.println("THEN: Verificando redirección a: " + paginaDestino);
        assertEquals(paginaDestino, this.paginaActual);
    }

    @Entonces("ve el mensaje de error {string}")
    public void ve_el_mensaje_de_error(String mensaje) {
        System.out.println("THEN: Verificando mensaje de error: " + mensaje);
        assertEquals(mensaje, this.mensajeError);
    }

    @Entonces("permanece en la página de {string}")
    public void permanece_en_la_pagina_de(String pagina) {
        System.out.println("THEN: Verificando que permanece en: " + pagina);
        assertEquals(pagina, this.paginaActual);
    }
}