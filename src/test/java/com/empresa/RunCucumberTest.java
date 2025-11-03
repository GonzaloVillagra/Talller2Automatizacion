package com.empresa;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

// Importaciones estáticas para las llaves de configuración
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features") // 1. Busca archivos .feature aquí
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.empresa") // 2. (LA CLAVE) Busca Step Definitions en este paquete
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report.html") // 3. (Para después) Genera reportes
public class RunCucumberTest {
    // Esta clase debe estar vacía
}