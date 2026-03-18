package com.example.GUIA_N1.controller;

import java.util.List;
import com.example.GUIA_N1.model.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.GUIA_N1.services.LibroService;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;
    
    //Buscar un libro por isbn
    @GetMapping("/buscar/{isbn}")
    public Libro buscar(@PathVariable String isbn) {
        return libroService.buscarPorIsbn(isbn);
    }

    @GetMapping("/contar/{anio}")
    public int obtenerTotalPorAnio(@PathVariable int anio) {
        return libroService.contarPorAnio(anio);
    }
    
    @GetMapping("/autor/{nombre}")
    public List<Libro> buscarPorAutor(@PathVariable String nombre) {
        return libroService.buscarPorAutor(nombre);
    }

    @GetMapping("/antiguo")
    public Libro obtenerAntiguo() {
        return libroService.buscarMasAntiguo();
    }

    @GetMapping("/nuevo")
    public Libro obtenerNuevo() {
        return libroService.buscarMasNuevo();
    }

    @GetMapping("/ordenados")
    public List<Libro> obtenerLibrosOrdenados() {
        return libroService.listarCronologicamente();
    }

    @GetMapping
    public List<Libro> listarLibros() {
        return libroService.getLibros();
    }

    @PostMapping
    public Libro agregarLibro(@RequestBody Libro libro) {
        return libroService.saveLibro(libro);
    }

    @GetMapping("{id}")
    public Libro  buscarLibro(@PathVariable int id){
        return libroService.getLibro(id);
    }

    @PutMapping("{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro) {
        return libroService.updateLibro(libro);
    }
    
    @DeleteMapping("{id}")
    public String  eliminarLibro(@PathVariable int id) {
        return libroService.deleteLibro(id);
    }
    
    @GetMapping("/total")
    public int  totalLibrosV2() {
        return libroService.totalLibrosV2();
    }

}
