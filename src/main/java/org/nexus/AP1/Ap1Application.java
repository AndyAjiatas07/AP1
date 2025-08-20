package org.nexus.AP1;

import org.nexus.AP1.entity.Libro;
import org.nexus.AP1.service.ILibroService;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Ap1Application implements CommandLineRunner{
	@Autowired
	private ILibroService libroService;

	private static final Logger logger = LoggerFactory.getLogger(Ap1Application.class);

	String salto=System.lineSeparator();

	public static void main(String[] args){
		logger.info("iniciando la aplicacion");
		SpringApplication.run(Ap1Application.class, args);
		logger.info("Aplicacion finalizada");
	}

	@Override
	public void run(String... args) throws Exception {
		bibliotecaApp();

	}

	private void bibliotecaApp(){
		logger.info(" ++++++Bienvenido a la aplicacion de Biblioteca++++++");
		var salir = false;
		var consola = new Scanner(System.in);
		while (!salir){
			var opcion = mostrarMenu(consola);
			salir = ejecutarOpciones(consola, opcion);
			logger.info(salto);
		}
	}

	private int mostrarMenu(Scanner consola){
		logger.info("""
             ***Aplicacion***
             1. Listar Libros
             2. Buscar Libros
             3. Agregar Libros
             4. Modificar Libros
             5. Eliminar Libros
             6. Salir
             """);
		var opcion = Integer.parseInt(consola.nextLine());
		return opcion;
	}

	private boolean ejecutarOpciones(Scanner consola, int opcion){
		var salir = false;
		switch (opcion){
			case 1 -> {
				logger.info(salto+"***Lista de Libros***"+salto);
				List<Libro> libros = libroService.listarLibros();
				libros.forEach(libro -> logger.info(libro.toString()+salto));
			}
			case 2 -> {
				logger.info(salto+"****Buscar Libros***"+salto);
				logger.info(salto+"Ingrese el id del libro a buscar"+salto);
				var codigo = Integer.parseInt(consola.nextLine());
				Libro libro = libroService.buscarLibroporId(codigo);
				if (libro != null){
					logger.info("Libro encontrado: " + libro + salto);
				}else {
					logger.info("Libro no encontrado " + libro +salto);
				}
			}
			case 3 -> {
				logger.info(salto+"***Agregar Libro***"+salto);
				logger.info(salto+"Ingrese el titulo de el nuevo libro"+salto);
				var titulo = consola.nextLine();
				logger.info(salto+"Ingrese el autor de el nuevo libro"+salto);
				var autor = consola.nextLine();
				logger.info(salto+"Ingrese el genero de el nuevo libro"+salto);
				var genero = consola.nextLine();
				logger.info(salto+"Ingrese la cantidad de el nuevo libro"+salto);
				var cantidad = Integer.parseInt(consola.nextLine());
				logger.info(salto+"Ingrese la ubicacion de el nuevo libro"+salto);
				var ubicacion = consola.nextLine();
				var libro = new Libro();
				libro.setTitulo(titulo);
				libro.setAutor(autor);
				libro.setGenero(genero);
				libro.setCantidad(cantidad);
				libro.setUbicacion(ubicacion);
				libroService.guardarLibro(libro);
				logger.info("Libro agregado: " + libro +salto);
			}
			case 4 -> {
				logger.info(salto+"***Modificar Libro***"+salto);
				//buscar por codigo
				logger.info("Ingrese el codigo del libro a modificar");
				var codigo = Integer.parseInt(consola.nextLine());
				Libro libro = libroService.buscarLibroporId(codigo);
				//guardar si no es null
				if (libro != null){
					logger.info(salto+"Ingrese el titulo de el nuevo libro"+salto);
					var titulo = consola.nextLine();
					logger.info(salto+"Ingrese el autor de el nuevo libro"+salto);
					var autor = consola.nextLine();
					logger.info(salto+"Ingrese el genero de el nuevo libro"+salto);
					var genero = consola.nextLine();
					logger.info(salto+"Ingrese la cantidad de el nuevo libro"+salto);
					var cantidad = Integer.parseInt(consola.nextLine());
					logger.info(salto+"Ingrese la ubicacion de el nuevo libro"+salto);
					var ubicacion = consola.nextLine();
					libro.setTitulo(titulo);
					libro.setAutor(autor);
					libro.setGenero(genero);
					libro.setCantidad(cantidad);
					libro.setUbicacion(ubicacion);
					libroService.guardarLibro(libro);
					logger.info("Libro modificado: " + libro +salto);
				}else {
					logger.info("Libro no encontrado " + libro + salto);
				}
			}
			case 5 ->{
				logger.info(salto + "***Eliminar libro***");
				logger.info(salto + "Ingrese el codigo del libro a eliminar");
				var codigo = Integer.parseInt(consola.nextLine());
				var libro = libroService.buscarLibroporId(codigo);
				if (libro != null){
					libroService.eliminarLibro(libro);
					logger.info("Libro eliminado: " + libro + salto);
				}else {
					logger.info("Libro no encontrado " + libro +salto);
				}

			}
			case 6 ->{
				logger.info("Hasta pronto "+salto+salto);
				salir = true;
			}
			default -> logger.info("Opcion invalida");
		}
		return false;
	}
}
