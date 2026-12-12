//1. Parent and Child
class Parent {
    public void showMessage() {
        System.out.println("Hello from Parent class");
    }
}
class Child extends Parent {
    @Override
    public void showMessage() {
        System.out.println("Hello from Child class");
    }
}

//2. SuperClass and SubClass
class SuperClass {
    String message = "Hello from SuperClass variable";
}
class SubClass extends SuperClass {
    String message = "Hello from SubClass variable";
    public void printMessages() {
        System.out.println(super.message);
        System.out.println(this.message);
    }
}
//3. Car and Truck
class Car {
    private int passengerCount;
    private char engineType;
    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }
    public int getPassengerCount() {
        return passengerCount;
    }
    public void setPassengerCount(int passengerCount) {
        if (passengerCount >= 2) {
            this.passengerCount = passengerCount;
        } else {
            System.out.println("Error: passengerCount must be at least 2");
        }
    }
    public char getEngineType() {
        return engineType;
    }
    public void setEngineType(char engineType) {
        if (Character.isLetter(engineType)) {
            this.engineType = engineType;
        } else {
            System.out.println("Error: engineType must be a letter");
        }
    }
}
class Truck extends Car {
    private int capacity = 0;
    public Truck(int passengerCount, char engineType) {
        super(passengerCount, engineType);
    }
    public Truck(int passengerCount, char engineType, int capacity) {
        super(passengerCount, engineType);
        this.capacity = capacity;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
public class inheritance {
    public static void main(String[] args) {
        System.out.println("1. Parent and Child: ");
        Parent parent = new Parent();
        parent.showMessage();
        Child child = new Child();
        child.showMessage();
        System.out.println("\n2. SuperClass and SubClass: ");
        SubClass sub = new SubClass();
        sub.printMessages();
        System.out.println("\n3. Car and Truck: ");
        Truck truck1 = new Truck(3, 'D');
        System.out.println("Truck 1 passengers: " + truck1.getPassengerCount() + ", engine: " + truck1.getEngineType() + ", capacity: " + truck1.getCapacity());
    }
}