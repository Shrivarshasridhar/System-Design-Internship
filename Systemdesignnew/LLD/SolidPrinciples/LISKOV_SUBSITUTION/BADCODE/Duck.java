public class  Duck extends Bird{
    @Override
    public void fly(){
        throw new UnsupportedOperationException("Ostrich cannot fly");
    }
    
}