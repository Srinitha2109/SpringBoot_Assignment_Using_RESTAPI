package org.hartford.warehouse.repository;

import org.hartford.warehouse.model.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride,Integer> {

}
