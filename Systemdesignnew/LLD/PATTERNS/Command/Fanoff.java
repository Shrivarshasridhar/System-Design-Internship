package Systemdesignnew.LLD.PATTERNS.Command;

public class Fanoff implements Command{
    Fan fan;
    public Fanoff(Fan fan){
        this.fan = fan;
    }
    public void execute(){
        fan.off();
    }
    public void undo(){
        fan.on();
    }
}
