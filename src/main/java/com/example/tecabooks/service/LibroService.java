package com.example.tecabooks.service;
import com.example.tecabooks.model.LibroModel;
import com.example.tecabooks.persistence.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.tecabooks.mapper.LibroMapper;
import com.example.tecabooks.persistence.entity.LibroEntity;
import java.util.Optional;

@Service

public class LibroService {
    @Autowired
    private LibroRepository libroRepository; //El brazo que llega a Mysql
    @Autowired
    private LibroMapper libroMapper;//El traductor de Soles a Dolares

    public LibroModel buscarLibroPorId(Integer id){
        Optional<LibroEntity> entity = libroRepository.findById(id);
        return entity.map(libroMapper::mapToModel).orElse(null);
    }
    //Este método ahora recibe el objeto que mandaste desde postman
    public LibroModel guardarLibro(LibroModel nuevoLibro){
        //Traducimos el modelo de postman a entidad de base de datos
        LibroEntity entityParaGuardar = libroMapper.mapToEntity(nuevoLibro);
        //Guardamos fisicamente en Mysql
        LibroEntity entityGuardar = libroRepository.save(entityParaGuardar);
        //Devolvemos el modelo traducido de vuelta para que postman lo vea
        return libroMapper.mapToModel(entityGuardar);


    }
    public LibroModel actualizarLibro(Integer id, LibroModel datosNuevos){
        //1. primero "buscaríamos" si el libro existe con ese ID
        System.out.println("Buscando libro con ID" + id +" para actualizar");
        //2. Le ponemos el ID que viene en la URL al objeto que manda el usuario
        datosNuevos.setId(id);
        //3. Aqui iría la  logica para guardar los cambios en la base de datos
        System.out.println("Actualizando a: " + datosNuevos.getTitulo());
        return datosNuevos;

    }
    public void borrarLibro(Integer id){
        libroRepository.deleteById(id);



    }
}
