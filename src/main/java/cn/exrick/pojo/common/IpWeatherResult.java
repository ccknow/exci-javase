package cn.exrick.pojo.common;

import java.io.Serializable;
import java.util.List;

/**
 * @author Exrickx
 */
public class IpWeatherResult implements Serializable {
    private static final long serialVersionUID = -6991477941512777015L;

    String msg;

    List<City> result;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public List<City> getResult() {
        return result;
    }

    public void setResult(List<City> result) {
        this.result = result;
    }
}
