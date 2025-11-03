package com.empresa;

//importacion JUnit
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class CalculadoraTest {
    Calculadora miCalculadora = new Calculadora();

    //Test Suma
    @Test
    void testSumar(){
        //Prueba 1 = suma 10 + 12
        int resultado = miCalculadora.sumar(10, 12);
        assertEquals(22, resultado, "El resultado de la suma debe ser 22") ;
    }


    //test Resta
    @Test
    void TestResta(){
        //Prueba 2 = Resta 125 - 124
        int resultado = miCalculadora.resta(125, 124);
        assertEquals(1, resultado, "el resultado de esta resta debe ser 1");
    }
}
