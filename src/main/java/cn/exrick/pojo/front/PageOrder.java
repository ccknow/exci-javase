package cn.exrick.pojo.front;

import java.io.Serializable;
import java.util.List;

/**
 * @author Exrickx
 */
public class PageOrder implements Serializable{
    private static final long serialVersionUID = 4236565752080750456L;

    private int total;

    private List<Order> data;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<Order> getData() {
        return data;
    }

    public void setData(List<Order> data) {
        this.data = data;
    }
}
