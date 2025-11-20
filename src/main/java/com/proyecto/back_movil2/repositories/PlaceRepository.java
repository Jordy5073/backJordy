package com.proyecto.back_movil2.repositories;

import com.proyecto.back_movil2.model.entities.Place;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaceRepository extends JpaRepository<Place,Integer> {
}
