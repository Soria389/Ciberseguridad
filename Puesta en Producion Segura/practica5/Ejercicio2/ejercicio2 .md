# PRÁCTICA 4.2. Ataques offline y online (4 puntos)
## PRÁCTICA 4.2.1. Ataques prácticos (2 puntos)
### PRÁCTICA 4.2.1.1 Ataque offline con John the Ripper (1 punto)
En esta práctica se generan contraseñas cifradas (hashes) usando distintos algoritmos (MD5, SHA1, SHA256, bcrypt, etc).

A continuación se muestra la debilidad de las contraseñas, las cuales no deberían NUNCA ser almacenadas en una base de datos.

Las herramientas necesarias en Kali Linux que usaremos son las siguientes:

| Herramienta           | Uso                                      |
|------------------------|-------------------------------------------|
| `openssl`             | Generar hashes comunes (MD5, SHA*)        |
| `mkpasswd` (de `whois`) | Generar hashes bcrypt                    |
| `htpasswd` (de `apache2-utils`) | Crear hashes tipo Apache (MD5, SHA) |
| `John the Ripper`     | Crackear los hashes                       |

1. Generar hashes

Primero vamos a generar un hash md5 usando openssl de una palabra que queramos:

- <img src="img/image.png">

ahora los hacemos con sha1 y sha256:
- <img src="img/image copy.png">

ahora haremos el hash con bcrypt usando mkpasswd (nos va a pedir la contraseña en vez de ponerla en el propio comando) y vamos a sacar un hash tipo Apache (MD5 base64) con htpasswd
(este va con usuario al ser apache)

- <img src="img/image copy 2.png">


2. Vulnerabilidad de passwords con John the Ripper
Primero hemos cambiado las contraseñas por mipasswd porque la mia no estaba en john

ahora la vamos a meter en ficheros separdos porque lo he intentado meter todo en un fichero y solo me saca una contraseña, que es la de md5
- <img src="img/image copy 3.png">

ahora vamos a lanzar john the ripper para ver que nos saca as contraseñas

- <img src="img/image copy 4.png">

- <img src="img/image copy 5.png">

- <img src="img/image copy 6.png">

- <img src="img/image copy 7.png">

- <img src="img/image copy 8.png">

La tabla comparativa de seguridad de las contraseñas según su cifrado.
| Algoritmo     | Comando para crear         | ¿John lo soporta? | Observaciones               | Resultado obtenido | Tiempo dedicado |
|---------------|-----------------------------|--------------------|-----------------------------|--------------------|-----------------|
| MD5           | `openssl dgst -md5`         | ✅                 | Muy rápido                  | `123456`           | menos de 1 segundo      |
| SHA1          | `openssl dgst -sha1`        | ✅                 | Común                       | `qwerty`           | menos de 1 segundo     |
| bcrypt        | `mkpasswd -m bcrypt`        | ✅                 | Lento                       | `contraseña123`    | 1 minuto 03 seg       |
| Apache MD5    | `htpasswd -nbm`             | ✅                 | Muy usado en servidores     | `admin`            | x     |


### PRÁCTICA 4.2.1.2 Ataque online con Burp Suite e Intruder (1 punto)
1. Realizar un ataque de fuerza bruta online contra un formulario de login, utilizando diccionarios personalizados generados con Cewl, y detectar credenciales válidas mediante análisis de la respuesta del servidor.

Primero vamos ha hacer los dos diccionarios que nos dice en el enunciado de la practica con cewl:
- <img src="img/image copy 9.png">


Ahora hacemos la captura de petición de login con Burp Suite
- Para ello tenemos que asegurarnos que todo el trafico pase por el proxy

- <img src="img/image copy 10.png">

vemos como estamos en el formulario y ponemos el intercept en on para que el trafico en vez de entrar en la pagina se vaya al proxy:

- <img src="img/image copy 11.png">

ahora tenemos que mandarlo al intruder con click derecho y asi podemos cargar los payload que queramos.

- <img src="img/image copy 12.png">
vemos como hemos cargado ya la libreria (en este caso marca) , probaremos a ver si nos saca la contraseña:
le damos a start attack

