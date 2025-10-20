EJERCICIO DE AUTOMATIZACIÓN E2E 
-------------------------------
Framework utilizado: Serenity BDD + Cucumber + JUnit


REQUISITOS PREVIOS:
-------------------
1. Tener instalado:
   - Java JDK 11 o superior.
   - Apache Maven 3.6+.
   - Un navegador compatible (Chrome recomendado la versión más actual).

2. Clonar este proyecto en tu máquina local, usando la URL: https://github.com/ginkathy/GSI-retoSerenity.git.


INSTRUCCIONES DE EJECUCIÓN:
---------------------------
1. Abrir una terminal en la raíz del proyecto.

2. Ejecutar el siguiente comando para limpiar y ejecutar las pruebas:
   > mvn clean verify

3. Una vez finalizada la ejecución, abrir el reporte Serenity en:
   > target/site/serenity/index.html


ESTRUCTURA DEL PROYECTO:
------------------------
- /src/test/java: Contiene los steps, step definitions y runners.
- /src/test/resources/features: Contiene los archivos .feature escritos en Gherkin.
- /target/site/serenity: Carpeta de salida donde se genera el reporte visual.


OBSERVACIÓN:
------------
En la carpeta target/site/serenity se encuentra el reporte de la ejecución exitosa como resultado del desarrollo realizado para fines del reto técnico.
