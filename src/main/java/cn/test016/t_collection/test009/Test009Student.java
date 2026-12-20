package cn.test016.t_collection.test009;

import java.util.Date;

public class Test009Student {
    Date date;
    String s1;
    String s2;
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public String getS1() {
        return s1;
    }
    public void setS1(String s1) {
        this.s1 = s1;
    }
    public String getS2() {
        return s2;
    }
    public void setS2(String s2) {
        this.s2 = s2;
    }
    @Override
    public String toString() {
        return "Student [date=" + date + ", s1=" + s1 + ", s2=" + s2 + "]";
    }
}
