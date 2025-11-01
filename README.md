# Tp-Funcional-3k9

Trabajo Práctico sobre Programación Funcional (Java Streams) para la materia **Desarrollo de Software** (UTN).

**Alumno:** Adriel Espejo

## 📝 Descripción del Proyecto

Este proyecto aplica los conceptos de la programación funcional en Java (introducidos en Java 8) para resolver 4 casos prácticos. El objetivo principal es reemplazar la lógica imperativa (bucles `for`, `if` anidados) por un enfoque declarativo y más expresivo utilizando la **API de Streams**, **Lambdas** y **Collectors**.

## 🚀 Casos Prácticos Resueltos

El archivo `Main.java` contiene la lógica para resolver los siguientes problemas:

### 1. Caso: Alumnos
* Filtrar alumnos aprobados (nota >= 7).
* Calcular el promedio general de notas (`average`).
* Agrupar alumnos por curso (`groupingBy`).
* Obtener las 3 mejores notas (`sorted`, `limit`).

### 2. Caso: Productos
* Listar productos con precio > 100, ordenados descendentemente.
* Agrupar por categoría y calcular el stock total (`summingInt`).
* Generar un reporte en String de productos y precios (`joining`).
* Calcular el precio promedio general y por categoría (`averagingDouble`).

### 3. Caso: Libros
* Listar títulos de libros con más de 300 páginas.
* Calcular el promedio de páginas (`average`).
* Agrupar por autor y contar sus libros (`counting`).
* Obtener el libro más caro (`max`).

### 4. Caso: Empleados
* Filtrar empleados por salario (> 2000) y ordenarlos.
* Calcular el salario promedio general.
* Agrupar por departamento y sumar los salarios (`summingDouble`).
* Obtener los 2 empleados más jóvenes (`limit`).

## 💻 Tecnologías Utilizadas
* **Java 17**
* **API Streams**
* **Expresiones Lambda & Referencias a Métodos**
* **Collectors**
* **IntelliJ IDEA**

## 🏃 Cómo Ejecutar
1.  Clonar este repositorio.
2.  Abrir el proyecto con IntelliJ IDEA.
3.  Ejecutar el método `main()` en el archivo `Main.java`.
