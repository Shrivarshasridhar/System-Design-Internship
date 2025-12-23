package Systemdesignnew.LLD.PATTERNS.Decorator;

abstract class Pizzadecorator implements pizza{
    protected pizza pizz;
    public Pizzadecorator(pizza pizz){
        this.pizz=pizz;
    }
    @Override
    public String getDescription(){
        return pizz.getDescription();
    }
    @Override
    public double getCost(){
        return pizz.getCost();
    }
}