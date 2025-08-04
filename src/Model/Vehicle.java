package Model;

public abstract class Vehicle {
    private String trademark;
    private String model;
    private Integer year;

    public Vehicle(String trademark, String model, Integer year) {
        this.trademark = trademark;
        this.model = model;
        this.year = year;
    }

    // getters
    public String getTrademark() {
        return trademark;
    }

    public String getModel() {
        return model;
    }

    public Integer getYear() {
        return year;
    }

    // Abstracts Methods
    public abstract void showInformation();

    // Concrete Methods
    public void move(){
        System.out.println("El vehiculo se esta moviendo");
    }
}