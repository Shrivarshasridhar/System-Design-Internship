package Systemdesignnew.LLD.PATTERNS.Builder;

public class Main {
 public static void main(String[] args) {
     User u=new User.Builder("Shivani",20).place("cbe").build();
     System.out.println(u.getName());
     System.out.println(u.getRollNum());
     System.out.println(u.getPlace()); 
 }   
}
