# Practica 3: Docker
## Ejercicio 1: Realiza la práctica guiada de contenedores. Paso a paso.

### 1.1 Configuración inicial:
Primero vemos la cersion que tenemos de docker:

<img src="images/docker1.png">

Ahora configuramos el usuario y lo añadimos al grupo docker para asi poder usar comandos docker sin necesidad de estar en root:

<img src="images/docker2.png">

Para verificar que mi usuario puede usar comandos docker sin sudo arrancamos un contenedor y lo ejecutamos con docker run:

<img src="images/focker3.png">


### Ejercicio1.2 Primeros pasos
Primero vamos a ver todas las imagenes que tenemos descargadas en mi sistema don docker images ls

<img src="images/socker4.png">


Ahora vamos a descargandos una imagen de docker 
<img src="images/docker5.png">

Ahora con history vemos como se ha creado la imagen y despues vamos a inspeccionarla:
<img src="images/docker6.png">


Ahora vamos a ejecutar una imagen y a entrar en el interior del contenedor:
<img src="images/docker7.png">

y ahora vamos a ejecutarla en modo demonio con el -d:

<img src="images/docker8.png">
La diferencia entre modo demonio y el modo interactivo (-d y -it) es que en modo demonio no se puede interactuar directamente pero se ejecuta siempre en segundo plano y en modo interactivo te permite entrar al contenedor directamente 

Ahora vamos a entrar al contenedor que se esta usando en modo demonio
<img src="images/docker9.png">

Ahora vamos a borrar los contenedores que hemos hecho antes
<img src="images/docker10.png">

Para borrar los contenedores hemos usado rm y -f para forzarlo a borrarlo
Ahora vamos a ver qu eno hay ningun contenedor usando ps -a:

<img src="images/docker11.png">
(aqui hay contenedores puesto que los tengo de los demas modulos, pero vemos como no estan os hashes ni los nombres de los contenedores que hemos creado en la practica)

### Primeros pasos: Redes

Primero vamos a ver que redes tenemos en el sistema con docker network

<img src="images/docker12.png">

Ahora vamos a crear una red llamada mi_red con el comando docker network create:

<img src="images/docker13.png">

Vemos que al crear la red si hacemos el listado de las redes nos sale la red creada

Ahora vamos a inspeccionar la red, igual que con las imagenes ero con docker network 

<img src="images/docker14.png">

Ahora podriamos borrar la red con rm, proceso opcional 

Ahora vamos a hacer un entorno multiconector, para configurar dos contenedores que swe comuniquen entre si en una red personalizada tipo bridge 
<img src="images/docker15.png">

Ahora vamos a lanzar un contenedor con un servidor de base de datos a la red personalizada y despues vamos a crear otro contenedor para conectarlo a la misma red 
<img src="images/docker16.png">
Vemos como la base de datos la hemos lanzado en modo demonio porque no necesitamos interactuar con ella pero el contenedor app lo hemo slanzado en modo interactivo para interacutar con el 
<img src="images/docker17.png">
nos hemos descargado el iputils para hacer ping a la base de datos y como estan conectados a la misma red nos hace el ping perfectamente 

Ahora vamos a inspeccionar la red y vamos a ver los contenedores que estan conecatdos a esa red y sus dicercciones ip
<img src="images/docker18.png">

3.3 Vamos a iniciar un contenedor y exponerlo en el puerto 80:
<img src="images/docker19.png">


Ahora vamos a entrar en el contenedor para ver sus conexiones de red y puertos en uso, despues vamos a hacer un wget desde la maquina anfitrion al contenedor para demostrar el funcionamiento:
<img src="images/docker20.png">
Ahora desde el anfitron haremos wget a localhost por el purto 80 para que nos descargue la pagina del servidor nginx, y a su vez desde el navegador de nuestro anfitrión vamos a mostrar la propia página
     <img src="images/docker21.png">
ahora vamos a hacer wget:
     <img src="images/docker22.png">

Ahora vamos a dejar el contenedor arrancado y vamos a levantar otro contenedor por el puerto 81 del anfitrion que levante el puerto 80 del contenedor y vamos a ver sus conexiones de red:
     <img src="images/docker23.png">
como vemos si hacemos un netstat en el anfitrion vemos que se abre el puerto 81, vamos a proceder a las mismas comprobaciones que con el otro contenedor, miraremos su pagina desde el navegador y haremos wget

<img src="images/docker24.png">
<img src="images/docker25.png">

Ahroa vamos a conectar un contenedor a dos redes, para ello vamos a hacer dos redes: 
<img src="images/docker26.png">
Ahora creamos dos contenedores (web 1 y 2) y los vamos a meter en la red1

