# Literalura

## Descripción
Literalura es una aplicación de consola desarrollada en Java con Spring Boot que permite **consultar libros de la API Gutendex**, visualizar información de los libros y sus autores, y **persistir estos datos en una base de datos PostgreSQL**.  

Con esta app, el usuario puede:  
- Buscar libros por título y obtener detalles como autor, idioma y número de descargas.  
- Listar todos los libros previamente buscados y guardados.  
- Consultar los autores de los libros guardados.  
- Filtrar autores vivos en un año determinado.  

El proyecto está pensado para **aprender a consumir APIs externas, mapear JSON a objetos Java, manejar datos con JPA y Spring Data, y persistir información en PostgreSQL**.

---

## Problema que resuelve
Muchos lectores o desarrolladores quieren obtener información estructurada de libros de manera rápida y sencilla desde una API, además de poder **guardar los resultados para consultas posteriores**. Literalura automatiza este proceso, permitiendo:  
- Consultar libros sin necesidad de revisar manualmente la API.  
- Mantener un historial de libros y autores buscados.  
- Filtrar autores por criterios como año de vida, idioma, etc.  

---

## Tecnologías usadas
- **Java 17**  
- **Spring Boot** (para la gestión de dependencias, ejecución y JPA)  
- **Spring Data JPA** (para la persistencia y consultas de libros y autores)  
- **PostgreSQL** (base de datos relacional open source)  
- **Jackson** (para mapear JSON de la API a objetos Java)  
- **API Gutendex** (fuente de libros)  
- **Maven** (gestión de dependencias y build)  

---

## Funcionalidades principales
1. **Buscar libro por título**  
   - Consulta la API Gutendex y obtiene el primer resultado.  
   - Guarda el libro y su autor en memoria y en la base de datos.  

2. **Mostrar todos los libros buscados**  
   - Lista libros guardados hasta el momento.  

3. **Mostrar autores de los libros buscados**  
   - Lista todos los autores de los libros registrados.  

4. **Mostrar autores vivos en un año específico**  
   - Filtra los autores según su año de nacimiento y fallecimiento.  

---

## Uso
1. Clonar el repositorio y abrir en tu IDE.  
2. Configurar PostgreSQL y actualizar `application.properties` con tus credenciales:  

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
