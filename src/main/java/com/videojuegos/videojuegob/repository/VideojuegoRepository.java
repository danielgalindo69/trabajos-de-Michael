package com.videojuegos.videojuegob.repository;

import com.videojuegos.videojuegob.models.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {
}
