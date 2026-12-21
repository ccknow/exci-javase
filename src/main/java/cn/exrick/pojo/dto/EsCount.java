package cn.exrick.pojo.dto;

import java.io.Serializable;

/**
 * @author Exrickx
 */
public class EsCount implements Serializable {
    private static final long serialVersionUID = 7416200095890641333L;
    private Integer count;

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
