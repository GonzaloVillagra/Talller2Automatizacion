Taller unidad 2 de Automatizacion de Pruebas

proyecto Unidad 2 Automatizacion de pruebas
Alumno: Gonzalo Villagra

Utilizacion de planilla Maven para el codigo fuente

Codigo para la creacion de las sumas y los test utilizados

"src/main/java/ Calculadora.java"
"src/test/java/ testCalculadora.java"
pom.xml: configuraciones de dependencias JUnit y configuraciones Maven

se agregaron repositorios a github para el control de las versiones
(revisar codigos utilizados al final de este texto)

se implementaron 2 pruebas unitarias e independientes "CalculadoraTest.java"
"testSumar()"
"testRestar()"

pruebas validadas en local:
mvn test

Configuracion pipelines


Github

//inicializacion de repositorio
-git init

//añadir los archivos y cambios al repositorio
-git add .

//preparar los archivos para subirlos
git commit -m "Mensaje"

//creacion de la nueva rama calculadora
-git checkout -b feature/calculadora

//subir rama nueva
git push -u origin feature/calculadora

//listar ramas para verificar
-git branch