- <img src="img/image copy 13.png">
vemos que todo los intentos nos  devuelve 200 y la longitud de la respuesta es la msma casi por lo que no ha podido encontrar esa respuesta, proaremos con la otra biblioteca 
hemos acabado usando una pagina aparte con dorks para que contrnga contraseñas reales:
- <img src="img/image copy 14.png">
volvemos a intentar el ataque:
- <img src="img/image copy 15.png">
vemos como la palabra password tiene una longityud anormal por lo que la podemos marcar como principal sospechosa, vamos a hacer login en dvwa para ver si lo hemos hecho bien:
- <img src="img/image copy 16.png">
Durante el ataque, deberás identificar la respuesta que indique un login exitoso. Para ello, observa:

- Código de estado HTTP: Por ejemplo, si todos los intentos fallidos devuelven 200 OK, pero uno devuelve 302 Found, es posible que el 302 indique una redirección posterior al login exitoso.
- Longitud de la respuesta: Las respuestas exitosas pueden diferir en longitud respecto a las respuestas fallidas.
- Contenido de la respuesta: Busca mensajes distintos como “Welcome”, “Dashboard”, etc.


## PRÁCTICA 4.2.2. Ataques teoría (1 punto)
Responde brevemente las siguientes preguntas. Justifica cuando se indique. Busque información complementaria del vocabulario o términos que desconozca.

# Preguntas teóricas sobre ataques a credenciales

<details>
<summary>¿Cuál es la diferencia entre un ataque offline y un ataque online a credenciales?</summary>

El ataque ofline se basa en intentar obtener una contraseña en nuestro porpio equipo, es decir, necesiatas sacar todo lo necesario del equipo victima y en el equipo local con herraminetas como john the ripper extraes la contraseña desencriptada, mientras el ataque online se basa en librerias, es decir, o generas tu propia libreria o usando alguna que haya puedes realizar el ataque directamente en la pagina objetivo haciendo pruebas con las contraseñas que haya guardadas en el diccionario

</details>

---

<details>
<summary>¿Qué ventaja ofrece el uso del diccionario rockyou en pruebas de fuerza bruta?</summary>
En que el diccionario rockyou es un diccionario especifico para realizar pruebas de 
fuerza bruta, puesto a que esta en texto plano(util para usar varias herramientas como john hydra etc), tiene millones de contraseñas simples que en pruebas es comun, 
esta sacada de una base de datos real
</details>

---

<details>
<summary>¿Qué información nos proporciona hash-identifier y por qué es relevante antes de usar John the Ripper?</summary>
hash identifier nos dice el formato de hash que tenemos, md5 sha1, etc lo que es muy util a la hora de usar john
porque le puedes especificar en el comando el formato en el que esta el hash y le costara muchisim menos
descifrar la contraseña en txto plano
</details>

---

<details>
<summary>¿Por qué un código de estado HTTP 302 Found puede indicar un inicio de sesión exitoso en un ataque de diccionario?</summary>
Porque el código ese indica una redireccion de páginas, es decir el servidor hacela peticion para redirigir al usuario a otra url, 
algo lógico si has hecho bien el login puesto que te envia a la tipica página de home o admin o para las credenciales que pongas

</details>

---

<details>
<summary>¿Qué precauciones éticas y legales deben tenerse en cuenta al realizar este tipo de prácticas en entornos reales? (0.5 puntos)</summary>
Haciendo este tpo de practicas en entornos reales tenemosque tener en cuenta que son acciones ilegales y una mala accion puede perpetar en una caida de un servidor o en una fuga de datos, ahora si tenemos autorización hay que seguir teniendo cuidado de esas mismas cosas porque una caida de servidor impediria el trabajo y tener precaucion en documentar 
</details>

---

<details>
<summary>Explora cómo cambiaría tu estrategia si las contraseñas estuvieran “salteadas” (salted). ¿Qué dificultades añade el uso de salt y cómo podrías adaptarte?</summary>

Un salt e una cadena aleatoria que se le añade a una contraseña antes de haseharla y cambiaria mi seguridad, para usar contraseñas como john si ponemos el formato adecuado podemos tambien averiguarla aun con el salt, ahora si el salt es un valor aleatorio por usuario y unico, es muy dificil de averiguar con john 
</details>

