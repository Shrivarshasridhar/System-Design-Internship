package Systemdesignnew.LLD.PATTERNS.SingleTon_Design;

public class Primeminister {
    private static Primeminister instance;
    private Primeminister() {
    
    }

    public static Primeminister getInstance() {
        if (instance == null) {
            instance = new Primeminister();
        }
        return instance;
    }
}
