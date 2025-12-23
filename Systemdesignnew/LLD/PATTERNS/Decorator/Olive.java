package Systemdesignnew.LLD.PATTERNS.Decorator;

public class Olive extends Pizzadecorator{
    public Olive(pizza pizz){
        super(pizz);
    }
    @Override
    public String getDescription(){
        return pizz.getDescription()+"with olive";
    }
    @Override
    public double getCost(){
        return pizz.getCost()+100.0;
    }
}
