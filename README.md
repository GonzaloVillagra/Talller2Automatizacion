Taller unidad 2 de Automatización de Pruebas

proyecto Unidad 2 Automatización de pruebas Alumno: Gonzalo Villagra

Actividad 1

Configuración del proyecto Maven

el proyecto utiliza Apache Maven para la gestión del código fuente, dependencias y compilaiciones

Codigo fuente: src/main/java/Calculadora.java
Codigo de pruebas: src/test/java/CalculadoraTest.java

-Se implementaron 2 pruebas unitarias atómicas e independientes en CalculadoraTest.java:

	-testSumar()
	-testRestar()

-pruebas validadas con mvn test

-integración con GitHub para control de versiones y GitHub Actions para configuración de pipelones de integración continua CI


comandos de GITHUB

# Inicialización de repositorio
git init

# Añadir los archivos y cambios al repositorio
git add .

# Preparar los archivos para subirlos
git commit -m "Mensaje"

# Creación de la nueva rama calculadora
git checkout -b feature/calculadora

# Subir rama nueva
git push -u origin feature/calculadora

# Listar ramas para verificar
git Branch


Actividad 2

Simulación de sesión sobre funcionalidad de registros

-Creación de escenarios Gherkin

Criterios Ghenkin se utilizaron en español.
se realizaron 4 escenarios principales
se puede encontrar en:
src/test/resources/features/registro.feature

-para la implementación el código se puede encontrar en:
src/test/java/com/empresa/RegistroDefinitions.java

se utilizaron notaciones en español (@Dado @Cuando @Entonces) para la conexión con Gherkin con el código java

-Integración Pipelines de CI

el código permite que con la ejecución de mvn test se ejecutes ambas suites de pruebas
-pruebas unitarias
-pruebas BDD (cubembertest suite elejida)

-Para los reportes navegables BDD
se configuro un pipeline de GITHUB actions para generar 2 artefactos de reportes en cada ejecución

- se diseñaron un plan de pruebas con el objetivo de simular 50 usuarios concurrentes y registrándose en un periodo de 10 segundos

se monotorean las siguientes métricas:
-TPS
-Latency
-Error %

-para el dashboard se sugiere la utilizaron de reportes JSON para realizar un display como grafico en el dashboard
-Las alertas serán de Slack con la opción de enviar un mail para una integración nativa con GitHub 