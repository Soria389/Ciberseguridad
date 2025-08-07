### Practica 2 (CVS) 
### Jose Luis Soria Lozano

### para la practica de las ramas y adelante he usado otro repo al que no tenias acceso y te pongo aqui el link
https://github.com/PolitecnicoDAW-2024/ejercicioRamas.git

## Ejercicio 2.1.
Realiza la práctica guiada para configurar GIT en tu entorno de trabajo.

- Primero vemos que tenemos instalado github en nuestro equipo (para ello ejecutamos un "git --version")

    - <img src="images/gitversion.png">

- Despues configuramos los valores de nuestra cuenta de github

  - <img src="images/git1.png">

- Ahora configuramos que el editor de texto utilizado sea nano y a su vez creamos un alias para git status, (en  vez de git status ahora ponemos solo git st)

    - <img src="images/git2.png">
  
- Ahora guardamos nuestras credenciales en la cache para que se guarden durante 1 hora, asi no tendremos que poner nuestro usuario y contraseña
  
  -   <img src="images/git3.png">
  
- Finalmente creamis nuestro archivo .gitignore  para decirle a git los archivos y rutas que debe ignorar 

    - <img src="images/git4.png">


### Ejercicio 2.2.

Haciendo uso de algún proyecto “real”, demostrar que sabéis usar los comandos útiles de Git para observar el repositorio de dicho proyecto (git log, git diff, git blame y git show).
Por cada uno de estos 4 comandos, hay que evidenciar 4 capturas (junto a su explicación, ejemplo y todo lo que se desee aportar) de diferentes usos (opciones) del mismo comando.

  ## git log

Primera comprobacion:

en esta comprobacion pedimos mostrar todos los commits del proyecto en su totalidad

  - <img src="images/git6.png">

segunda comprobación:

aqui quiero ver solo los commits de un archivo en concreto

   -<img src="images/git7.png">


tercera comprobación:

Ahora vamos a ver los commits que le ha hecho el que parece ser el profesor de la alumna creadora de este proyecto (en este caso claudia) y el profesor se llama José, por lo que vamos a ver los commits que ha hecho José

  - <img src="images/git8.png">

Cuarta comprobación:

para ello vamos a usar el comando git log -p que lo que nos hace es mostrarnos los cambios en el codigo que se han realizado en cada commit y tambien hemos filtrado ver solo los commits que se han hecho de un archivo especifico 

  - <img src="images/git9.png">


## git diff

el git diff se usa para comprobar diferencias entre los estados del proyecto

mostramos diferencias entre el commit actrual y el commit anterior con git dff como primera comparación:

  - <img src="images/git10.png">

Ahora miramos los cambios que han habido en los dos ultimos commits viendo sus hashes  (con git log) como segunda comprobación:

  - <img src="images/git13.png">
  - <img src="images/git12.png">

Ahora vamos a hacer que se vea sin colores los cambios en los dos ultimos commits que hemos elegido como tercera comprobacion:

  - <img src="images/git14.png">
  
Y como ultima comprobacion vamos a usar el comando git diff --stat para que nos muestre un resumen de los cambios o entre dos puntos o entre el actual y el anterior

  - <img src="images/git15.png">


## git show


usando el comando git show vemos el contenido del ultimo commit hecho en el priyecto

  - <img src="images/git16.png">


como segunda comprobacion vamos a ver el contenido de un commit especifico

  - <img src="images/git17.png">
  - <img src="images/git18.png">


Ahora mostramos un commit relativo al actual

  - <img src="images/git20.png">


## git blame


Git blame muestra el historial de cambios en un archivo linea por linea


Primero vamos a ver el historial de un archivo

- <img src="images/git21.png">


Segundo vamos a ver el historial de un archivo pero quitando los objetos en blanco 

- <img src="images/git22.png">


Tercero vamos a ver el historial desde la linea 1 a la linea 10 

- <img src="images/git23.png">

y cuarto vamos a ver historial de un commit especifico de una archivo 

- <img src="images/git24.png">


### Ejercicio 2.2  Ejercicio Práctico: Uso de Comandos de Git y Gitflow (1.5 puntos)

Demuestre con ejemplos que sabe diferenciar los siguientes conceptos:

Resolver conflictos
Fast-forward
Squash

A partir de la figura que aparece a continuación (además, la rama master debe mantenerse en un repositorio GitHub privado), tenéis que hacer uso de TODOS los comandos y las opciones más útiles, para construir el siguiente proyecto siguiendo Gitflow (no usar extensiones de Gitflow, únicamente los comandos explicados en clase).
  -

 <img src="images/git25.png">


