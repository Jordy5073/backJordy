package com.proyecto.back_movil2.controller;

import com.proyecto.back_movil2.model.entities.Place;
import com.proyecto.back_movil2.services.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/places")
@RequiredArgsConstructor
public class PlaceController {
    private final PlaceService placeService;

    @PostMapping("/create")
    public ResponseEntity<Place> createPlace(@RequestBody Place place){
        return ResponseEntity.ok(placeService.createPlace(place));
    }

    @GetMapping("/show")
    public List<Place> showAllPlaces(){
        return placeService.showAllPlaces();
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id){
        placeService.delete(id);
    }
}