<img src="images/docker27.png">

Ahora entramos en un contendor de los de la red uno y vamos a hacer ping al tro contenedor
<img src="images/docker28.png">

Ahora vamos a quitar de la red1 el contenedor1 y vamos a ver qu eal inspeccionarlo el contenedor no esta en ninguna red conectado:

<img src="images/docker29.png">


### 1.4 Persistencia de datos 

4.1 Modificar el fichero index de cada contenedor, para ello vamos a entrar en los dos contenedores y vamos a modificar el fichero index de cada uno 

<img src="images/docker30.png">


Aqui hemos cambiado los dos index, y ahora vamos a copiar uno de los index al so del equipo anfitrion, nuestro windows:
- para ello vamos a hacer un directorio nuevo en el anfitrion y vamos a copiar el fichero html de uno de los contenedores a esa carpeta creada en el anfitrión:
- <img src="images/docker31.png">


Ahora vamos a parar y destruir los contenedores con docker container rm -f para forzar el borrado 

- <img src="images/docker32.png">

Ahora vamos a arrancar un contenedor montando un directorio del sistema operativo anfitrion usando el directorio en el que hemos copiado el index:

- <img src="images/docker33.png">

y ahora vamos a levantar otro contenedor pero sin usar el directoruio del sistema operativo, lo qure pasara que el del sistema operativo tendrá como index el fichero copiado y el otro tendra el por defecto:
- <img src="images/docker34.png">

no consigo que el primer contenedor que se levanta usando un directorio del sistema operativo funcione, el archivo html se corrompe y no lo lee pero el otro si:

- <img src="images/docker35.png">


### 1.5 Construyendo nuestras propias imagenes

Primero partimos de una imagen ubuntu base y vamos a levantar un contenedor al que le vamos a instalar el curl: 
- <img src="images/docker36.png">


Ahora desde este contenedor vamos a crear una imagen usando docker commit 

- <img src="images/docker37.png">


Ahora vamos a exportar la imagen a un fichero .tar 
- <img src="images/docker38.png">
- <img src="images/docker39.png">


Ahora vamos a cargar la imagen desde el fichero tar y vamos a ver con docker images que la imagen esta disponible 

- <img src="images/docker40.png">


### 1.5.2 Publicación de imagen en dockerhub

Nos vamos a autenticar en dockerhub y vamos usar la imagen de ubuntu para crear un contenedro en modo interactivo 
- <img src="images/docker41.png">


ahora vamos a hacer un fichero personalizado dentro del contenedor y verificamos qu ese haya creado perfectamente

- <img src="images/docker42.png">

Ahora usando docker commit vamos a guardar los cambios en una nueva imagen, y vamos a subirla a dockerhub para despues descargarnolas con docker pull:

- <img src="images/docker43.png">

TERMINAR DOCKER PUSH POR FALLO 


### 5.3 Construccion de una imagen usando Dockerfile basico 

Primero vamos a crear un directorio de trabajo para almacenar todo, en el qu evamos a hacer un indexhtml y el dockerfile 

- <img src="images/docker44.png">

Ahora vamos a crear una imagen con docker build y vamos a levantar un contenedor a partir de esa imagen personalizada y vamos a demostrar que si entramos en localhost saldra la el ficero html personalizado qu ehemos hecho nosotros

- <img src="images/docker45.png">

- <img src="images/docker46.png">


### 5.4: Uso de docker build con un contexto remoto

Este ejercicio consiste en crear un repositorio en GitHub que contenga un Dockerfile y luego utilizarlo como contexto remoto para construir una imagen con docker build.

Primero vamos a hacer un directorio para trabajar en el, preparando el Dockerfile el package.json y el app.js

- <img src="images/docker47.png">


Aqui se muestra el dockerfile
- <img src="images/docker48.png">


Aqui se muestra el fichero app.js
- <img src="images/docker49.png">


Aqui se muestra el fichero package.json
- <img src="images/docker50.png">


Ahora vamos a subir este repositorio a git 
- <img src="images/docker51.png">


Ahora vamos a construir la imagen desde el repositorio, para ello se usa docker build y el enlace a git 
- <img src="images/docker52.png">

Ahora ejecutamos la imagen y nos iremos a localhost para comprobar el index

- <img src="images/docker53.png">

- <img src="images/docker54.png">


### 5.5: Integración de variables de entorno

crearemos un Dockerfile que use variables de entorno definidas durante la construcción y las utilice dentro del contenedor para configurar su comportamiento. Veremos cómo estas variables pueden influir en los scripts o aplicaciones que se ejecutan dentro del contenedor.

