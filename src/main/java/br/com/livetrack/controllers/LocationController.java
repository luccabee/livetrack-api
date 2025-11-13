package br.com.livetrack.controllers;

import br.com.livetrack.dtos.LocationUpdateDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*", allowedHeaders = "*") // Front-end vai chamar a API
public class LocationController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostMapping("/{deliveryId}")
    public ResponseEntity<Void> updateLocation(
            @PathVariable String deliveryId,
            @RequestBody LocationUpdateDTO location) {

        String destination = "/topic/delivery/" + deliveryId;

        messagingTemplate.convertAndSend(destination, location);

        System.out.println("Localização recebida para " + deliveryId + ": " + location);

        return ResponseEntity.ok().build();
    }
}