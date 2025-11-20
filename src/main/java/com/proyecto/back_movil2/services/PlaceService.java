package com.proyecto.back_movil2.services;

import com.proyecto.back_movil2.model.entities.Place;
import com.proyecto.back_movil2.repositories.PlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaceService {
    private final PlaceRepository placeRepository;

    public Place createPlace(Place place){
       return placeRepository.save(place);
    }

    public List<Place> showAllPlaces(){
        return placeRepository.findAll();
    }

    public void delete(Integer id){
        placeRepository.deleteById(id);
    }

}
