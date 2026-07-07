class Vehicle {

    String modelName;
    String engineType;

    // Constructor
    Vehicle(String modelName,
            String engineType) {

        this.modelName = modelName;
        this.engineType = engineType;
    }

    void startEngine() {

        System.out.println("Engine Started");
    }
}

// Car subclass
class Car extends Vehicle {

    int numberOfDoors;

    Car(String modelName,
        String engineType,
        int numberOfDoors) {

        this.modelName = modelName;
        this.engineType = engineType;

        this.numberOfDoors = numberOfDoors;
    }

    void startEngine() {

        System.out.println(modelName
                + " Car Engine Started");
    }
}

// Motorcycle subclass
class Motorcycle extends Vehicle {

    boolean hasSidecar;

    Motorcycle(String modelName,
               String engineType,
               boolean hasSidecar) {

        this.modelName = modelName;
        this.engineType = engineType;

        this.hasSidecar = hasSidecar;
    }

    void startEngine() {

        System.out.println(modelName
                + " Motorcycle Engine Started");
    }
}

public class Engine {

    public static void main(String[] args) {

        Car c =
                new Car("BMW",
                        "Petrol",
                        4);

        Motorcycle m =
                new Motorcycle("Yamaha",
                               "Petrol",
                               false);

        c.startEngine();

        m.startEngine();
    }
}