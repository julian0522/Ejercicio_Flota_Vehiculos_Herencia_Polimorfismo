package Model;

public class Truck extends Vehicle{
    private Double loadCapacity;

    public Truck(String trademark, String model, Integer year, Double loadCapacity) {
        super(trademark, model, year);
        this.loadCapacity = loadCapacity;
    }

    //getters
    public Double getLoadCapacity() {
        return loadCapacity;
    }

    //Methods
    @Override
    public void showInformation() {
        System.out.printf("""
                ----------- Motorcycle Information ---------------
                Trademark: %s
                Model: %s
                Year: %d
                Load Capacity: %f
                -------------------------------------------
                """, getTrademark(), getModel(), getYear(), getLoadCapacity());
    }

    @Override
    public void move() {
        System.out.printf("El camion de marca %s se mueve lento debido a su peso%n", getTrademark());
    }
}
