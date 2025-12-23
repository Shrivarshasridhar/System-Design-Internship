package Systemdesignnew.LLD.PATTERNS.Command;

public class Main {
    public static void  main(String args[]){
        Fan f=new Fan();
        Button b1=new Button(new Fanoff(f));
        b1.press();
        b1.undo();

    }
}
