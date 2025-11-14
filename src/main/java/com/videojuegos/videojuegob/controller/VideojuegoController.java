package com.videojuegos.videojuegob.controller;


import com.videojuegos.videojuegob.dto.VideojuegoDTO;
import com.videojuegos.videojuegob.models.Videojuego;
import com.videojuegos.videojuegob.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("videojuego")
public class VideojuegoController {

    @Autowired
    public VideojuegoRepository repo;


    @GetMapping
    public List<VideojuegoDTO> listarVideojuego(){
        List<Videojuego> juegos = repo.findAll();
        List<VideojuegoDTO> juegosdto = new ArrayList<>();

        for (Videojuego v: juegos){
            juegosdto.add(new VideojuegoDTO(v.getNombre(), v.getPrecio(), v.getCategoria()));

        }
        return juegosdto;
    }

    @PostMapping
    public Videojuego crearVideojuego(@RequestBody Videojuego videojuego){
        return repo.save(videojuego);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id){
        repo.deleteById(id);
    }

    @PutMapping
    public void actualizar(@PathVariable long id, @RequestBody Videojuego videojuego){
        videojuego.setId(id);
        repo.save(videojuego);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscar(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
