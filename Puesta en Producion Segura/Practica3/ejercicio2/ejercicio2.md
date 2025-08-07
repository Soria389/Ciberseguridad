# Ejercicio 2
## Estudios de diferentes docker-compose

Según los docker compose que se nos dan en el repo de Git, hay qu eseleccionar 2 de la categoria herramientas de desarrollo y hacer las siguientes tareas:


### Índice
- [Ejercicio 2](#ejercicio-2)
  - [Estudios de diferentes docker-compose](#estudios-de-diferentes-docker-compose)
    - [Índice](#índice)
    - [Explicar detalladamente qué hace el docker-compose.](#explicar-detalladamente-qué-hace-el-docker-compose)
    - [Adaptar el docker-compose con las variables de entorno (si fueran necesarias), volumenes, y redes de nuestra puesta en producción.](#adaptar-el-docker-compose-con-las-variables-de-entorno-si-fueran-necesarias-volumenes-y-redes-de-nuestra-puesta-en-producción)
    - [Realizar la securización de las imagenes/docker-compose](#realizar-la-securización-de-las-imagenesdocker-compose)
    - [Realizar un análisis de vulnerabilidades y reflexionar la seguridad.](#realizar-un-análisis-de-vulnerabilidades-y-reflexionar-la-seguridad)
    - [Intentar solucionar una de las vulnerabilidades.](#intentar-solucionar-una-de-las-vulnerabilidades)
    - [Explicar docker-compose](#explicar-docker-compose)
    - [Ahora vamos a modificar el docker compose:](#ahora-vamos-a-modificar-el-docker-compose)
    - [Ahora vamos a securizar el docker compose entero](#ahora-vamos-a-securizar-el-docker-compose-entero)
    - [ahora vamos a hacerle una analisis con docker scout a la imagen para ver sus vulnerabilidades](#ahora-vamos-a-hacerle-una-analisis-con-docker-scout-a-la-imagen-para-ver-sus-vulnerabilidades)
    - [arreglar una vulnerabilidad de una imagen](#arreglar-una-vulnerabilidad-de-una-imagen)
  

### Explicar detalladamente qué hace el docker-compose.
Aqui voy a poner el dockerfile entero, despues voy a ir explicando paso por paso el funcionamiento del mismo: 
```bash
services:
  nc:
    image: nextcloud:apache
    restart: always
    ports:
      - 80:80
    volumes:
      - nc_data:/var/www/html
    networks:
      - redisnet
      - dbnet
    environment:
      - REDIS_HOST=redis
      - MYSQL_HOST=db
      - MYSQL_DATABASE=nextcloud
      - MYSQL_USER=nextcloud
      - MYSQL_PASSWORD=nextcloud
  redis:
    image: redis:alpine
    restart: always
    networks:
      - redisnet
    expose:
      - 6379
  db:
    image: mariadb:10.5
    command: --transaction-isolation=READ-COMMITTED --binlog-format=ROW
    restart: always
    volumes:
      - db_data:/var/lib/mysql
    networks:
      - dbnet
    environment:
      - MYSQL_DATABASE=nextcloud
      - MYSQL_USER=nextcloud
      - MYSQL_ROOT_PASSWORD=nextcloud
      - MYSQL_PASSWORD=nextcloud
    expose:
      - 3306
volumes:
  db_data:
  nc_data:
networks:
  dbnet:
  redisnet:
```
- <img src="images/1.png">
Nextcloud:
se usa una imagen nextcloud que tiene un servidor apache, configurada para que se reinicie siempre que suceda algun error y si el servicio docker se reinicia por cualquier motivo, pero respetando las detenciones manuales que realices, que habilite el puerto 80 tanto del anfitrion como del conenedor que se vaya a crear, usa un volumen para almacenar los datos de netcloud en /var/www/html, se conecta a dos redes: redisnet y dbnet para la base de datos, configura 5 variables de entorno:
- MYSQL_REDIS_HOST=redis: 
  - Usa redis como host
- MYSQL_HOST=db: 
  - direccion del server de base de datos
- MYSQL_DATABASE=nextcloud
  - Nombre de la base de datos
- MYSQL_USER=nextcloud
  - Crea el nombre de usuario
- MYSQL_PASSWORD=nextcloud
  - Crea la contraseña


<img src="images/2.png">

redis una la imagen redis:alpine, configurada para que haga restart siempre que suceda algun error o si el servicio docker se reinicia, se conecta a la red redisnet (que se ha hecho alante)
abre el puerto 6379 pero solo para los contenedores que esten dentro de esa red

<img src="images/3.png">


- se crea el servicio db a raiz de una imagen de la ase de datos mariadb
- command: especifica parametros adicionales al iniciar la imagen
- Restart: always para que si el contenedor se detiene por algun motivo no comun, docker lo arranque de nuevo 
- volumes: se crea un volumen para que los datos se almacenen en la ruta especificada para que si el contenedor se cae los datos se guarden 
- network: se conecta a dbnet 
- variables de entornos:
  - nombre de la bd
  - usuario
  - contraseña root
  - contraseña no root

- expone el puerto 3306 que es el de mariadb (solo accesible para los conectados a esa red)

<img src="images/4.png">

se definden los volumenes y las redes creadas

### Adaptar el docker-compose con las variables de entorno (si fueran necesarias), volumenes, y redes de nuestra puesta en producción.
vamos a adaptar el docker compose para poner sobre todo las redes que hemos creado en el ejercicio anterior
<img src="images/5.png">
<img src="images/6.png">

### Realizar la securización de las imagenes/docker-compose

Lo primero de todo es verificar que las imagenes sean oficiales, para ello vamos a usar:
export docker_content_trust=1
esto se usa para cada vez que hagas un docker pull verifique si la imagen es autentica y no modificada

<img src="images/7.png">
<img src="images/8.png">

Ahora vamos a modificar los contenedores para aumentar la seguridad, para ello vamos a poner el conenedor nc en modo solo lectura:
- <img src="images/9.png">

y tambien vamos a hacer que el contenedor no permita usuarios root:

- <img src="images/10.png">

Ahora en el contenedor redis vamos a hacer dos cosas, ejecucion como usuario no root y limitar las capacidades del kernel con el flag --cap-drop
- <img src="images/11.png">


Ahora en el contenedor db vamos a poner el modo solo lectura y configurar para que el usuario no sea root
- <img src="images/12.png">


ahora vamos a configurar mas el docker compose para limitar recursos, es decir, memoria y cpu, vamos a configurar un minimo de memoria con reservations y con limits vamos a establecer los maximos 
- <img src="images/13.png">
- <img src="images/14.png">
- <img src="images/15.png">


Ahora una vez hecho el docker-compose lo vamos a levantar y vamos a ver los cambios que hemos hecho, veremos como no podemos escribir 
- <img src="images/16.png">

ahora entramos en los contenedores para cer que no se puede escribir y que el usuario no es root

- <img src="images/21.png">

ahora vamos a comprobar haciendo docker inspect los limites de memoria y cpu 

- <img src="images/22.png">

### Realizar un análisis de vulnerabilidades y reflexionar la seguridad.
vamos a hacer analisis de las tres imagenes verificadas que hemos declarado en el docker compose 
- <img src="images/17.png">
- vemos como la imagen nextcloud tiene 0 vulnerabilidades criticas, 1 alta, 4 medias y 119 leves
- <img src="images/18.png">
- <img src="images/19.png">
- La imagen de mariadb tiene 3 criticas, 35 altas, 22 medias, 13 leves
### Intentar solucionar una de las vulnerabilidades.



Ahora vamos a hacer lo mismo pero con otro docker compose

### Explicar docker-compose
Voy a poner aqui el docker-compose entero:

```bash
  services:
  youtrack:
    image: jetbrains/youtrack:2022.3.65373
    container_name: youtrack
    hostname: youtrack
    user: 13001:13001 # this is the default UID:GUID; see https://hub.docker.com/r/jetbrains/youtrack/
    restart: unless-stopped
    ports:
      - 8080:8080 # web ui
    expose:
      - 8080
    volumes:
      - ${DOCKER_VOLUME_STORAGE:-/mnt/docker-volumes}/youtrack/data:/opt/youtrack/data
      - ${DOCKER_VOLUME_STORAGE:-/mnt/docker-volumes}/youtrack/conf:/opt/youtrack/conf
      - ${DOCKER_VOLUME_STORAGE:-/mnt/docker-volumes}/youtrack/logs:/opt/youtrack/logs
      - ${DOCKER_VOLUME_STORAGE:-/mnt/docker-volumes}/youtrack/backups:/opt/youtrack/backups
    deploy:
      placement:
        constraints:
          - node.labels.youtrack.data == true
    #networks:
    #  - proxy
    #labels:
      #  - traefik.enable=true
      #  - traefik.docker.network=proxy
      #  - traefik.http.routers.youtrack.rule=Host(`projects.example.com`)
      #  - traefik.http.services.youtrack.loadbalancer.server.port=8080
      #  # Part for local lan services only; disable to expose externally
      #  - traefik.http.routers.youtrack.middlewares=local-ipwhitelist@file

    networks:
      red1:
        external: true
```


Ahora coy a aexplicarlo:
se establece un servicio de Youtrack, que es un sistema de gestion de proyecto y seguimiento de errores desarrollado por jetbrains

- <img src="images/23.png">

Se usal al imagen en una version especifica
pone de nombre al contenedor youtrack, siendo el host dentro del contenedor youtrack 
Como usuario se usa el usuario por defecto no root
- <img src="images/24.png">

La opcion restart unless-stopped reinicia siepre el contenedor a no ser que los pares especificamente con docker stop
Se expone el puerto 8080 del host y del contenedor para acceder desde el navegador
se Declara el puerto 8080 internamente, es decir solo afecta a las redes de docker, 
hace 4 volumenes para mantener los datos en caso de perdidads usando la variable de entorno ${DOCKER_VOLUME_STORAGE} que apunta a un directorio en el host, cada volumen guarda directorios especificos del contenedor 





- <img src="images/25.png">

esta parte del docker compose esta comentada, por lo que no tendria efectos pero declara una red proxy y tiene declarado traefik que es un proxy inverso y balanceador de carga que gestiona el trafico en el contenedor entre otras cosas

y la red que se declara, debido a la opcion external:true obliga a que la red este creada previamente en docker 


### Ahora vamos a modificar el docker compose:
de aqui lo unico que podriamos poner es nuestra red creada en docker 

- <img src="images/26.png">


### Ahora vamos a securizar el docker compose entero
Lo que vamos a hacerle al docker compose va a ser limitar la cpu, limitar la memoria ocupada, y poner los volumenes en modo solo lectura, porque configurar que el usuario sea un usuario no root ya esta puesto.

- <img src="images/27.png">

- <img src="images/28.png">

una vez modificiado el docker compose, vamos a habilitira ell docker content trust para que nos obligue a que la imagen que se descarga sea verificada.
- <img src="images/30.png">

ahora haces docker compose up para levantar el conetendor 

- <img src="images/31.png">

Tenemos que cambiarle la ruta del volumen, por lo que ccuando se modifique la ruta en el docker compose tenemos que darle permisos, siendo el dueño el usuario 13001 que es el del contenedeor y darle los permisos necesarios para que pueda escribir 
- <img src="images/32.png">
- <img src="images/31.png">

### ahora vamos a hacerle una analisis con docker scout a la imagen para ver sus vulnerabilidades

Para ello suamos docker scout cve y el nombre de la imagen 
- <img src="images/33.png">
como se puede apreciar la imagen no es la mas segura del mundo, teniendo 33 vulnerabilidades criticas, 106 altas 112 medianas, y 35 leves, ahora vamos a ver que recomendaciones nos da 
- <img src="images/34.png">


### arreglar una vulnerabilidad de una imagen
como mi imagen he visto que se puede actualizar, voy a actualizarla para ver cuantas vulnerabilidades tiene una vez actualizada 

para ello hacemos un dockerfile que parta de esa imagen y la vamos a actualizar 

- <img src="images/35.png">
- <img src="images/36.png">


ahora volvemos a pasar el test de cve de docker scout y veremos como habran bajado las vulnerabilidades
- <img src="images/37.png">
como podemos ver, muchas vulnerabilidades que se podrian solucionar actualizando la version se han solucionado, se ha pasado de 33 criticas a 29 de 106 altas a 86 de 112 medias a 93
