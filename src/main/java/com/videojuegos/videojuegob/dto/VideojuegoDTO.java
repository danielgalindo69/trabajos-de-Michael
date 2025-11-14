package com.videojuegos.videojuegob.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class VideojuegoDTO {
   private String nombre;
   private int precio;
   private String categoria;
}
