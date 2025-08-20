package org.nexus.AP1.service;

import org.nexus.AP1.repository.LibroRepository;
import org.nexus.AP1.entity.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService implements ILibroService {
    //Inyeccion de dependencias
    @Autowired
    private LibroRepository libroRepository;

    @Override
    public List<Libro> listarLibros() {
        List<Libro> libros = libroRepository.findAll();
        return libros;
    }

    @Override
    public Libro buscarLibroporId(Integer codigo) {
        Libro libro = libroRepository.findById(codigo).orElse(null);

        return libro;
    }

    @Override
    public void guardarLibro(Libro libro) {
        libroRepository.save(libro);
    }

    @Override
    public void eliminarLibro(Libro libro) {
        libroRepository.delete(libro);
    }
}