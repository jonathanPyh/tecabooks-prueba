package com.example.tecabooks.persistence.entity;
import jakarta.persistence.*; //Importa las herramientas JPA para hablar con BD
@Entity //1. Marca esta clase como una tabla de base de datos
@Table(name="libros") // 2. Le nombre fisico "libros" a la tabla en la BD

public class LibroEntity {
    @Id // 3. Define la Llave primaria (Primary key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) //4.Hace que el ID sea autoincremental (1,2,3...)
    private Integer id;
    @Column(name = "titulo_libro",nullable = false) //5. Configura la columna del titulo
    private String titulo;

    private String autor; //crea una columna simple llama "autor"

    //--Constructores(Los moldes para crear el objeto)---

    public LibroEntity(){

    }
    //--Get y SET


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
