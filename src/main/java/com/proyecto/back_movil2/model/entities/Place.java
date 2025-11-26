package com.proyecto.back_movil2.model.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="places")
public class Place {
    @Id
    @GeneratedValue
    Integer id;

    @Column(nullable = false)
    String nombre;
    String categoria;
    String direccion;
    Integer calificacion;
    String fotoUrl;

    String descripcion;
    Double latitud;
    Double longitud;
    String contacto;

}
