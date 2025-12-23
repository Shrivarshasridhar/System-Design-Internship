package Systemdesignnew.LLD.PATTERNS.Factory;

public class Main {
    public static void main(String[] args) {

        Car car1 = CarFactory.getCar("sedan");
        car1.type();

        Car car2 = CarFactory.getCar("suv");
        car2.type();

        Car car3 = CarFactory.getCar("sports");
        car3.type();
    }
} 