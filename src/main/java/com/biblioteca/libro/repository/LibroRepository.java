package com.biblioteca.libro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.biblioteca.libro.model.Libro;

@Repository
public interface LibroRepository extends JpaRepository <Libro, Long> {
    
}
