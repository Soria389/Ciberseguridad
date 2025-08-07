"# pps-Soria389" 
# PRACTICA 1 

Para esta practica vamos a compilar y ejecutar software, y despues ejecutaremos software usando maven ,  Maven es una herramienta de gestión y comprensión de proyectos que proporciona una forma sencilla de gestionar las dependencias, compilar el código, ejecutar pruebas y empaquetar el software.

## Objetivos
- Compilar software en Java
- Configurar un proyecto Maven.
- Compilar el proyecto.
- Ejecutar el proyecto.
- Generar informes de pruebas y cobertura de código.
- Realizar análisis de código y seguridad



## Clase simple

### Plan
1. Crear una clase simple en Java llamada `HelloWorld`.
2. Incluir un método `main` que imprima "Hola, Mundo!" en la consola.
3. Proporcionar instrucciones para compilar y ejecutar el código en la terminal de Linux.

### Código
![Imagen](./images/0.1.png.)


ahora usando el comando javac para compilarlo y java para ejecutarlos deberiamos de tener el programa ejecutado

vemos que se ha generado una clase al compilarlo
![Imagen](./images/0.3.png.)

y vemos por consola como se ha ejecutado al poner el comando de ejecución
![Imagen](./images/0.2.png.)



## Múltiples clases

### Plan
1. Crear una clase principal llamada `App` que contenga el método `main`.
2. Crear una clase llamada `Greeting` que tenga un método para devolver un mensaje de saludo.
3. Crear una clase llamada `Farewell` que tenga un método para devolver un mensaje de despedida.
4. Proporcionar instrucciones para compilar y ejecutar el código en la terminal de Linux/Windows/MacOS.

### Código

### archivo app.java
codigo del archivo
![Imagen](./images/0.4.png.)

### archivo greeting.java
codigo:
![Imagen](./images/0.5.png.)

### archivo farewell.java
codigo:
![Imagen](./images/0.6.png.)

### compilacion 
igual que antes, con el comando javac vamos a compilar nuestros archivos
![Imagen](./images/7.png.)

y vemos que se nos ha creado la carpeta target con las clases
![Imagen](./images/8.png.)

### ejecucion

Ahora vamos a ejecutar la clase app

![Imagen](./images/9.png.)


### Plan
1. Crear una estructura de directorios para organizar los archivos Java.
2. Escribir un script de shell para compilar y ejecutar los archivos automáticamente.

### Estructura de directorios
![Imagen](./images/10.png.)

### Instrucciones para compilar y ejecutar
1. Crea la estructura de directorios y guarda los archivos Java en el directorio `src`.
2. Guarda el script de shell `build-run-hello-world-java.sh` en el directorio `proyecto`.
3. Abre una terminal y navega al directorio `proyecto`.
4. Haz el script ejecutable con el siguiente comando:
   ```sh
   chmod +x build-run-hello-world-java.sh.sh
   ```
   ![Imagen](./images/12.png.)

5. Ejecuta el script con el siguiente comando:
   ```sh
   ./build-run-hello-world-java.sh.sh
   ```
   ![Imagen](./images/13.png.)


### Script de shell, crear directorio compilar y ejecutar
captura:

![Imagen](./images/11.png.)

### Maven
1. Utilizar Maven como herramienta de build para gestionar el proyecto.
2. Crear un archivo `pom.xml` para definir las dependencias y configuraciones del proyecto.
3. Estructurar el proyecto según la convención de Maven (deben tener esta estructura de directorio los proyectos en Maven).
4. Proporcionar instrucciones para compilar y ejecutar el proyecto usando Maven.


### Estructura de directorio

un directorio maven sería asi:

![Imagen](./images/14.png.)

Aquí se ve como la estructura de maven tiene una carpeta src y un pom.xml, dentro de la carpeta src esta la carpeta main y y la java
quedando algo asi:


proyecto/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── App.java
│   │   │   ├── Greeting.java
│   │   │   └── Farewell.java
└── pom.xm

### compilacion 
al compilar con maven usamos el comando mvn compile, se nos creara la carpeta target con nuestras clases
![Imagen](./images/15.2.png.)


![Imagen](./images/15.png.)

### ejecucion 
Ejecuta el proyecto con el siguiente comando
    mvn exec:java -Dexec.mainClass="App"
esto imprimira hola mundo adios mundo: 
![Imagen](./images/16.png.)

## Empaquetar software: JAR


### Plan
1. Actualiza el `pom.xml` para incluir el plugin de Maven JAR.
2. Usa comandos de Maven para empaquetar el proyecto en un archivo JAR.



### Actualizar `pom.xml`

despues de todo el pom.xml deberia de verse mas menos asi
![Imagen](./images/17.png.)

Ejecuta el siguiente comando para empaquetar el proyecto en un archivo JAR:

![Imagen](./images/18.png)

Esto creará un archivo JAR en el directorio `target` de tu proyecto.

![Imagen](./images/19.png)

Ejecuta el archivo JAR usando el siguiente comando
![Imagen](./images/20.png)

## ejercicio 1.3
1. **Instalación y configuración de Node.js**
   - Instale node.js y npm en linux (`npm --version`, `node --version`)
 - 
![Imagen](./images/21.png)

2. **Configurar un Proyecto Node.js**
   - ¿Qué es y cómo funciona npm?
   - Inicializar un proyecto Node.js con `package.json`
   - ![Imagen](./images/22.png)


3. **Crear una Aplicación Simple**
   - Crear un archivo `app.js` con un mensaje de "Hola, Mundo!"
   - 
   - Proporcionar instrucciones para ejecutar el código (usando node en lugar de java/javac).
   - ![Imagen](./images/23.png)
   - ¿Qué diferencias hay entre los comandos java/javac y el comando node? ¿Por qué hay dos comandos para las aplicaciones JAVA y solo uno para node?
 

4. **Múltiples Módulos**
   - Crear módulos `greeting.js` y `farewell.js`
   - Crear un archivo principal `app.js` que utilice estos módulos
   - Proporcionar instrucciones para ejecutar el código
   - ![Imagen](./images/23.png)
   - 

5. **Despliegue Local Básico**
   - Crear una estructura de directorios para organizar los archivos
   - Escribir un script de npm para ejecutar la aplicación
   - ![Imagen](./images/24.png)
   - ![Imagen](./images/25.png)

6. **Empaquetar Software: npm**
   - Crear un script de npm para empaquetar el proyecto
   - Proporcionar instrucciones para ejecutar el paquete
   - ![Imagen](./images/26.png)

7. **Dependencias**
   - Identificar y agregar dependencias externas necesarias
   - Proporcionar ejemplos de dependencias comunes
   - 

8. **Pruebas de Software: Mocha y Chai**
    - Integrar Mocha y Chai para pruebas unitarias 
    - ![Imagen](./images/27.png)
    - Escribir pruebas unitarias para el código existente!
    - [Imagen](./images/28.png)
    - Proporcionar instrucciones para ejecutar las pruebas

9. **Generar Informes de Cobertura de Código: nyc**
     - Configurar nyc para generar informes de cobertura de código
     - Proporcionar instrucciones para generar y ver los informes

10. **Análisis de Código: ESLint**
    - Configurar ESLint para análisis de estilo de código   
    - ![Imagen](./images/29.png)
    - Proporcionar instrucciones para ejecutar ESLint

11. **Análisis de Seguridad: npm audit**
    - Utilizar `npm audit` para analizar las dependencias en busca de vulnerabilidades
    - Proporcionar instrucciones para ejecutar `npm audit`