package Systemdesignnew.LLD.PATTERNS.Decorator;

public class Pannerdecorator extends Pizzadecorator{
    public Pannerdecorator(pizza pizz){
        super(pizz);
    }
    @Override
    public String getDescription(){
        return pizz.getDescription()+"with panner";
    }
    @Override
    public double getCost(){
        return pizz.getCost()+100.0;
    }
}
