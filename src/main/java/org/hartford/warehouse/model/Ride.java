package org.hartford.warehouse.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ride {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    private String pickUpLoc;
    private String dropLoc;
    private String status;

    public Ride(int id, String status, String dropLoc, String pickUpLoc) {
        this.id = id;
        this.status = status;
        this.dropLoc = dropLoc;
        this.pickUpLoc = pickUpLoc;
    }

    public Ride() { }
    public Ride(String status, String dropLoc, String pickUpLoc) {
        this.status = status;
        this.dropLoc = dropLoc;
        this.pickUpLoc = pickUpLoc;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDropLoc() {
        return dropLoc;
    }

    public void setDropLoc(String dropLoc) {
        this.dropLoc = dropLoc;
    }

    public String getPickUpLoc() {
        return pickUpLoc;
    }

    public void setPickUpLoc(String pickUpLoc) {
        this.pickUpLoc = pickUpLoc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Ride{" +
                "id=" + id +
                ", pickUpLoc='" + pickUpLoc + '\'' +
                ", dropLoc='" + dropLoc + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
