package cn.exrick.pojo.dto;

import java.io.Serializable;

/**
 * @author Exrickx
 */
public class IpInfo implements Serializable{
    private static final long serialVersionUID = -7015203710550005222L;

    String url;

    String p;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getP() {
        return p;
    }

    public void setP(String p) {
        this.p = p;
    }
}
