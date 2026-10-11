# Ejercicio 2.1.2 - Gestor de Conexiones a Base de Datos Simple
## Contexto del Problema
- En un sistema de software tradicional, abrir y cerrar constantemente conexiones físicas a una base de datos local reduce drásticamente el rendimiento operativo. Se requiere un canal centralizado que controle el acceso al repositorio de datos.
## Objetivo
- Aplicar el patrón Singleton para encapsular un recurso costoso y garantizar un punto único de control de acceso.
### Requisitos funcionales:
* Simular la apertura y el establecimiento de una única conexión física a la base de datos.
* Proveer métodos para ejecutar operaciones genéricas de consulta y actualización utilizando siempre la misma conexión activa.
### Restricciones técnicas:
* El objeto gestor de conexiones no debe poder duplicarse ni instanciarse libremente desde diferentes módulos del código cliente.
* El estado actual de la conexión debe mantenerse sincronizado a través de la única instancia existente en todo momento.
# Salida por Consola
<img width="1221" height="253" alt="Captura de pantalla 2026-10-11 161050" src="https://github.com/user-attachments/assets/a3b0e751-3aa7-412d-9c74-5061d25656b5" />
