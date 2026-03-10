package com.example.tecabooks.mapper;
import com.example.tecabooks.model.LibroModel; //Esta importación trae tu "Modelo"(el que entiende postman)
import com.example.tecabooks.persistence.entity.LibroEntity;// Esta trae tu "Entidad"(la que entiende la Base de datos)
import org.springframework.stereotype.Component;//Esta es una herramienta de spring para que el codigo sea inteligente

@Component

public class LibroMapper {
    //1. De modelo de (Postman) a Entidad (Base de datos)
    public LibroEntity mapToEntity(LibroModel model){
        if (model==null)
            return null;
        LibroEntity entity = new LibroEntity();
        entity.setId(model.getId());
        entity.setTitulo(model.getTitulo());
        entity.setAutor(model.getAutor());
            return entity;
    }
    //2. De Entidad (Base de Datos) a Modelo(Respuesta al cliente)
    public LibroModel mapToModel(LibroEntity entity){
        if (entity == null)
            return null;
        LibroModel model = new LibroModel();
        model.setId(entity.getId());
        model.setTitulo(entity.getTitulo());
        model.setAutor(entity.getAutor());
               return model;
    }
}
