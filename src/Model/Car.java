package Model;

import Interfaces.Bootable;

public class Car extends Vehicle implements Bootable{
    private Integer numberDoor;

    public Car (String trademark, String model, Integer year, Integer numberDoor ){
        super(trademark, model, year);
        this.numberDoor = numberDoor;
    }

    // getters
    public Integer getNumberDoor() {
        return numberDoor;
    }

    // Methods
    @Override
    public void showInformation() {
        System.out.printf("""
                ----------- Car Information ---------------
                Trademark: %s
                Model: %s
                Year: %d
                Number Door: %d
                -------------------------------------------
                """, getTrademark(), getModel(), getYear(), getNumberDoor());
    }

    @Override
    public void move() {
        System.out.printf("El carro de marca %s se esta moviendo%n", getTrademark());
    }

    @Override
    public void start() {
        System.out.printf("El carro de marca %s y modelo %s se encuentra arrancando%n", getTrademark(), getModel());
    }
}