### Secuencia del proyecto

 - C1 (master): Primer commit del proyecto. Este commit añade la base del proyecto en el repositorio. (Tag: versión v1.0.0).
    - Primero creamos un repositorio nuevo y lo inicializamos con git init, le creamos un readme normal como base del proyecto y le hacemos el primer commit
   - <img src="images/git26.png">

 - C2 (develop): Creación de la rama develop. Después de este commit, las dos ramas principales están creadas.
   - creamos la rama developer con git branch y nos movemos a ella con git checkout:
   - <img src="images/git27.png">
 - C3 (graph_employee): Creación de una rama para añadir gráficos en la página de los trabajadores (creado por Programador Nº 2).
   - creamos la rama para los graficos de empleados, nos movemos hacia ella y metemos el archivo graficos, hacemos el 3 commit:
   - <img src="images/git29.png">
 - C4 (hotfix-negative-time): Creación de una rama para gestionar el caso en que un trabajador introduzca un valor negativo en una tarea.
   - Creamos una rama de arreglo para los casos de numeros negativos, metemos el archivo y hacemos commit
   - <img src="images/git30.png">
 - C5 (master): Integración del parche en la rama master. (Tag: versión v1.0.1).
   - nos movemos a la rama master y con merge integramos la rama hotfix
   - <img src="images/git31.png">
 - C6 (develop): Integración del parche en la rama develop.
   - <img src="images/git32.png">
 - C7 (task_type): Creación de una rama para añadir el tipo de tareas.
   - creamos y nos movemos a una nueva rama llamada task-type, metemos el archovo correspondiente, lehacemos commit y pusheamos
   - <img src="images/git33.png">
 - C8 (graph_employee): Último commit de la rama graph_employee.
     - nos volvemos a mover a la rama graph-employee, y hacemos la ultima modificacion del archivo y el ultimo commit
     - <img src="images/git34.png">
 - C9 (develop): Integración de la rama graph_employee en develop. Se elimina la rama graph_employee.
     - nos volvemos a cambiar a developer, integramos con merge la rama de graficos, hacemos el commit y borramos la rama con git branch -d y pusheamos para aplicar cambios 
     - <img src="images/git35.png">
 - C10 (task_type): Último commit de la rama task_type.
   - volvemos a cambiar a la rama task-type y hacemos la ultima modicicacion de archivo y el ultimo commit de esta rama
   - <img src="images/git36.png">
 - C11 (develop): Integración de la rama task_type en develop. 
   - nos cambiamos a la rama devloper y con merge integramos la tama task-type
   - <img src="images/git37.png">
 - C12 (release-V1.1): Creación de la rama para la versión 1.1.
     - creamos la rama nueva y nos situamos en ella, y lo comiteamos
     - <img src="images/git45.png">
 - C13 (export_csv): Creación de una rama para agregar una funcionalidad de exportar a CSV las tareas de un empleado durante un periodo.
     - <img src="images/git38.png">
 - C14 (release-V1.1): Parche para corregir un error en el gráfico cuando el trabajador no tiene tareas.
    - nos volvemos a situar en la rama release y aplicamos el parche necesario y commiteamos
   - <img src="images/git39.png">
 - C15 (master): Integración de la versión 1.1 en la rama master. (Tag: versión v1.1). 
   - nos vamos a la rama master y con merce itegramos la version 1.1 con el commit, la tageamos como version1.1 y pusheamos
   -  <img src="images/git40.png">
 - C16 (develop): Integración del parche de la versión 1.1 en la rama develop.
   - nos movemos a la rama developer e integramos tambien el parche en la rama, commiteamos
   - <img src="images/git41.png">
 - C17 (export_csv): Último commit de la rama export_csv.
   - nos volvemos a cambiar a la rama csv, aplicamos los cambios finales y hacemos commit
    - <img src="images/git42.png">  
 - C18 (develop): Integración de la rama export_csv en develop.
   - nos vamos a la rama develop e integramos la rama csv en develop 
     -  <img src="images/git43.png">

Ahora una vez acabado el proyecto vamos a mostrar el esquema que quedaria usando git log y algunas especificaciones 

- <img src="images/git44.png">


### Práctica 2.4. Configurando hooks de GIT (1 punto)
  En esta práctica, aprenderás a configurar y utilizar hooks en GIT para automatizar tareas comunes en tu flujo de trabajo. Los hooks son scripts que GIT ejecuta automáticamente en ciertos puntos del ciclo de vida de los commits y otras acciones de GIT.

### Objetivos:
  - Configurar un hook pre-commit para verificar el formato del código antes de permitir un commit.
- Configurar un hook commit-msg para asegurar que los mensajes de commit sigan un formato específico.
- Configurar un hook post-merge para ejecutar pruebas automatizadas después de una fusión.
### Instrucciones:
-Crea un repositorio GIT nuevo o utiliza uno existente.

-Navega al directorio .git/hooks dentro de tu repositorio.

-Copia y pega los siguientes scripts en los archivos correspondientes dentro del directorio .git/hooks:
- <img src="images/hook1.png">
- hemos creado los scripts y los hemos hecho ejecutables


