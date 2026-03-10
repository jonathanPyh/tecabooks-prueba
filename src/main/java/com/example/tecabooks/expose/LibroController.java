package com.example.tecabooks.expose;

import com.example.tecabooks.model.LibroModel;
import com.example.tecabooks.service.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController //aqui se escucha las peticiones del postman
@RequestMapping("/libros")

public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService){
        this.libroService=libroService;
    }
    @GetMapping("/{id}") //Aqui estan los endpoints del yaml
    public LibroModel obtenerLibro(@PathVariable Integer id){
        return libroService.buscarLibroPorId(id);
    }
    //--El POST (crear)---
    @PostMapping
    public LibroModel crearLibro(@RequestBody LibroModel nuevoLibro){
        return libroService.guardarLibro(nuevoLibro);
    }
    //--El PUT (actualizae)---
    @PutMapping("/{id}")
    public LibroModel actualizarLibro(@PathVariable Integer id, @RequestBody LibroModel datosNuevos){
        //Le pedimos al service que busque el libro 'id' y le ponga los 'datosNuevos
        return libroService.actualizarLibro(id, datosNuevos);
    }
    //--El delete (Eliminar)--
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eleminarLibro(@PathVariable Integer id){

         libroService.borrarLibro(id);
    }
}
