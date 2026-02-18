package org.hartford.warehouse.service;

import org.hartford.warehouse.model.Ride;
import org.hartford.warehouse.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {
    private final RideRepository rideRepository;
    public RideService(RideRepository rideRepository){
        this.rideRepository=rideRepository;
    }
    public Ride save(Ride ride){
        return rideRepository.save(ride);
    }

    public boolean deleteById(int id){
        if(rideRepository.existsById(id)){
            rideRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Ride> getAll(){
        return rideRepository.findAll();
    }

    public Ride findById(int id){
        return rideRepository.findById(id).orElse(null);
    }

    public Ride updateRideById(int id,Ride ride){
        Ride r =findById(id);
        if(r==null) return null;
        r.setDropLoc(ride.getDropLoc());
        r.setStatus(ride.getStatus());
        r.setDropLoc(ride.getDropLoc());
        rideRepository.save(r);
        return r;
    }
}