Ahora vamos a demostrar el funcionamiento del script pre.commit, configurado para que si hay un error de sintaxis en python o javascript no nos deje hacer el commit 
-

- <img src="images/hook3.png">
- <img src="images/hook2.png">

Ahora vamos a demostrar el funcionamiento del script commit msg

- <img src="images/hook4.png">
- <img src="images/hook6.png">
- <img src="images/hook5.png">


y por ultimo demostramos el funcionamiento del script post merge

- <img src="images/hook7.png">
- <img src="images/hook8.png">
- <img src="images/hook9.png">
- <img src="images/hook10.png">

### Práctica 2.5. Configurando hooks usando Husky (1 punto)

En esta práctica, aprenderás a configurar y utilizar Husky para gestionar hooks en GIT de manera más sencilla y eficiente. Husky es una herramienta que facilita la creación y gestión de hooks en GIT, permitiendo automatizar tareas comunes en tu flujo de trabajo.


### Objetivos:

- Instalar Husky en un proyecto GIT.
- Configurar un hook pre-commit para verificar el formato del código antes de permitir un commit.
- Configurar un hook commit-msg para asegurar que los mensajes de commit sigan un formato específico.
- Configurar un hook post-merge para ejecutar pruebas automatizadas después de una fusión.

Primero instalamos y iniciamos husky en nuestro proyecto GIT
<img src="images/husky1.png">

ahora hacemos un hook de pre commit para que al hacer commit se ejecute el hook que a su vez ejecurtara eslint y prettier para ver si esta todo en orden

- <img src="images/huky2.png">
- <img src="images/husky3.png">

ahora hacemos lo mismo pero con el mensaje del commit usando la herramienta commitlint
- <img src="images/husky4.png">
- <img src="images/husky5.png">


y ahora lo mismo con el merge para ello usamos la herramienta jestlint

- <img src="images/husky6.png">
- <img src="images/husky7.png">
- <img src="images/husky8.png">


### Práctica 2.6. Firmando commits (1.5 puntos)
En esta práctica, aprenderás a firmar tus commits en GIT utilizando GPG (GNU Privacy Guard) para asegurar la autenticidad e integridad de tus cambios. Firmar tus commits añade una capa adicional de seguridad y confianza, permitiendo a otros verificar que los commits realmente provienen de ti. Además, podrás ver la verificación de tus commits firmados en plataformas como GitHub.


Objetivos:
- Generar una clave GPG si no tienes una.
- Configurar GIT para usar tu clave GPG.
- Firmar tus commits con GPG.
- Verificar la firma de tus commits en GitHub.

Primero generamos una clave gpg 
- <img src="images/gpg1.png">

Ahora configuramos git para usar la clave 
- <img src="images/gpg2.png">

nos vamos a la pagina de git y ponemos nuestra clave gpg en github
- <img src="images/gpg.png">

Ahora vemos como al hacer commit primero nos salta una ventana para escribir nuestra clave para firmarlo 
- <img src="images/gpg3.png">

Ahora con el comando git log, le vamos a pedir que me enseñe la firma del ultimo commit:

- <img src="images/gpg4.png">


### Práctica 2.7. Securizando GIT: Git-Secrets (1.5 puntos)

En esta práctica, aprenderás a utilizar git-secrets para evitar que información sensible, como claves API y contraseñas, se incluya accidentalmente en tus commits de GIT. git-secrets es una herramienta que escanea tus commits y previene que información sensible sea añadida al repositorio.

Objetivos:
- Instalar git-secrets en tu sistema.
- Configurar git-secrets en un repositorio GIT.
- Añadir patrones para detectar información sensible.
- Probar git-secrets para asegurarte de que funciona correctamente.

Primero instalamos git secrets y lo configuramos en nuestro repositorio GIT
- <img src="images/gits1.png">


Ahora lo que haremos es hacer un commit con informacion privada y vemos que el git secrets lo va a bloquear
- <img src="images/gits2.png">
- pero no consigo que me frene el commit, si hago un archivo con una posible contraseña, hagu uso del comando git secrets --scan que supuestamente esacanea el archivo para ver si hay alguna informacion comprometida, me detecta que hay una posible contraseña, pero si hago commit me lo acaba haciendo porque no se si el script del hook (con permisos de ejecucion y todo) no esta bien configurado o que el propio git secrets esta mal configurado (he cambiado de repo y ahora me ha cancelado el commit)
- <img src="images/gits4.png">

ahora vamos a añadir uno personalizado para ver si nos cancela el commit, en ese, le he pedido a una ia que me haga un patron de palabras o frases que tenga un guion
- <img src="images/gits3.png">
  - <img src="images/gits5.png">

Ahora vemos si al hacer el commit no nos deberia de dejar porque hemos hecho un patron personalizado que detecta como sensibles la cadena password=xxxxxxx

  - <img src="images/gits6.png">