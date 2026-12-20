package cn.test028.t_proxy.jdk;

import java.util.Date;

public class Person028jdk implements PersonInface{
    private String name = "张三";
    private Integer age = 20;
    private Date birthday = new Date(System.currentTimeMillis());
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public Date getBirthday() {
        return birthday;
    }
    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

//  public String toString() {
//      return "Person [name=" + name + ", age=" + age + ", birthday="
//              + birthday + "]";
//  }
}
