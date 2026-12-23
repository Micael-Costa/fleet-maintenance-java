package model.entities;

import model.interfaces.MaintenancePolicy;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Vehicle implements MaintenancePolicy {

    private String plate;
    private Integer year;
    private Double mileage;

    public Vehicle(){
    }

    public Vehicle(String plate, Integer year, Double mileage) {
        this.plate = plate;
        this.year = year;
        this.mileage = mileage;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        if (mileage < 0.0){
            throw new IllegalArgumentException("Mileage cannot be negative.");
        }
        this.mileage = mileage;
    }

    public BigDecimal calculateServiceCost() {
        return null;
    }

    public void recordMileage(double km){
        if (km < 0.0) {
            throw new IllegalArgumentException("Mileage cannot be negative.");
        }
        if (km < this.mileage){
            throw new IllegalArgumentException("The new mileage cannot be lower than the current mileage.");
        }
        this.mileage = km;
    }

    @Override
    public LocalDate calculateDueDate(Vehicle vehicle) {
        return LocalDate.now().plusMonths(6);
    }
}
