package cn.test003.t_introspector.beanUtil;
import java.util.Date;
public class People{
    private String name="QQ";
    private int age;
    Date birthday;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public Date getBirthday() {
        return birthday;
    }
    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }
    @Override
    public String toString() {
        return "People [name=" + name + ", age=" + age + ", birthday="
                + birthday + "]";
    }
}
