package org.hartford.warehouse.service;

import org.hartford.warehouse.model.Warehouse;
import org.hartford.warehouse.repository.WarehouseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseService {
    private WarehouseRepository warehouseRepository;
    public WarehouseService(WarehouseRepository warehouseRepository){
        this.warehouseRepository=warehouseRepository;
    }
    public Warehouse save(Warehouse warehouse){
        return warehouseRepository.save(warehouse);
    }

    public boolean deleteById(int id){
        if(warehouseRepository.existsById(id)){
            warehouseRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Warehouse> getAll(){
        return warehouseRepository.findAll();
    }

    public Warehouse findById(int id){
        return warehouseRepository.findById(id).orElse(null);
    }

    public Warehouse updateWarehouseById(int id,Warehouse warehouse){
        Warehouse w =findById(id);
        if(w==null) return null;
        w.setWareHouseName(warehouse.getWareHouseName());
        w.setCapacity(warehouse.getCapacity());
        w.setLocation(warehouse.getLocation());
        w.setManagerName(warehouse.getManagerName());
        w.setAvailableSpace(warehouse.getAvailableSpace());
        warehouseRepository.save(w);
        return w;
    }
}
