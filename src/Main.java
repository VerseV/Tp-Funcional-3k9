import Entidades.Alumno;
import Entidades.Empleado;
import Entidades.Libro;
import Entidades.Producto;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // --- DATOS PARA CASO 1: ALUMNOS ---
        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Victoria", 7.0, "Java"),
                new Alumno("Paula", 8.5, "Web"),
                new Alumno("Martin", 5.5, "Java"),
                new Alumno("Matilde", 9.0, "Base de Datos"),
                new Alumno("Mateo", 6.2, "Web"),
                new Alumno("Lucca", 4.8, "Java")
        );

        // --- DATOS PARA CASO 2: PRODUCTOS ---
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop", "Tecnología", 1200, 15),
                new Producto("Mouse", "Tecnología", 80, 50),
                new Producto("Café", "Alimentos", 15, 200),
                new Producto("Libro Java", "Libros", 40, 30),
                new Producto("Silla", "Hogar", 150, 10),
                new Producto("Teclado", "Tecnología", 110, 25)
        );

        // --- DATOS PARA CASO 3: LIBROS ---
        List<Libro> libros = Arrays.asList(
                new Libro("El Quijote", "Cervantes", 863, 25),
                new Libro("Clean Code", "Robert C. Martin", 464, 45),
                new Libro("1984", "George Orwell", 328, 18),
                new Libro("El Aleph", "Borges", 200, 15),
                new Libro("Java Fundamentals", "John Doe", 600, 50)
        );

        // --- DATOS PARA CASO 4: EMPLEADOS ---
        List<Empleado> empleados = Arrays.asList(
                new Empleado("Juan", "Ventas", 2500, 30),
                new Empleado("Sofia", "IT", 4000, 25),
                new Empleado("Pedro", "Ventas", 1800, 42),
                new Empleado("Marta", "Recursos Humanos", 3000, 28),
                new Empleado("Diego", "IT", 4200, 22)
        );

        // --- SOLUCIÓN CASO 1: ALUMNOS ---
        System.out.println("--- Caso 1: Alumnos ---");

        // 1.1: Obtener los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados.
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1.1 Alumnos aprobados: " + aprobados);

        // 1.2: Calcular el promedio general de notas.
        double promedioGeneral = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("1.2 Promedio general: " + promedioGeneral);

        // 1.3: Agrupar alumnos por curso usando Collectors.groupingBy().
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("1.3 Alumnos por curso: " + alumnosPorCurso);

        // 1.4: Obtener los 3 mejores promedios.
        List<Double> mejores3Notas = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .map(Alumno::getNota)
                .collect(Collectors.toList());
        System.out.println("1.4 Las 3 mejores notas: " + mejores3Notas);


        // --- SOLUCIÓN CASO 2: PRODUCTOS ---
        System.out.println("\n--- Caso 2: Productos ---");

        // 2.1: Listar los productos con precio mayor a 100, ordenados por precio descendente.
        List<Producto> productosCaros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());
        System.out.println("2.1 Productos > 100 (ordenados): " + productosCaros);

        // 2.2: Agrupar productos por categoría y calcular el stock total.
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        System.out.println("2.2 Stock total por categoría: " + stockPorCategoria);

        // 2.3: Generar un String separando con ";" cada producto (nombre y precio).
        String reporteProductos = productos.stream()
                .map(p -> p.getNombre() + ": $" + p.getPrecio())
                .collect(Collectors.joining("; "));
        System.out.println("2.3 Reporte de productos: " + reporteProductos);

        // 2.4: Calcular el precio promedio general y por categoría.
        double promedioPrecioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
        System.out.println("2.4 Promedio de precio general: " + promedioPrecioGeneral);

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("2.4 Promedio de precio por categoría: " + promedioPorCategoria);


        // --- SOLUCIÓN CASO 3: LIBROS ---
        System.out.println("\n--- Caso 3: Libros ---");

        // 3.1: Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
        List<String> titulosLargos = libros.stream()
                .filter(libro -> libro.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("3.1 Libros con > 300 págs: " + titulosLargos);

        // 3.2: Calcular el promedio de páginas de todos los libros.
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);
        System.out.println("3.2 Promedio de páginas: " + promedioPaginas);

        // 3.3: Agrupar los libros por autor y contar cuántos libros tiene cada uno.
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println("3.3 Conteo de libros por autor: " + librosPorAutor);

        // 3.4: Obtener el libro más caro de la lista.
        Optional<Libro> libroMasCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio));

        System.out.println("3.4 Libro más caro: " +
                libroMasCaro.map(Libro::getTitulo).orElse("No se encontraron libros"));


        // --- SOLUCIÓN CASO 4: EMPLEADOS ---
        System.out.println("\n--- Caso 4: Empleados ---");

        // 4.1: Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados por salario descendente.
        List<Empleado> empleadosSalarioAlto = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .collect(Collectors.toList());
        System.out.println("4.1 Empleados con salario > 2000: " + empleadosSalarioAlto);

        // 4.2: Calcular el salario promedio general.
        double salarioPromedioGeneral = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);
        System.out.println("4.2 Salario promedio general: " + salarioPromedioGeneral);

        // 4.3: Agrupar los empleados por departamento y calcular la suma de salarios de cada uno.
        Map<String, Double> sumaSalariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        System.out.println("4.3 Suma de salarios por departamento: " + sumaSalariosPorDepto);

        // 4.4: Obtener los nombres de los 2 empleados más jóvenes.
        List<String> empleadosMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
        System.out.println("4.4 Los 2 empleados más jóvenes: " + empleadosMasJovenes);
    }
}