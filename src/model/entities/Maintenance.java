package model.entities;

import java.time.LocalDate;

public class Maintenance {

    LocalDate date;
    private String description;
    private Double cost;

    public Maintenance(){
    }

    public Maintenance(LocalDate date, String description, Double cost) {
        this.date = date;
        this.description = description;
        this.cost = cost;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }
}
