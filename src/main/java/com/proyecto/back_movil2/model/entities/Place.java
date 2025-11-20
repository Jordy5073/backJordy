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
    String name;
    String description;
    String provincia;
    String city;
    String typePlace;

    @Column(columnDefinition = "TEXT")
    String picture;
    String schedules;
    String price;

}
