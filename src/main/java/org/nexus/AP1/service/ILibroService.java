package org.nexus.AP1.service;
import org.nexus.AP1.entity.Libro;

import java.util.List;

public interface ILibroService {
    public List<Libro> listarLibros();
    public Libro buscarLibroporId(Integer codigo);
    public void guardarLibro(Libro libro);
    public void eliminarLibro (Libro libro);
}
