package org.hartford.warehouse.controller;

import org.hartford.warehouse.model.Ride;
import org.hartford.warehouse.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ride")
public class RideController {

    private final RideService rideService;
    public RideController(RideService rideService){
        this.rideService = rideService;
    }

    @PostMapping
    public ResponseEntity<Ride> addRide(@RequestBody Ride ride){
        return ResponseEntity.status(201).body(rideService.save(ride));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteRide(@PathVariable int id){
        return ResponseEntity.status(204).body(rideService.deleteById(id));
    }

    @GetMapping
    public ResponseEntity<List<Ride>> getAllRides(){
        return ResponseEntity.status(200).body(rideService.getAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<Ride> getRideById(@PathVariable int id){
        return ResponseEntity.status(200).body(rideService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ride> updateRide(@PathVariable int id, @RequestBody Ride ride){
        return ResponseEntity.status(200).body(rideService.updateRideById(id, ride));
    }
}
