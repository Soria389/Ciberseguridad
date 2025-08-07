# Práctica 4.3: Evaluación de Amenazas, Vulnerabilidades y Riesgos

## Objetivo
Comprender la relación entre vulnerabilidades, amenazas y riesgos en sistemas informáticos, aplicando conocimientos del Esquema Nacional de Seguridad (ENS), Common Vulnerabilities and Exposures (CVE), Common Weakness Enumeration (CWE) y OWASP Top Ten.



## Mi software a analizar es apache

### La primera vulnerabilidad es la CVE-2025-29891

- **ID de la vulnerabilidad** (CVE-ID o CWE-ID)
    -  ID CVE: CVE-2025-29891
    -  ID CWE: CWE-164
- **Descripción del fallo**: Esta vulnerabilidad permite a un atacante incluir encabezados específicos de Camel, quiere decir que un atacante pueda incluir parámetros en las solicitudes HTTP enviadas a la aplicación y va a ser traducidos en encabezados
- **Componentes afectados** (versión, módulo específico, etc.): esta vulnerabilidad afecta en apache camel desde las versiones 4.10.0 a 4.10.2, 4.8 a 4.8.5 y 3.10 a 3.2.4
- **Impacto potencial**: el impacto potencial puede ser variable, siendo una inyeccion de comandos, inyecciones sql, modificacion de ficheros importantes o errores de denegacion de servicios 
- **Referencias** (fuente oficial o bases de datos de vulnerabilidades): 
https://www.cve.org/CVERecord?id=CVE-2025-29891
https://cwe.mitre.org/data/definitions/164.html


### La segunda vulnerabilidad es la CVE-2025-27867
- **ID de la vulnerabilidad** (CVE-ID o CWE-ID)
    -  ID CVE: CVE-2025-27867
    -  ID CWE: CWE-79
- **Descripción del fallo**:  el plugin Apache Felix HTTP Webconsole maneja la entrada de datos al generar páginas web. Si no se neutralizan correctamente ciertos caracteres especiales, un atacante podría inyectar código JavaScript malicioso
- **Componentes afectados** (versión, módulo específico, etc.): esta vulnerabilidad afecta en apache Felix HTTP Webconsole desde la versión 1.X hasta la 1.2.0.
- **Impacto potencial**: robo de cookies de sesion de adm., redirigir a sitios maliciosos
- **Referencias** (fuente oficial o bases de datos de vulnerabilidades): 
https://cwe.mitre.org/data/definitions/164.html



### La tercera vulnerabilidad es la CVE-2025-25069
- **ID de la vulnerabilidad** (CVE-ID o CWE-ID)
    -  ID CVE: CVE-2025-25069
    -  ID CWE: CWE-115 Mala interpretación del input
- **Descripción del fallo**:  esta vulnerabilidad hace que apache Kvrocks no detecte si "Host:" o "POST" aparecen en las solicitudes RESP, por lo que es posible enviar una solicitud HTTP válida que también sea interpretada como una solicitud RESP válida
- **Componentes afectados** (versión, módulo específico, etc.): esta vulnerabilidad afecta en apache kvrocks desde la versión inicial hasta la 2.11
- **Impacto potencial**:  envio de solicitudes HTTP que Kvrocks interpreta como comandos válidos, ataques SSRF
- **Referencias** (fuente oficial o bases de datos de vulnerabilidades):  
https://cwe.mitre.org/data/definitions/164.html


Ahora vamos a hacer la tabla de relación entre vulnerabiidad y amenaza

| **Vulnerabilidad**  | **Amenaza Potencial** | **Impacto** |
|---------------------|----------------------|------------|
| **Inyección de encabezados en Apache Camel** | el atacante puede incluir encabezados específicos en solicitudes HTTP para alterar el comportamiento de la aplicación. | Inyección de comandos, inyección SQL, modificación de archivos críticos, denegación de servicio (DoS). |
| **Cross-Site Scripting (XSS) en Apache Felix HTTP Webconsole** | el atacante inyecta código JavaScript malicioso en páginas web generadas por Apache Felix HTTP Webconsole. | Robo de cookies de sesión de administradores, redirección a sitios maliciosos. |
| **Cross-Protocol Scripting en Apache Kvrocks** | el atacante puede enviar solicitudes HTTP válidas que Kvrocks interprete como comandos RESP legítimos. | Ejecución de comandos no autorizados, ataques SSRF. |
