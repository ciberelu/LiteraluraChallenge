package com.litealuraChallenge.literalura.GUI;


import com.litealuraChallenge.literalura.Cliente.GutendexClient;
import com.litealuraChallenge.literalura.modelos.Libro;
import com.litealuraChallenge.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class MenuConsola {

    @Autowired
    private LibroRepository libroRepository;
    private final Scanner scanner = new Scanner(System.in);
    private final GutendexClient client = new GutendexClient();
    private final List<Libro> librosBuscados = new ArrayList<>();

    public void mostrarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("========== LITERALURA ==========");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Mostrar todos los libros buscados");
            System.out.println("4. Mostrar autores de los libros buscados");
            System.out.println("5. Mostrar autores vivos en un año específico");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    buscarLibro();
                    break;
                case 2:
                    mostrarLibros();
                    break;
                case 4:
                    mostrarAutores();
                    break;
                case 5:
                    mostrarAutoresVivos();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }

            System.out.println();
        }
    }

    private void buscarLibro() {
        System.out.print("Ingresa el título del libro a buscar: ");
        String titulo = scanner.nextLine();
        Libro libro = client.buscarPorTitulo(titulo);
        if (libro == null) {
            System.out.println("No se encontraron libros con ese título.");
        } else {

            //guardamos el libreo en la memoria
            librosBuscados.add(libro);

            // Guardamos en la base de datos
            libroRepository.save(libro);

            System.out.println("Libro encontrado y guardado en la base de datos:");
            System.out.println(libro);
        }
    }

    private void mostrarLibros() {
        if (librosBuscados.isEmpty()) {
            System.out.println("Aún no se han buscado libros.");
            return;
        }
        System.out.println("Lista de libros buscados:");
        librosBuscados.forEach(System.out::println);
    }

    private void mostrarAutores() {
        if (librosBuscados.isEmpty()) {
            System.out.println("Aún no se han buscado libros.");
            return;
        }
        System.out.println("Autores de los libros buscados:");
        librosBuscados.stream()
                .map(Libro::getAutor)
                .distinct()
                .forEach(System.out::println);
    }

    private void mostrarAutoresVivos() {
        if (librosBuscados.isEmpty()) {
            System.out.println("Aún no se han buscado libros.");
            return;
        }
        System.out.print("Ingresa el año para filtrar autores vivos: ");
        int anio;
        try {
            anio = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
            return;
        }

        System.out.println("Autores vivos en " + anio + ":");
        librosBuscados.stream()
                .map(Libro::getAutor)
                .distinct()
                .filter(a -> a != null && a.estabaVivoEn(anio))
                .forEach(System.out::println);


    }

    public void guardarLibro(Libro libro) {
        libroRepository.save(libro); // guarda el libro y el autor automáticamente
    }
}

