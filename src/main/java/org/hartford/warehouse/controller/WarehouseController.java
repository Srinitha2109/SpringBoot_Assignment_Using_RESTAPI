package org.hartford.warehouse.controller;

import org.hartford.warehouse.model.Warehouse;
import org.hartford.warehouse.repository.WarehouseRepository;
import org.hartford.warehouse.service.WarehouseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {

    private final WarehouseService warehouseService;
    public WarehouseController(WarehouseService warehouseService){
        this.warehouseService = warehouseService;
    }

    @PostMapping
    public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse warehouse){
        return ResponseEntity.status(201).body(warehouseService.save(warehouse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteWarehouse(@PathVariable int id){
        return ResponseEntity.status(204).body(warehouseService.deleteById(id));
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses(){
        return ResponseEntity.status(200).body(warehouseService.getAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable int id){
        return ResponseEntity.status(200).body(warehouseService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable int id, @RequestBody Warehouse warehouse){
        return ResponseEntity.status(200).body(warehouseService.updateWarehouseById(id, warehouse));
    }

}
