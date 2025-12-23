package Systemdesignnew.LLD.PATTERNS.Proxy.Badcode;

public class Vedio {
    private String url;
    public Vedio(String url){
       this.url=url;
        load();
    }
    public void load(){
        System.out.println("Loading vedio from "+this.url);
    }
    public void play(){
        System.out.println("Playing vedio from "+this.url);
    }
}