Para esto primero vamos a crear otro directorio nuevo de trabajo 
y en el mismo vamos a crear el dockerfile y   las variables de entorno 
- <img src="images/docker55.png">


Ahor avamos a crear la imagen con la variable de entorno personalizada qu ehemos hecho definiendo el valor de la variable SERVICE_URL que hemos puesto en test-env


- <img src="images/docker56.png">

ahora a partir de este contenedor vamos a lanzar una imagen viendo lo que nos da en la consola

- <img src="images/docker57.png">

Ahora vamos a cambiar la variable a la misma vez que ejecutamos docker run y veremos como va a cambiar tambien el resultado de la consola 

- <img src="images/docker58.png">



### 5.6: Gestión de capas con Dockerfile

Aqui optimizaremos las capas creadas durante la construcción de una imagen Docker. Usaremos múltiples instrucciones en un Dockerfile y observaremos el impacto en el número de capas y el tamaño de la imagen.

para ello creamos ootro directorio nuevo 

- <img src="images/docker59.png">

creamos un dockerfile donde cada RUN crea una nueva capa 
- <img src="images/docker60.png">
en este dockerfile cada capa va instalando algo, en la primera capa le pedimos un update, en la segunda que descargue curl y en la tercera que descargue git, despues veremos el historial y veremos como muestra las capas de las ordenes RUN del dockerfile

- <img src="images/docker61.png">

Ahora vamos a optimizar el dockerfile en una sola capa usando && :

- <img src="images/docker62.png">
Ahora vamos a crear la nueva imagen optimizada y veremos en el history la diferencia de capas

- <img src="images/docker63.png">

Ahora vamos a construir la imagen sn cache  con el flag --no-cache:


- <img src="images/docker64.png">

### 5.7: Uso del archivo .dockerignore

 utilizar un archivo .dockerignore para excluir ciertos archivos y directorios del contexto de construcción de una imagen Docker, reduciendo su tamaño y mejorando el tiempo de construcción.

 Para ello creamos otro directorio y le metemos los archivos:
 - <img src="images/docker65.png">
  

Ahora vamos a escribir el dockerfile para poder crear la imagen a partir del dockerfile y construimos la imagen y despues vamos a hacer otro docker build sin cache para ver los cambios que da y como la carpeta node_modules no se incluirá

 - <img src="images/docker66.png">

Ahora vanmos a ejecutar el contenedor con la imagen construida y veremos lo que nos muestra al ejecutarlo 
 - <img src="images/docker67.png">

### 5.8: Creación de una imagen con aplicaciones preinstaladas

 crearemos un Dockerfile que incluye una aplicación de Python preinstalada. El contenedor ejecutará un script automáticamente al iniciarse.

 para ello vamos a crear otro directorio de trabajo, y vamos a crearle un script en python y tambien el dockerfile que incluya python y ejecute el script nada mas iniciar 
  - <img src="images/docker68.png">

ahora vamos a crear la imagen y a ejecutar el contenedor 

  - <img src="images/docker69.png">

Ahora vamos a modificar el script para dar mas cosas

  - <img src="images/docker70.png">



### 5.9 Construcción de una imagen Angular desde cero

Vamos a crear el proyecto angular, para ello vamos primero a instalar angular y a crear un proyecto nuevo:
  - <img src="images/docker71.png">

ahora vamos a probar el proyecto localmente:
  - <img src="images/docker72.png">


Ahora vamos a modificar la pagina html para que nos salga diferente, y vamos a hacer el archivo dockerfile y dockerignore para hacer una imagen y posteriormente levantar un contenedor de esa imagen 

  - <img src="images/docker73.png">
  

Ahora lanzamos el contenedor y vamos a localhost a ver los cambios 
  - <img src="images/docker74.png">

  - <img src="images/docker75.png">


7. Realizar cambios y reconstruir

ahora vamos a cambiar otra vez el html y vamos a reconstruir la imagen y volver a levantar, para ello vamos a borrar el contenedor que hicimos tambien y volver a levantar el contenedor

  - <img src="images/docker76.png">

Ahora nos metemos en localhost para ver los cambios

  - <img src="images/docker77.png">


Automatizacion de tareas con entrypoint:
 crearemos un contenedor Docker que ejecute una tarea automáticamente al iniciarse. Usaremos un script que comprima archivos en un directorio y exploremos el uso de ENTRYPOINT para automatizarlo.

 para ello vamos a usar otro directorio, y vamos a crear el script compress.sh y el dockerfile
   - <img src="images/docker78.png">


Esto da fallo al lanzar el contenedor al vincular los directorios locales con los del contenedor

   - <img src="images/docker79.png">


