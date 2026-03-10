package com.example.tecabooks.persistence.repository;
import com.example.tecabooks.persistence.entity.LibroEntity; //Importa la tabla
import org.springframework.data.jpa.repository.JpaRepository;//La erramienta magica
import org.springframework.stereotype.Repository;//Marca esta interfaz como repositorio

@Repository //1.Le dice a Spring que aquí se maneja la base de datos

public interface LibroRepository extends JpaRepository<LibroEntity,Integer> {
}
