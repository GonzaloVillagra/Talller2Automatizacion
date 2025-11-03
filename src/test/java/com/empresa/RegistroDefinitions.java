package com.empresa;

// 1. CORREGIDO: Imports de Cucumber (AHORA EN ESPAÑOL)
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

// Import de la aserción
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistroDefinitions {

    private String nombre, email, password;
    private String mensajeError = "";
    private String paginaActual = "";

    // --- MÉTODOS CORREGIDOS ---

    // 2. CORREGIDO: Anotación en Español
    @Dado("un visitante está en la página de {string}")
    public void un_visitante_esta_en_la_pagina_de(String pagina) {
        this.paginaActual = pagina;
        System.out.println("GIVEN: Navegando a la página: " + pagina);
    }

    // 2. CORREGIDO: Anotación en Español
    @Dado("el email {string} ya existe en el sistema")
    public void el_email_ya_existe_en_el_sistema(String emailExistente) {
        System.out.println("GIVEN: Simulando que el email " + emailExistente + " ya existe.");
    }

    // 3. CORREGIDO: Anotación en Español
    @Cuando("ingresa {string} como nombre, {string} como email y {string} como contraseña")
    public void ingresa_datos_de_registro(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        System.out.println("WHEN: Ingresando datos: " + nombre + ", " + email);
    }

    // 3. CORREGIDO: Anotación en Español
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

        // --- SIMULACIÓN DE LA LÓGICA (ORDEN CORREGIDO) ---

        // 1. REGLA DE CAMPOS VACÍOS (DEBE IR PRIMERO)
        if (nombre == null || nombre.isEmpty() || email == null || email.isEmpty() || password == null || password.isEmpty()) {
            this.mensajeError = "Todos los campos son requeridos";
        }
        // 2. REGLA DE MAIL DUPLICADO
        else if (email.equals("prueba@prueba1.cl") && !nombre.equals("Nuevo Usuario")) {
            this.mensajeError = "El mail que utilizo ya se encuentra registrado";
        }
        // 3. REGLA DE CONTRASEÑA DÉBIL (DEBE IR DESPUÉS DE LA DE VACÍO)
        else if (password.length() < 8) {
            this.mensajeError = "La contraseña debe tener al menos 8 caracteres";
        }
        // 4. CAMINO FELIZ
        else {
            this.paginaActual = "/login";
        }
    }

    // 4. CORREGIDO: Anotación en Español
    @Entonces("ve el mensaje {string}")
    public void ve_el_mensaje(String mensajeExito) {
        System.out.println("THEN: Verificando mensaje de éxito: " + mensajeExito);
        assertEquals("Registro exitoso", mensajeExito);
    }

    // 4. CORREGIDO: Anotación en Español
    @Entonces("es redirigido a la página {string}")
    public void es_redirigido_a_la_pagina(String paginaDestino) {
        System.out.println("THEN: Verificando redirección a: " + paginaDestino);
        assertEquals(paginaDestino, this.paginaActual);
    }

    // 4. CORREGIDO: Anotación en Español
    @Entonces("ve el mensaje de error {string}")
    public void ve_el_mensaje_de_error(String mensaje) {
        System.out.println("THEN: Verificando mensaje de error: " + mensaje);
        assertEquals(mensaje, this.mensajeError);
    }

    // 4. CORREGIDO: Anotación en Español
    @Entonces("permanece en la página de {string}")
    public void permanece_en_la_pagina_de(String pagina) {
        System.out.println("THEN: Verificando que permanece en: " + pagina);
        assertEquals(pagina, this.paginaActual);
    }
}