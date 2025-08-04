import Interfaces.Bootable;
import Model.Car;
import Model.Motorcycle;
import Model.Truck;
import Model.Vehicle;

public class Flota {
    public static void main(String[] args) throws Exception {
        var myCar = new Car("Tesla", "Model S", 2025, 2);
        var myMotorcycle = new Motorcycle("Honda", "Cb-125", 2023, 125);
        var myTruck = new Truck("Foton", "Yamarik", 2010, 125000.23);

        // Comportamiento del objeto car
        myCar.showInformation();
        myCar.move();
        myCar.start();

        // Comportamiento del objeto moto
        myMotorcycle.showInformation();
        myMotorcycle.move();
        myMotorcycle.start();

        // Comportamiento del objeto Camion
        myTruck.showInformation();
        myTruck.move();

        // Demostracion de Polimorfismo por herencia
        System.out.println("\n--- Demostración de Polimorfismo (Vehiculo) ---");
        Vehicle vehiculo1 = myCar;
        Vehicle vehiculo2 = myMotorcycle;
        Vehicle vehiculo3 = myTruck;

        vehiculo1.showInformation();
        vehiculo1.move();
        System.out.println("---");
        vehiculo2.showInformation();
        vehiculo2.move();
        System.out.println("---");
        vehiculo3.showInformation();
        vehiculo3.move();

        // Demostracion de Polimorfismo por Interfaces
        System.out.println("\n--- Demostración de Polimorfismo (Arrancable) ---");
        Bootable arrancable1 = myCar;
        Bootable arrancable2 = myMotorcycle;

        arrancable1.start();
        arrancable2.start();
    }
}
