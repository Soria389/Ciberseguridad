# Práctica 4.1. Identificación de vulnerabilidades en fuentes abiertas

## Objetivo: Explorar bases de datos de vulnerabilidades como CVE y CWE para identificar fallos en software conocido.

Analizar vulnerabilidades conocidas en software ampliamente utilizado, comprendiendo su impacto y las medidas de mitigación aplicables.


### Primero vamos a coger tres vulneravilidades del software putty:


### La primera vulnerabilidad es la CVE-2024-31497:
- ID de CVE: CVE-2024-31497
- Descripción: En versionses de Putty desde la 0.68 hasta la 0.8, hay un fallo de seguridad en la forma en la que se generan algunos números aleatorios al firmar con ACDSA NIST P-521. Lo que hace que un atacante pueda descifrar la clave privada si logra obtener 60 firmas digitales
- Fecha de Publicación: 15/4/24 y actualizada el 20/06/24
- Impacto: Explotando esta vulnerabilidad puedes entrar por ssh a sistemas ajenos y suplantarle la identidad o robarle todos sus datos, o bien conseguir la clave ssh para entrar al github de la persona 
- Vectores de Ataque: ÇEl atacante necesita tener acceso a 60 firmas digitales generadasd por putty utilizando el metodo NIST P-521 para poder acceder, para ello el atacante puede ver mensajes firmados o si las firmas están disponibles públicamente, como en repositorios Git que utilizan SSH para firmar commits
- Medidas de Mitigación o Parches Disponibles: Se recomienda actualizar PuTTY a la versión 0.81

### Consultar la Enumeración de Debilidades Comunes (CWE)
Primero vamos a buscar la cwe asociada a nuestro cve 
<img src="images/image.png"> 
- Una vez hemos encontrado la debilidad vamos a listarla: en mi caso es la cwe 338 Uso de un generador de numeros pseudoaleatorios criptograficamente debil

- Es una debilidad bastante dura porque si los numeros generados pueden predecirse un atacante puede tanto descifrar claves, tokens de sesion, etc.
Esta cwe tiene varias medidas de mitigación como Usar generadores mas seguros, usar fuentes de entropia (nivel de azar) mas fiables. 


### La segunda vulnerabilidad sobre putty es la CVE-2021-36367
- ID de CVE: CVE-2021-36367


- Descripción:En PuTTY hasta la versión 0.75, es posible establecer una sesión SSH incluso si nunca se ha enviado una respuesta de autenticación válida


- Fecha de Publicación: 9/7/2021 y actualizada el 25/4/2024


- Impacto: Explotando esta vulnerabilidad un atacante puede controlar un servidor ssh y poder robar credenciales del usuario 


- Vectores de Ataque: El atacante una vez conseguido el control del servidor ssh del usuario y dado que PuTTY permite que la sesión continúe sin una respuesta de autenticación válida el atacante puede mostrar mensajes falsos pidiendo las credenciales validas y asi robandolas 


- Medidas de Mitigación o Parches Disponibles: Se recomienda actualizar PuTTY, y tambien asegurarse que la conexion al servidor ssh es al servidor propio verificando la huella digital.

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 
<img src="images/image copy.png"> 
- Una vez hemos encontrado la debilidad vamos a listarla: en mi caso es la cwe 345 Insuficiente verificacion de autencticacion de datos

- Esta debilidad sucede cuando un sistema utiliza un algoritmo de suma de verificación  o de integridad que no es lo suficientemente fuerte para detectar modificaciones maliciosas en los datos, lo que puede hacer que un atacante pueda modificar los datos y recalcular fácilmente el número de verificación para que parezca válido, sin que el sistema detecte la alteración.



### La última vulnerabilidad de putty a analizar es la CVE-2021-33500
- ID de CVE: CVE-2021-33500


- Descripción:En PuTTY antes de la versión 0.75 en windows, permite que servidores remotos provoquen una denegación de servicio (bloqueo de la interfaz gráfica de Windows) al hacer que la ventana de PuTTY cambie su título repetidamente a alta velocidad


- Fecha de Publicación: 21/5/2021 y actualizada el 21/5/2021


- Impacto: explotando esta debilidad lo que consigues es una denegación de servicio en PuTTY, que puede hacer que la interfaz gráfica del programa se congele o se vuelva extremadamente lenta.


- Vectores de Ataque: cuando el atacante tiene acceso remoto a noestro servidor ejecuten bucles infnitos de vambio de tuitulo por ejemplo para asi generar el ataque de denegacion de servicio 


- Medidas de Mitigación o Parches Disponibles: Actualizar PuTTY a la versión 0.75 o superior, donde la vulnerabilidad ya está corregida, evitar conectarse a servidores SSH desconocidos o no confiables y deshabilitar el cambio de título en PuTTY

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 
<img src="images/image copy 2.png"> 
- Una vez hemos encontrado la debilidad vamos a listarla: En esta vulnerabilidad no hay una cwe oficial asociada, preo usando la IA para facilitar nos dice que aunque no haya una debilidad asociada, puede estar relacionada con dos cwe que son la 703 y la 400

