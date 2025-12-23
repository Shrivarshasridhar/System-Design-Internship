package Systemdesignnew.LLD.PATTERNS.Decorator;

public  class Plainpizza implements pizza{
    @Override
    public String getDescription(){
        return "Plain Pizza";
    }
    @Override
    public double getCost(){
        return 100.0;
    }
}