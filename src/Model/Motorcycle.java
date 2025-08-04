package Model;

import Interfaces.Bootable;

public class Motorcycle extends Vehicle implements Bootable{
    private Integer cylinderCapacity;

    public Motorcycle(String trademark, String model, Integer year, Integer cylinderCapacity) {
        super(trademark, model, year);
        this.cylinderCapacity = cylinderCapacity;
    }

    // getters
    public Integer getCylinderCapacity() {
        return cylinderCapacity;
    }

    // Methods
    @Override
    public void showInformation() {
        System.out.printf("""
                ----------- Motorcycle Information ---------------
                Trademark: %s
                Model: %s
                Year: %d
                Cylinder Capacity: %d
                -------------------------------------------
                """, getTrademark(), getModel(), getYear(), getCylinderCapacity());
    }

    @Override
    public void move() {
        System.out.printf("La moto de modelo %s se esta moviendo en sus dos ruedas%n", getModel());
    }

    @Override
    public void start() {
        System.out.printf("La moto de marca %s esta arrancando en una sola rueda%n", getTrademark());
    }
}
