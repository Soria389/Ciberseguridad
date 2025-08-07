# PRÁCTICA 4.1. SQL Injection (3 puntos)

## PRÁCTICA 4.1.1 SQLMap Práctico (1 puntos)

### PRÁCTICA 4.1.1 SQLMap Práctico (1 puntos)
a) Instalación y Configuración de DVWA
- para ello vamos a usar los docker compose que se nos ha dado y accedemos a el desde una maquina kali poniendo la ip del anfitrión

    - <img src="img/image.png">

    - <img src="img/image copy.png">

- Entramos con las credenciales admin password

b) Configuración del Proxy con Burp Suite

- Para ello entramos a burp suite y vamos a la pantalla proxy y abrimos un navegador (chronium) y ya podriamos si lo deseamos capturar el trafico:

    - <img src="img/image copy 2.png">

    - <img src="img/image copy 3.png">


c) Captura de Tráfico:

- Tendriamos que darle a intercept on y en el chronium tenemos que hacer submit a una tarea, ya sea en el login o hacer submit en otro lado y nos redirige a burpsuite de esta manera:
    - <img src="img/image copy 4.png">

d) Extracción de Cookies y Token de Sesión

- Como bien se ve en la captura del apartdo c vemos como esta señalada la cookie rn intercept mas concreto buscamos el security y el PHPSESSID 

e) Ejecución del Ataque con SQLMap

Con la información obtenida (cookies y parámetros de sesión), procederemos a ejecutar SQLMap en diversas fases. A continuación se describen los pasos y comandos utilizados:

- Enumeración de Bases de Datos: Debes Listar las bases de datos, entre las cuales se debería encontrar la base de datos dvwa.
    - <img src="img/image copy 5.png">
    - <img src="img/image copy 6.png">

- Enumeración de Tablas de la Base de Datos: Con la base de datos identificada, ahora debemos listar las tablas de la misma. Verás una lista de tablas, identificándose la tabla users entre otras.
    - <img src="img/image copy 7.png">
    - <img src="img/image copy 8.png">

- Enumeración de Columnas de una Tabla Específica: Una vez localizada la tabla users, extraemos las columnas disponibles, entre las cuales se deberían identificar campos como user y password.
    - <img src="img/image copy 9.png">
    - <img src="img/image copy 10.png">


- Volcado de Datos de la Tabla Objetivo: Finalmente, extrae los datos específicos (usuarios y contraseñas) de la tabla users: obteniendo la información de los usuarios y contraseñas (estas últimas estarán cifradas).
    - <img src="img/image copy 11.png">

    - <img src="img/image copy 12.png">
- vemos como lo que nos da son los hashes en md5 pero el propio sqlmap y nos ofrece crackearlo, daremos que si 
    - <img src="img/image copy 13.png">


f) Refinamiento de SQLMap
- Enumeración de Columnas de una Tabla Específica: Una vez localizada la tabla users, extraemos las columnas disponibles, entre las cuales se deberían identificar campos como user y password.
- Volcado de Datos de la Tabla Objetivo: Finalmente, extrae los datos específicos (usuarios y contraseñas) de la tabla users: obteniendo la información de los usuarios y contraseñas (estas últimas estarán cifradas).

f) Refinamiento de SQLMap

- Modificación de Flags en SQLMap: Ejecución de comandos con los flags --level y --risk diferentes para observar cómo varía la cantidad y profundidad de la información extraída. Explica para qué sirven estos flags.
- Simulación de Errores: Intenta modificar valores de cookies o parámetros URL para simular errores. Documenta qué tipo de mensajes de error son retornados y cómo se podrían interpretar para mejorar la seguridad.


### PRÁCTICA 4.1.2 SQLMap Teórico (1 punto)
A continuación se proponen diversas preguntas que combinan aspectos teóricos y prácticos, con un énfasis especial en la parte práctica del ejercicio:

