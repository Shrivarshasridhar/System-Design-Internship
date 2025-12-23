package Systemdesignnew.LLD.PATTERNS.Command;

public class Button {
    Command command;
    public Button(Command command){
        this.command = command;
    }
    public void press(){
        command.execute();
    }
    public void undo(){
        command.undo();
    }

}
