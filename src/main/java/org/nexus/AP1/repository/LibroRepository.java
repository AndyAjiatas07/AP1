package org.nexus.AP1.repository;
import org.nexus.AP1.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LibroRepository extends JpaRepository<Libro, Integer>{
    //puede sustituir al DAO
    //Una interfaz que tiene todos los metodos genericos del CRUD o mantenimiento

}
