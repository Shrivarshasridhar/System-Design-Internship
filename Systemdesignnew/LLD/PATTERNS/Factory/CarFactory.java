package Systemdesignnew.LLD.PATTERNS.Factory;

class CarFactory {

    public static Car getCar(String type) {

        if (type.equals("sedan")) {
            return new Sedan();
        }

        if (type.equals("suv")) {
            return new Suv();
        }

        if (type.equals("sports")) {
            return new SportsCar();
        }

        return null; 
    }
}