package org.hartford.warehouse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "warehouse")
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "warehouse_id")
    private int wareHouseId;
    private String wareHouseName;
    private String location;
    private int capacity;
    private int availableSpace;
    private String managerName;

    public int getWareHouseId() {
        return wareHouseId;
    }

    public void setWareHouseId(int wareHouseId) {
        this.wareHouseId = wareHouseId;
    }

    public String getWareHouseName() {
        return wareHouseName;
    }

    public void setWareHouseName(String wareHouseName) {
        this.wareHouseName = wareHouseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getAvailableSpace() {
        return availableSpace;
    }

    public void setAvailableSpace(int availableSpace) {
        this.availableSpace = availableSpace;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public Warehouse(){

    }

    public Warehouse(int wareHouseId, String wareHouseName, String location, int capacity, int availableSpace, String managerName) {
        this.wareHouseId = wareHouseId;
        this.wareHouseName = wareHouseName;
        this.location = location;
        this.capacity = capacity;
        this.availableSpace = availableSpace;
        this.managerName = managerName;
    }

    public Warehouse( String wareHouseName, String location, int capacity, int availableSpace, String managerName) {
        this.wareHouseName = wareHouseName;
        this.location = location;
        this.capacity = capacity;
        this.availableSpace = availableSpace;
        this.managerName = managerName;
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "wareHouseId=" + wareHouseId +
                ", wareHouseName='" + wareHouseName + '\'' +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                ", availableSpace=" + availableSpace +
                ", managerName='" + managerName + '\'' +
                '}';
    }
}