---

<details>
<summary>¿Cómo impactaría el uso de GPUs o clusters de computación en la velocidad de un ataque offline con John the Ripper? Describe al menos dos formas de escalar tu ataque.</summary>
El uso de gpus hace que puedas descifrar muchisismas más contraseñas por segundo lo que le da mas velocidad
- Las formas de escalar un ataque pueden ser usar hashcat (herramnienta de recuperacion de contraseñas) con gpu moderna en lugar de cpu
- Con cluster de computacion, teniendo conectados muchos ordenadores aceleras el proceso de capturar contraseñas 
</details>

---

<details>
<summary>¿Qué ventajas y desventajas tiene un ataque híbrido (combinando reglas de mangling con diccionarios) frente a uno puramente de diccionario o puramente de fuerza bruta? Proporciona ejemplos de reglas útiles.</summary>
Un ataque hibrido tiene como ventajas el ser mas eficaz y rapido para contraseñas comunes y como desventajas es mas lento que un ataque diccionario y es menos eficaz porque puede perder contraseñas mas complejas que en un ataque puramente de fuerza bruta
</details>

---

<details>
<summary>Imagina que el formulario de login de Mutillidae II aplicara un límite de tres intentos antes de bloquear la IP. ¿Cómo sortearías esa restricción para continuar tu ataque online?</summary>
usando proxchain para ir cambiando de ip, refrescando cada dos intentos para no estar baneado nunca
</details>

---

<details>
<summary>Describe cómo detectarías y diferenciarías en tus logs un ataque de diccionario con Burp Suite de un acceso legítimo de un usuario.</summary>
Principalmente podemos ver en los logs que si hay 50 intentos o 80 intentos en un segundo podemos  saber que se esta realizando un ataque, lo que no sabriamos es si es fuerza bruta o diccionario, pero si encima vemos que los intentos de sesion son de contraseñas comunes que puedan estar en los diccionarios podriamos saber ques un ataque de diccionario

</details>

---

<details>
<summary>Más allá de capturar la contraseña, ¿qué información extra podrías inferir de la respuesta HTTP (cabeceras, tiempos de respuesta, tamaño de contenido) para enriquecer tu ataque?</summary>

Podemos fijarnos n las cookies para ver si es una sesion valida o no, viendo el tamaño del contenido nos dice si es un login exitoso o no.
</details>

--- 

### PRÁCTICA 4.2.3. Ataques offline y online Avanzado (1 punto)
Desarrolla una guía avanzada de ataques de contraseñas online y offline, enfocándote en las técnicas y herramientas más efectivas en contextos reales. El objetivo no es solo aplicar comandos, sino razonar, justificar y documentar qué haces y por qué.

El conjunto de herramientas es el siguiente:

| Tipo de ataque | Herramientas sugeridas                                                          |
|----------------|----------------------------------------------------------------------------------|
| Offline        | `john`, `hashcat`, `hydra` (modo offline), `crunch`                             |
| Online         | `hydra`, `Burp Suite Intruder`, `ffuf`, `wfuzz`, `python requests`              |

Teoría:
- ¿Qué herramienta usarías según el tipo de hash o endpoint? ¿Para qué sirve cada herramienta?
- ¿Cuándo conviene un ataque online vs offline?
- ¿Cómo combinar herramientas y reglas para maximizar resultados?
Demostración práctica (mínimo 2 ataques reales)

Realiza dos demostraciones reales, de uso de cada una de las herramientas anteriores y cómo las combinarias. No es necesario usar las siguientes herramientas porque ya lo hemos hecho en las prácticas anteriores: john, Burp Suite Intruder.

- Acompaña con capturas o un video corto (opcional pero valorado)
- Muestra evidencia del éxito (contraseña recuperada, token accedido, etc.)
- Explica cómo interpretaste los resultados (no solo que salió, sino por qué y cómo lo verificaste)
Base de datos de fuentes y referencias

1. Documenta correctamente de dónde sacaste la información: blogs, artículos, videos, papers, incluso prompts de IA. Crea una sección tipo bibliografía con:

- Fuente (URL o título)
-  Autor (si aplica)

Qué información te aportó y cómo la contrastaste o validaste