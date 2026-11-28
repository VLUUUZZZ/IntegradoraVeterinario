# Sistema de Veterinaria

Proyecto integrador de la materia de Aplicaciones Web. Es una API hecha con Spring Boot para una veterinaria.

Este es el primer avance, por ahora tiene la parte de recepcion: especies, veterinarios, dueños, mascotas y citas.

## Que se necesita

- Java 21
- MySQL
- IntelliJ o cualquier IDE

## Como correrlo

1. Tener MySQL prendido. La base de datos veterinaria se crea sola.
2. Si su usuario y contraseña de MySQL no son root, cambiarlos en application.properties.
3. Correr la clase VeterinariaApplication o usar ./mvnw spring-boot:run

Para ver los servicios se puede entrar a http://localhost:8080/swagger-ui.html o importar en Postman el archivo Veterinaria.postman_collection.json

## Servicios del avance

- Especies: listar, registrar y actualizar
- Veterinarios: listar, consultar, registrar, actualizar y activar o desactivar
- Dueños: listar, buscar, consultar, registrar, actualizar, eliminar y ver sus mascotas
- Mascotas: listar, buscar, consultar, registrar y actualizar
- Citas: agendar, reprogramar, consultar, ver la agenda, cancelar y marcar que no asistio

## Validaciones

- La mascota tiene que tener un dueño y una especie que existan
- No se puede borrar un dueño si tiene mascotas
- Un veterinario no puede tener dos citas al mismo tiempo
- Un veterinario inactivo no puede recibir citas nuevas
- Solo se pueden cambiar las citas que estan programadas

## Falta

Usuarios e inicio de sesion, atenciones, vacunas, insumos, la parte del veterinario y los cobros.
