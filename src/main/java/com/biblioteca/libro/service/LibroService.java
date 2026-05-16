package com.biblioteca.libro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.libro.model.Libro;
import com.biblioteca.libro.repository.LibroRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> listaLibros(){
        return libroRepository.findAll();
    }

    public Libro buscarLibroId(Long id){
        return libroRepository.findById(id).orElseThrow(()-> new RuntimeException("libro no encontrado"));
    }

    public Libro guardarLibro(Libro libro){
        return libroRepository.save(libro);
    }
}
