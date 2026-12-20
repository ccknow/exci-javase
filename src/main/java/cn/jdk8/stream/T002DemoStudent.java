package cn.jdk8.stream;

public class T002DemoStudent {
    private Integer id;
    private Integer age;
    private String name;
    private String sex;
    private boolean flag;

    public T002DemoStudent() {
        super();
    }

    public T002DemoStudent(Integer id, Integer age, String name, String sex, boolean flag) {
        super();
        this.id = id;
        this.age = age;
        this.name = name;
        this.sex = sex;
        this.flag = flag;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}
