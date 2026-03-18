package com.example.GUIA_N1.services;

import com.example.GUIA_N1.model.Libro;
import com.example.GUIA_N1.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;
    
    public List <Libro> getLibros() {
        return libroRepository.obtenerLibros();
    }

    public Libro saveLibro(Libro libro) {
        return libroRepository.guardar(libro);
    }

    public Libro getLibro(int id) {
        return libroRepository.buscarPorId(id);
    }

    public Libro updateLibro(Libro libro) {
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id) {
        libroRepository.eliminar(id);
        return "Producto Eliminado";
    }   
    

    //LA ACCION LA HACE SERVICE
    public int totalLibrosV1() {
        return libroRepository.obtenerLibros().size();
    }

    //LA ACCION LA HACE EL MODELO
    public int totalLibrosV2() {
        return libroRepository.totalLibros();
    }

    // 1. Buscar por ISBN 
    public Libro buscarPorIsbn(String isbn) {
        for (Libro libro : libroRepository.obtenerLibros()) {
            if (libro.getIsbn().equals(isbn)) {
                return libro; // Si lo encuentra, lo entrega
            }
        }
        return null; // Si no lo encuentra
    }

    // 2.Buscar por cantidad de libros en un año especifico
    public int contarPorAnio(int anioBuscar) {
        int total = 0; // Empezamos la cuenta en cero
        
        // Revisamos cada libro de la lista uno por uno
        for (Libro libro : libroRepository.obtenerLibros()) {
            // Si el año del libro es igual al que el usuario busca
            if (libro.getFechaPublicacion() == anioBuscar) {
                total = total + 1; // Sumamos uno al total
            }
        }
        return total; // Devolvemos el número final
    }

    // 3. Buscar por autor: 
    public List<Libro> buscarPorAutor(String nombreAutor) {
        // Creamos una lista vacía para guardar los libros que encontremos
        List<Libro> resultado = new ArrayList<>();
        
        // Revisamos la lista completa de libros
        for (Libro libro : libroRepository.obtenerLibros()) {
            // Comparamos el autor del libro con el nombre que recibimos
            // "equalsIgnoreCase" sirve para que no importe si se escribe en mayúsculas o minúsculas
            if (libro.getAutor().equalsIgnoreCase(nombreAutor)) {
                resultado.add(libro); // Si coincide, lo agregamos a nuestro resultado
            }
        }        
        return resultado; // Devolvemos la lista con los libros encontrados
    }

    // 4. Buscar el libro más antiguo
    public Libro buscarMasAntiguo() {
        List<Libro> libros = libroRepository.obtenerLibros();
        
        // Empezamos asumiendo que el primer libro de la lista es el más antiguo
        Libro libroMasAntiguo = libros.get(0);
        
        // Recorremos el resto de la lista para comparar
        for (Libro libro : libros) {
            // Si el año del libro actual es MENOR al que ya teníamos guardado...
            if (libro.getFechaPublicacion() < libroMasAntiguo.getFechaPublicacion()) {
                // ...entonces este libro pasa a ser el más antiguo
                libroMasAntiguo = libro;
            }
        }
        
        return libroMasAntiguo;
    }

    // 5. Buscar el libro más nuevo
    public Libro buscarMasNuevo() {
        List<Libro> libros = libroRepository.obtenerLibros();
        
        // Empezamos asumiendo que el primer libro es el más nuevo
        Libro libroMasNuevo = libros.get(0);
        
        // Recorremos la lista para comparar
        for (Libro libro : libros) {
            // Si el año del libro actual es MAYOR (>) al que tenemos guardado...
            if (libro.getFechaPublicacion() > libroMasNuevo.getFechaPublicacion()) {
                // ...este pasa a ser nuestro nuevo libro más reciente
                libroMasNuevo = libro;
            }
        }
        
        return libroMasNuevo;
    }
    // 6. Listar todos los libros ordenados por año de publicación
    public List<Libro> listarCronologicamente() {
        List<Libro> libros = libroRepository.obtenerLibros();
        
        // Esta línea le dice a Java: "Ordena los libros comparando sus fechas"
        libros.sort(Comparator.comparingInt(Libro::getFechaPublicacion));
        
        return libros;
    }
}
    




