package Systemdesignnew.LLD.PATTERNS.Command;

public class Fanon implements Command{
    Fan fan;
    public Fanon(Fan fan){
        this.fan = fan;
    }
    public void execute(){
        fan.on();
    }
    public void undo(){
        fan.off();
    }
}
