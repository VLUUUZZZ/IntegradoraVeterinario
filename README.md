# Sistema de Veterinaria

Proyecto integrador de la materia de Aplicaciones Web. Es una API hecha con Spring Boot para una veterinaria.

Este es el avance, por ahora tiene la parte de recepcion, los catalogos del administrador y la atencion que hace el veterinario en la cita.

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
- Insumos: listar con su existencia, consultar, registrar, actualizar, activar o desactivar y registrar lotes
- Atenciones: listar, filtrar por especie, consultar, registrar, actualizar y activar o desactivar
- Atencion del veterinario: iniciar la cita, registrar notas clinicas, aplicar atenciones, registrar uso de insumos y terminar la cita

## Validaciones

- La mascota tiene que tener un dueño y una especie que existan
- No se puede borrar un dueño si tiene mascotas
- Un veterinario no puede tener dos citas al mismo tiempo
- Un veterinario inactivo no puede recibir citas nuevas
- Solo se pueden cambiar las citas que estan programadas
- Una atencion solo se aplica a las especies que tiene permitidas
- Si la atencion tiene edad minima la mascota la tiene que cumplir
- Si la atencion tiene intervalo ya tuvo que pasar ese tiempo desde la ultima vez
- No se puede usar un lote caducado
- No se puede usar mas de lo que hay en el lote
- Si la atencion necesita un insumo se descuenta de un lote vigente y si no hay no se registra
- Al terminar la cita queda por cobrar con el cargo de las atenciones y los insumos

## Falta

Usuarios e inicio de sesion, el cobro de la cita y el expediente de la mascota.
