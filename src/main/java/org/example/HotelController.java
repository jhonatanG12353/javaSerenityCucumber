package org.example;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hoteles")
public class HotelController {

    @PutMapping("/{nombre}/desactivar")
    public ResponseEntity<String> desactivarHotel(@PathVariable String nombre) {
        return ResponseEntity.ok("El hotel " + nombre + " ha sido desactivado");
    }
}
