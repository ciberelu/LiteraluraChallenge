package com.litealuraChallenge.literalura.Cliente;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.litealuraChallenge.literalura.Cliente.DTO.AuthorDto;
import com.litealuraChallenge.literalura.Cliente.DTO.BookDto;
import com.litealuraChallenge.literalura.Cliente.DTO.GutendexResponse;
import com.litealuraChallenge.literalura.modelos.Autor;
import com.litealuraChallenge.literalura.modelos.Libro;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books/";
    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    /** Busca libros por título y devuelve el primer resultado como Libro */
    public Libro buscarPorTitulo(String titulo) {
        String url = BASE_URL + "?search=" + titulo.replace(" ", "%20");
        String json = sendGet(url);
        try {
            GutendexResponse response = mapper.readValue(json, GutendexResponse.class);
            if (response.getResults().isEmpty()) return null;

            BookDto dto = response.getResults().get(0); // solo el primer resultado
            Autor autor = null;
            if (!dto.getAuthors().isEmpty()) {
                AuthorDto a = dto.getAuthors().get(0); // solo primer autor
                autor = new Autor(a.getName(), a.getBirth_year(), a.getDeath_year());
            }

            String idioma = dto.getLanguages().isEmpty() ? "Desconocido" : dto.getLanguages().get(0);
            return new Libro(dto.getTitle(), autor, idioma, dto.getDownload_count());

        } catch (IOException e) {
            throw new RuntimeException("Error parseando JSON de Gutendex", e);
        }
    }

    private String sendGet(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        try {
            HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException("Gutendex respondió con status " + response.statusCode());
            }
            return response.body();
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error llamando a Gutendex", e);
        }
    }
}
