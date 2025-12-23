package Systemdesignnew.LLD.PATTERNS.Proxy.Goodcode;

import Systemdesignnew.LLD.PATTERNS.Proxy.Badcode.Vedio;

public class ProxyVedio {
    private String url;
    private Vedio realVedio; 

    public ProxyVedio(String url) {
        this.url = url;
    }

    public void play() {
        if (realVedio == null) {   
            realVedio = new Vedio(this.url);
        }
        realVedio.play();
    }
}
