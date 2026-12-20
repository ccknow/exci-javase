package cn.test016.t_collection;
public class Person {
    //name 和 age 同时相等才是同一个对象
    private String name;
    private Integer age;
    public Person(String name, Integer age) {
        super();
        this.name = name;
        this.age = age;
    }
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

    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof Person)){
            return false;
        }
        Person p = (Person)obj;
        if(name == null){
            if(p.getName()==null && (p.getAge() == age)){
                return true;
            }
        }else if(age == null){
            if(p.getAge()==null && (p.getName() == name)){
                return true;
            }
        }else{
            if((name == p.getName()) && (age == p.getAge())){
                return true;
            }
        }
        return false;
    }
    
    public static void main(String[] arg){
        Person person1 = new Person("张三",20);
        Person person2 = new Person("张三",20);
        System.out.println(person1.equals(person2));
    }
}
