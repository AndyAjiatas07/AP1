package org.nexus.AP1.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import lombok.Data;
import org.nexus.AP1.entity.Libro;
import org.nexus.AP1.service.ILibroService;
import org.primefaces.PrimeFaces;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

//alcance de tipo VIEW
@ViewScoped
//componente generico
@Component
//Getter y Seters de lombok
@Data
public class gestionLibrosController {



    @Autowired
    ILibroService libroService;
    private List<Libro> libros;
    private Libro libroSeleccionado;
    private static Logger logger = LoggerFactory.getLogger(gestionLibrosController.class);

    @PostConstruct
    public void init(){
        cargarDatos();
    }

    private void cargarDatos() {
        this.libros = this.libroService.listarLibros();
        this.libros.forEach(libro -> logger.info(libro.toString()));
    }
    public void agregarLibro(){
        this.libroSeleccionado = new Libro();
    }
    public void guardarLibro(){
        logger.info("Libro a guardar" + this.libroSeleccionado);
        //agregar
        if (this.libroSeleccionado.getCodigoLibro()==null){
            this.libroService.guardarLibro(this.libroSeleccionado);
            this.libros.add(this.libroSeleccionado);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Libro agregado"));

        }
        //modificar
        else{
            this.libroService.guardarLibro(this.libroSeleccionado);
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Libro actualizado"));
        }
        //ocultar la ventana modal
        PrimeFaces.current().executeScript("PF('ventanaModalLibro').hide()");
        //actualizar tabla utilizada tecnologica incorporada - AJAX
        PrimeFaces.current().ajax().update("formulario-libros:mensaje-emergente","formulario-libros:tabla-libros");
        //Limpiar el objeto libro seleccionado
        this.libroSeleccionado=null;
    }
    public void eliminarLibro(){
        logger.info("Libro a eliminar" +this.libroSeleccionado);
        this.libroService.eliminarLibro(this.libroSeleccionado);
        //eliminar el registro de la lista de Libros
        this.libros.remove(this.libroSeleccionado);
        //Reiniciar el objeto libro seleccionado
        this.libroSeleccionado=null;
        FacesContext.getCurrentInstance().addMessage(
                null,new FacesMessage("Libro eliminado"));
        PrimeFaces.current().ajax().update("formulario-libros:mensaje-emergente",
                                                        "formulario-libros:tabla-libros");
    }
 }
