package com.example.tecabooks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

//Agregamos (exclude) para que no te pida base de datos todavia


@SpringBootApplication

public class TecabooksApplication {
    public static void main(String[] args){
        SpringApplication.run(TecabooksApplication.class,args);
    }



}
