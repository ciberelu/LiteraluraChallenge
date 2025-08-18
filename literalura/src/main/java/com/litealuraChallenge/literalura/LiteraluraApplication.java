package com.litealuraChallenge.literalura;

import com.litealuraChallenge.literalura.Cliente.GutendexClient;
import com.litealuraChallenge.literalura.GUI.MenuConsola;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private MenuConsola menuConsola;

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		GutendexClient client = new GutendexClient();
//		var response = client.fetchFirstPage();
//
//		System.out.println("Total de libros en Gutendex: " + response.getCount());
//		response.getResults().forEach(book -> {
//			System.out.println("📖 " + book.getTitle() + " | Descargas: " + book.getDownload_count());
//		});


		//implementacion del menu que interactua con el usuario



		menuConsola.mostrarMenu();
	}
}
