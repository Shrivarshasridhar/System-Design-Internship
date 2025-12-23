package Systemdesignnew.LLD.PATTERNS.Decorator;

public  class Main{
    public static void main(String[]args){
        pizza p=new Plainpizza();
        System.out.println(p.getDescription() +p.getCost());
        p=new Olive(p);
        System.out.println(p.getDescription() +p.getCost());
        p=new Pannerdecorator(p);
        System.out.println(p.getDescription() +p.getCost());
    }
}