1. ¿Qué es una inyección SQL ciega y en qué se diferencia de una inyección SQL clásica 
    - 
    -   Una inyección sql ciega es un tipo de ataque en el cual la base de datos NO te da feedcakc, es ecir, no te muestramensaje de error como bien puede acer la inyeccion sql normal (error de sintaxis por ejemplo) por lo que es mas dificil de explotar, en caso de dwa la diferencia con la inyeccion normal es que en la url, en el apartado id puedes manipularlo y conseguir po ejemplo todos los usuarios de una tabla, mientras que la inyeccion sql ciega solo te diria si el usuario existe o no existe.


2. Explica el propósito de utilizar Burp Suite en este ejercicio. ¿Qué información crítica se obtiene mediante este proxy
    - 
    - Usando burpsuite lo que conseguimos es poder interceptar las peticiones que hagamos en nuestro navegador (en caso de burpsuite nos da chronium), para que os sea mas sencillo tanto hacer ataques de sql injection (puedes modificar el parametro id mandandolo a repater), como poder interceptar las cookies para sqlmap

3. ¿Por qué es indispensable disponer de una sesión activa al atacar una aplicación como DVWA?
    - 
    - Porque si no inicias sesion no puedes acceder a los formularios de ataque, porque la cookie de sesion se da al iniciar sesion la cual es fundamental para interceprtarla en niveles medium y high y poder atacar (en nivel low solo e requiere de la cookie de usuario que da php)
4. Describe el rol del token de sesión y de la cookie PHPSESSID en el contexto del ataque. ¿Cómo afectan estas a la autenticación y a la ejecución de la inyección?
    - 
    - LA cookie PHPSESSID es una cookie de sesion de usuario que da php cuando ya has iniciado sesion, se guarda en el navegador y es la misma siempre que realices cualquier peticion lo cual es indispensable para poder siquiera navegar en cualquier página, y el token de sesion es un valor aleatorio generado por el servidor que se vincula a la sesion activa, en niveles medio o high de dvwa se puede llegar a pedir para autenticar que eres el propietario de la sesión
5. Detalla los pasos para configurar el proxy en el navegador y explicar cómo se intercepta el tráfico de DVWA.
    - 
6. Describe el proceso de captura de una petición mediante Burp Suite. ¿Qué elementos de la cabecera HTTP son fundamentales para la ejecución del ataque con SQLMap?
    - 
7. ¿Qué significa el flag --dbs y cuál es el objetivo de listar las bases de datos del servidor?
    - 
    - el flag --dbs es un flag de sqlmap que te saca las bases de datos que haya en un servidor, el objetivo de listar las bases de datos de un servidor es pder acceder a la base de datos de la propia página para poder acceder a los usuarios y contraseñas para poder capturarlas
8. Explica la diferencia entre los flags -D, -T y --columns en SQLMap y cómo se relacionan en el flujo de extracción de información.
    - 
    -D es el nombre de la base de datos que queramos, (previamente extraidas)
    -T es el nombre de las tablas que obtenemos con el flag --table (para ello tendiramos tambien que usar el -D para especificar la base de datos, va incrementando) y --columns extrae las columnas de la tabla que hayamos especificado con -T de la base de datos especificada con -D
9. ¿Qué hace la flag --dump y cómo se relaciona con el objetivo final del ejercicio (obtener usuarios y contraseñas)?
    - 
    - la flag --dump te vuelca los datos que haya en una columna, se usa para poder acceder al hash de las columnas que hayamos obtenido con --columns y hayamos especificado en el comando con -C para despues descifrarlas con john the ripper u otra cosa


### PRÁCTICA 4.1.3. SQLMap Avanzado (1 punto)
Desarrolla una mini guía de opciones avanzadas de uso de SQLMap, es importante que razones qué estás haciendo y por qué. Documentate de fuentes externas: Blogs, VideoTutoriales, IAs, pero es imprescindibles que generes tu propia base de datos de referencias, es decir, de dónde has extraído la información (y comprueba la veracidad).

Debes realizar una demo práctica de opciones avanzadas, para ello aparte de la mini guía, puedes grabar un pequeño vídeo o capturas de pantalla mostrando las opciones avanzadas y sus usos.

Las mejores guías se expondrán en clase.