- la cwe 703 (manejo incorrecto de excepciones): PuTTY no maneja bien la sobrecarga de cambios de título y termina congelándose en lugar de limitar las actualizaciones.
- la we 400 (Consumo No Controlado de Recursos): Cambiar el título de la ventana a alta velocidad hace que Windows use demasiados recursos lo cual provoca lentitud o bloqueo del sistema.





## Ahora vamos a coger otras 3 vulnerabilidades pero ahora del software qlik sense


### la primera vulnerabilidad elegida de qlik sense es la CVE-2024-55580

- ID de CVE: CVE-2024-55580


- Descripción: esta vulnerabilidad afecta a usuarios de Qlik Sense Enterprise para Windows en versiones anteriores a November 2024 IR. Usuarios sin privilegios, pero con acceso a la red, podrían ejecutar comandos remotos que pueden causar daños en la alta disponibilidad, así como riesgos graves para la integridad y confidencialidad de los datos.


- Fecha de Publicación: 9/12/2024

- Impacto: La explotación de esta vulnerabilidad permite a atacantes remotos no autenticados ejecutar comandos arbitrarios en el sistema afectado

- Vectores de Ataque: El atacante necesita tener acceso a la red donde se encuentra el servidor de Qlik Sense, a través de este acceso, puede enviar comandos diseñados para aprovechar la vulnerabilidad y ejecutar código malicioso en el servidor.


- Medidas de Mitigación o Parches Disponibles: Actualizar Qlik Sense, restingir el acceso a la red y poner medidas de seguridad como cortafuegos

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 
<img src="images/image copy 3.png"> 
- Una vez hemos encontrado la debilidad vamos a listarla: la debilidad asociada es la cwe-94 control impropio de la generación de código 

- Esta debilidad ocurre cuando una aplicación permite la generación o ejecución de código de manera insegura, lo que permite a un atacante inyectar y ejecutar código arbitrario en el sistema.



### La segunda vulnerabilidad elegida de qlik sense es la CVE-2024-55579

- ID de CVE: CVE-2024-55579


- Descripción: esta vulnerabilidad afecta a usuarios de Qlik Sense Enterprise para Windows en versiones anteriores a November 2024 IR en la que un usuario sin privilegios, pero con acceso a la red, podría crear objetos de conexión que desencadenen la ejecución de archivos EXE arbitrarios.


- Fecha de Publicación: 9/12/2024

- Impacto: La exzplotacion de esta vulnerabilidad permite a un usuario no privilegiado con acceso a la red crear objetos de conexión maliciosos en Qlik Sense. Esto podría llevar a la ejecución remota de archivos EXE no autorizados, lo que comprometería la integridad y confidencialidad de los datos, la disponibilidad del sistema y el control total del servidor y potencial ejecución de código malicioso.

- Vectores de Ataque: Para explotar esta vulnerabilidad los atacantes acceden a traves de la red (Usuarios sin privilegios pueden enviar comandos maliciosos al servidor Qlik Sense.) y creando objetos de conexión que ejecuten archivos exe no autorizados

- Medidas de Mitigación o Parches Disponibles: Actualizar, rstringir acceso de red  y monitorear activdades sospechosas

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 
<img src="images/image copy 4.png"> 
- Una vez hemos encontrado la debilidad vamos a listarla: cwe-863 autorizacion incorrecta

- Esta debilidad aparece cuando el producto realiza una comprobaciónde seguridad y no la realiza correctamente permitiendo al atacante entrar con datos falsos.





### La tercera vulnerabilidad es la: CVE-2024-36077


- ID de CVE: CVE-2024-36077

- Descripción: Esta vulnerabilidad permite que antes de la version 14.187.4 un atacante remoto pudiera escalar privilegios debido a la validacion impropia


- Fecha de Publicación: 22/5/24

- Impacto: Explotando esta vulnerabiidad el atacante puede escalar privilegios y conseguir permisos de administrador y ejecutar comandos no autorizados 

- Vectores de Ataque: Para explotar esta vulnerabilidad el atacante abusa de la falta de validacion adecuada para manipular datos y obtener permisos mas altos 

- Medidas de Mitigación o Parches Disponibles: Actualizar version de qlik sense, monitoreo y auditoria para detectar actividades sospechosas y control de acceso para limitar los privilegios de los usuarios

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 
<img src="images/image copy 5.png"> 
- Una vez hemos encontrado la debilidad vamos a listarla: cwe-269 gesiton de privilegios indebida

- esta debilidad hace que el sistema no restringe correctamente quién puede hacer qué, es decir, puedes hacer csas de administrador sin ser administrador.