Probar a lanzarlo con otro modo qu eno sea bash

### 6. Docker-Compose
El objetivo es aprender a configurar un entorno básico utilizando Docker Compose, donde se ejecutan dos contenedores: uno con un servidor web (por ejemplo, Nginx) y otro con una base de datos (como MySQL o PostgreSQL). Se abordarán conceptos fundamentales como la definición de servicios, la gestión de redes y la exposición de puertos.

Primero vamos a crear un archivo docker-compose.yml que definirá los servicios que se ejecutarán, incluyendo un servidor web y una base de datos. El archivo podría tener el siguiente contenido:

   - <img src="images/docker80.png">

Hemos iniciado los contendores con docker-compose up -d 
ahor accedemos a localhost 
   - <img src="images/docker81.png">

Ahora vamos a verificar la base de datos entrando al contenedor:

   - <img src="images/docker82.png">
  
Ahora eliminamos:

   - <img src="images/docker83.png">


Gestión de volumenes
Aprender a usar volúmenes en Docker Compose para persistir datos de los contenedores. Este ejercicio se centrará en cómo gestionar los volúmenes para servicios como bases de datos, lo que garantiza que los datos persistan incluso después de que los contenedores se reinicien o se eliminen.

Vamos a modificar el archivo docker-compose.yml para incluir un volumen que persista los datos de MySQL.
   - <img src="images/docker84.png">

Ahora accedemos al contenedor:

   - <img src="images/docker85.png">

   - <img src="images/docker86.png">


Ahora vamos a detener los contenedores y volver a arranancarlos para ver que la base de datos sigue exiatiendo 

   - <img src="images/DOCKER87.png">


Uso de redes personalizadas en Docker Compose

VAMOS A MODIFICAR EL ARCHIVO DOCKER COMPOSE.YML para separar los servicios web y db en redes diferentes, manteniendo un punto de conexión específico entre ellos, despues vamos a arrancar los servicios y veremos con docker network ls que se nos han creado las dos redes 

   - <img src="images/docker88.png">

ahora vamos a inspeccionar la red backend oara ver que web y db estan cinectados a esa red:

   - <img src="images/docker89.png">


ahora vamos a acceder al contenedor web y hacer ping a db y despues al reves

   - <img src="images/docker90.png">
para la base de datos no tiene apt sino yum:

   - <img src="images/docker91.png">

Uso de variables de entorno en Docker Compose

Crea un archivo .env en el mismo directorio que tu archivo docker-compose.yml. Este archivo almacenará las variables de entorno que utilizarán los servicios:

   - <img src="images/docker92.png">

modiicamos tambien el fichero yml
   - <img src="images/docker93.png">
  

Ahora comporbaremos que las variables se han pasado al conenedor 
   - <img src="images/docker94.png">

vamos a añadir el archivo .env a nuestro .gitignore para protegerlo 
   - <img src="images/docker95.png">



### 7. Securización de contenedores

7.1. Uso de imágenes seguras y verificadas
Verificar imágenes seguras en Docker Hub

Accede a Docker Hub y busca una imagen oficial, como nginx o node y verifica que sea una imagen verificada como la etiqueta official image 
   - <img src="images/docker96.png">

ahora nos descargamos la imagen con docker pull y Activa Docker Content Trust en tu entorno estableciendo la variable de entorno DOCKER_CONTENT_TRUST y vamos tambien a descargarnos despues una no verificada y no deberia de descargarse

   - <img src="images/docker97.png">


ahora hacemos un directorio nuevo y en ese directorio hacemos un dockerfile a partir de una imagen nginx:latest, construimos con docker build y firmamos la imagen:

NO ME FUNCIONA PREGUNTAR EN CLASE 
   - <img src="images/docker100.png">
   - <img src="images/docker98.png">


 Restricción de privilegios en contenedores:

 Configurar contenedores con privilegios mínimos para mejorar la seguridad.

 Preparar un contenedor básico en una imagen ligera como alpine 
 para realizar pruebas 
    - <img src="images/docker99.png">


dentro de este contenedor vemos que podemos escribir, ahora vamos a hacer un contenedor de solo lectura 
    - <img src="images/docker101.png">


Probar la restricción de capacidades del kernel
Ejecuta un contenedor y prueba montar un sistema de archivos (necesita privilegios elevados)
En docker por defecto no hay privilegios de root a no ser qu eutilices --privileged, por lo que poniendo eso nos arranca el contenedor bien:
    - <img src="images/docker102.png">


Ahora ejecuta el contenedor con --cap-drop=ALL para deshabilitar todas las capacidades del kernel:

