package Systemdesignnew.LLD.PATTERNS.SingleTon_Design;

public class Main {
    public static void main(String[]args){
    Primeminister pm=Primeminister.getInstance();
     Primeminister pm1=Primeminister.getInstance();
     System.out.println(pm);
     System.out.println(pm1);
    }
}
