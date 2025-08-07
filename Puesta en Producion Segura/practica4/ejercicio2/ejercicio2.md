# Práctica 4.2. Identificación de vulnerabilidades en fuentes abiertas

## Objetivo: Explorar bases de datos de vulnerabilidades como CVE y CWE para identificar fallos en software conocido.

Mis dos softwares escogidos son wordpress y microsoft office, dos softwares bastante conocidos y que como he podido observar tienen bastantes vulnerabilidades.

### La primnera vulnerabilidad es la: CVE-2024-11297

- ID de CVE: CVE-2024-11297

- Descripción: El plugin Page Restriction WordPress tiene un fallo de seguridad en versiones hasta la 1.3.6, que permite que cualquier persona, sin iniciar sesión, pueda ver información de publicaciones que deberían estar restringidas solo para administradores u otros usuarios con permisos altos.

- Fecha de Publicación: 20/12/2024

- Impacto: Explotando esta vulnerabilidad se permite al atacante no autenticado extraer datos sensibles de publicaciones que han sido restringidas a roles de mayor nivel, como administradores

- Vectores de Ataque: el atacante explota la vulnerabilidad a través de la función de búsqueda central de WordPress, un atacante puede acceder a contenido restringido sin necesidad de autenticación, explotando la falta de controles adecuados en el plugin afectado.

- Medidas de Mitigación o Parches Disponibles: Actualizar el plugin a la version mas reciente y revisar y ajustar las configuraciones de permisos y restricciones de contenido en WordPress

### Consultar la Enumeración de Debilidades Comunes (CWE)

- LA cwe asociada es la: CWE-200

- esta debilidad se basa en que se expone informacion sensible a gente que no esta explicitamente autorizada para ello 




### La segunda vulnerabilidad es la CVE-2022-21661
- ID de CVE: CVE-2022-21661

- Descripción: Debido a un saneo inapropiado en WP_Query, es posible realizar inyecciones sql es posible mediante plugins o temas

- Fecha de Publicación: 06/01/2022

- Impacto: Explotando esta vulnerabilidad se permite al atacante realizar inyecciones sql para permitir al atacante acceder o modificar informacion sensible en la base de datos de WP 

- Vectores de Ataque: El atacante explota la vulnerabilidad ma traves de plugins o temas que usen WP_query sin sanear, lo que permite codigo sql no autorizado

- Medidas de Mitigación o Parches Disponibles: Actualizar wordpress a la version 5.8.3

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 

- CWE-89 (Neutralización incorrecta de elementos especiales usados en un comando sql- inyeccion SQL)

esta debilidad abusa de las inyecciones sql permitindo comandos maliciosos para extraer informacin comprometida 



### La tercera vulnerabilidad es la CVE-2024-9047​

- ID de CVE: CVE-2024-9047​

- Descripción: El plugin WordPress File Upload es vulnerable al directory traversal (permite al atacante navegar por el sistema de archivos de la app estando fuera del area designada para la app) a través del archivo wfu_file_downloader.php. Esto permite que atacantes no autenticados lean o eliminen archivos fuera del directorio originalmente destinado

- Fecha de Publicación: 12/10/2024

- Impacto: Explotando esta vulnerabilidad se permite al atacante leer o eliminar archivos fuera del directorio en el que estan generando una inseguridad en el 

- Vectores de Ataque: el atacante explota la vulerabilidad en el archivo wfu_file_downloader.php del plugin, manipulando rutas de archivo para acceder a ubicaciones no autorizadas en el servidor

- Medidas de Mitigación o Parches Disponibles: Actualizar el plugin a la versión 4.24.12, actualizar php, y restringir el acceso a segun que directorios 
### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 

- CWE-22 (Neutralización incorrecta de elementos especiales usados en un comando sql- inyeccion SQL)

- esta debilidad permite al atacante hacer una ruta de acceso hacia un archivo restringido, el sistema no maneja correctamente los caracteres especiales (../) que se pueden usar en las rutas, lo cual es usado por el atacante para acceder a carpetas a las que no podria tener acceso 




## Ahora vamos a analizar tres vulnerabilidades de adobe acrobat reader


### La primera vulnerabilidad a analizar es la cve-2024-41832

- ID de CVE: CVE-2024-41832​

- Descripción: En versiones de adobe AR 20.005.30636, 24.002.20965, 24.002.20964, 24.001.30123hay una vulnerabilidad que permite a atacantes de forma remota provovar una lectura fuera de los limites de memoria al procesar pdf manipulados 

- Fecha de Publicación: 14/08/2024

- Impacto: Explotando esta vulnerabilidad permite a un atacante acceder a información confidencial del sistema, afectando a la seguridad de los datos 

- Vectores de Ataque: el atacante puede explotar esta vulnerabilidad enviando un documento PDF diseñado para que al ser abierto por la víctima, cause una lectura fuera de los límites de la memoria y revele información sensible.

- Medidas de Mitigación o Parches Disponibles: Actualizar adobe y evitar abrir pdf desconocidos o de fuentes no confiables

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 

- CWE-125 lectura fuera de limites

- esta debilidad hace que el atacante pueda leer datos antes del comienzo del buffer o mas alla del final




### la segunda vulenerabilidad es la CVE-2024-20735​ 

- ID de CVE: CVE-2024-20735​ 

- Descripción: Adobe AR presenta una vulnerabilidad que permite a atacantes remotos ejecutar código arbitrario en sistemas afectados.

- Fecha de Publicación: 15/02/2024

- Impacto: La explotación de esta vulnerabilidad podría permitir a un atacante ejecutar código malicioso en el contexto del usuario actual, aectando la seguridad del sistema.

- Vectores de Ataque: el atacante puede explotar esta vulnerabilidad enviando un documento PDF diseñado para que al ser abierto por la víctima, ejecute código malicioso en su sistema.

- Medidas de Mitigación o Parches Disponibles: Actualizar adobe y evitar abrir pdf desconocidos o de fuentes no confiables

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 

- CWE-94 Control de generación de código inadecuado

-  esta debilidad aparece cuando la aplicación o sistema toma datos de un usuario y los usa para generar comandos o instrucciones que el sistema debe ejecutar, pero no verifica correctamente esos datos. Como resultado, un atacante puede insertar código malicioso en lugar de datos normales



### la tercera vulnerabilidad es la CVE-2024-20747

- ID de CVE: CVE-2024-20747

- Descripción: Una vulnerabilidad en Adobe AR permite a atacantes remotos provocar una fuga de memoria al procesar documentos PDF manipulados.

- Fecha de Publicación: 15/02/2024

- Impacto: explotando esta vulnerabilidad el atacante podría extraer infromacion sensible de la victima 

- Vectores de Ataque: el atacante puede explotar esta vulnerabilidad enviando un documento PDF diseñado para que al ser abierto por la víctima, genere una fuga de memoria y desvele datos sensibles

- Medidas de Mitigación o Parches Disponibles: Actualizar adobe y evitar abrir pdf desconocidos o de fuentes no confiables

### Consultar la Enumeración de Debilidades Comunes (CWE)

Primero vamos a buscar la cwe asociada a nuestro cve 

- CWE-125 Control de generación de código inadecuado

-  esta debilidad hace que el atacante pueda leer datos antes del comienzo del buffer o mas alla del final