- <img src="images/docker103.png">


Ejecutar contenedores con un usuario no root

- <img src="images/docker104.png">

ahora intentamos crear un archivo en un directorio protegido como root y no nos deberia dejar

- <img src="images/docker105.png">

Ahora vamos a generar un contenedor con todas las restricciones habilitadas
- <img src="images/docker106.png">



7.3. Construcción segura de imágenes
Aplicar buenas prácticas de seguridad al construir imágenes Docker para reducir riesgos y minimizar vulnerabilidades. Este ejercicio incluye:

Uso de imágenes base mínimas.
Creación de un archivo .dockerignore para proteger datos sensibles.
Uso de usuarios no root en la construcción de la imagen.


- <img src="images/docker107.png">


Ahora construimos una imagen segura con ese Dockerfile

- <img src="images/docker108.png">

verificamos el usuario que sea el mismo que en el inspect

- <img src="images/docker109.png">
ahora probamos que funciona en el navegador
- <img src="images/docker110.png">

Ahora vamos a optimizar el dockerfile y hacer la imagen mas pequeña

- <img src="images/docker112.png">


- <img src="images/docker111.png">


Configuración de límites de recursos para prevenir ataques DoS

Preparar un contenedor básico sin límites de recursos y ejecutamos comando para generar alto consumo de memoria


- <img src="images/docker113.png">

Establecer un límite de memoria con --memory

Inicia un contenedor con un límite estricto de memoria y verificamos el limite 

- <img src="images/docker.png">

Establecer una reserva de memoria con --memory-reservation

- <img src="images/docker114.png">

Configurar límites de CPU con --cpus

Inicia un contenedor con un límite de CPU y genera una alta carga
- <img src="images/docker115.png">


y ahora combinamos

- <img src="images/docker116.png">


Aplicar límites en un archivo docker-compose.yml
configura los límites en el archivo docker-compose.yml:

- <img src="images/docker117.png">


### 8. Herramientas de securización: Docker Scout

8.1 Análisis básico de vulnerabilidades en imágenes Docker
Debes tener instalado en tu sistema operativo Docker Scout CLI.
Seleccionar una imagen para analizar
Elegimos una imagen publica para el analisis, en mi caso uso nginx:latest porque ya la tengo, y procedemos a analizarla con docker scout
- <img src="images/docker118.png">
- vemos como la imagen tiene 59 vulneravilidades de las cuales una es critica otra media y 54 low
Ahora vamos a filtrar las vulneravilidades por severidad (cogeremos las criticas) y veremos los detalles del cve 
- <img src="images/docker119.png">
- <img src="images/docker120.png">


Analizar la imagen desde un registro remoto
para ello nos vamos a nuestro perfil de dockerhub y hacemos docker scout cves your-repo/your-image:tag y vemos los resulados del analisis
- <img src="images/docker121.png">


8.2. Filtrar vulnerabilidades y recomendaciones en imágenes

seleccionamos una imagen para analizar: vamos a analizar node:16
- <img src="images/docker122.png">
ahora la analizamos y vemos las recomendsaciones para mitigar las vulnerabilidades:

- <img src="images/docker123.png">
Ahora vamos a comparar imagees con una mas reciente 
- <img src="images/docker124.png">

Ahora generamos un archovo de texto de los informes para la revision final 
- <img src="images/docker125.png">

8.3: Comparar imágenes Docker para analizar mejoras de seguridad

como tenemos descargadas node:16 y :18 vamos a compararlos con esas imagenes
- <img src="images/docker126.png">


8.4. Generar informes detallados y visualizarlos en Docker Scout Web

Para ello vamos a volver a usar la misma imagen que tenemos de node 
generamos un informe detallado para analizar vulenerabilidades:

- <img src="images/docker127.png">

ahora vamos a redirigir la salida del análisis a un archivo para facilitar su revisión:


- <img src="images/docker128.png">

Para explorar el informe en docker scout web nos pide que entremos a la web pero la web no existe por lo que no puedo hacer nada, voy a subir la imagen a dockerhub igualmente pero no se puede analizar por web: 
- <img src="images/docker129.png">

- <img src="images/docker130.png">
- <img src="images/docker131.png">
aqui arriba vemos como scout esta inactivo, me dice que me vaya a ajustes del repositorio una vez lo activo me dirige a la pagina de scout pero no puedo iniciar analisis, me pide actualizar a cuenta de pago 
- <img src="images/docker132.png">

Para hacer lo mismo con la imagen personalizada la voy a crear pero no voy a poder analizarla por lo mismo 
- <img src="images/docker133.png">
