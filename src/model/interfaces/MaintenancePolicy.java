package model.interfaces;

import model.entities.Vehicle;

import java.time.LocalDate;

public interface MaintenancePolicy {
    LocalDate calculateDueDate (Vehicle vehicle);
}
