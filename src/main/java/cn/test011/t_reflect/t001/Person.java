package cn.test011.t_reflect.t001;

//普通员工
public class Person {
    int gonghao;
    int gongzi; // 姓名，工号，工资
    private Long id;
    private String name;
    private int age;
    // private int riqi=3;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Person(String name, int gonghao, int gongzi) {
        this.name = name;
        this.gonghao = gonghao;
        this.gongzi = gongzi;
    }

    // 修改普通员工的属性
    void set(String name, int gonghao, int gongzi) {
        this.name = name;
        this.gonghao = gonghao;
        this.gongzi = gongzi;
    }

    // 显示员工的属性
    public void get() {
        System.out.println("普通员工的姓名:" + name + "工号:" + gonghao + "工资:" + gongzi);
    }
    
    public void getName() {
        System.out.println("这是基层员工的姓名:" + name + "工号:" + gonghao + "工资:" + gongzi);
    }

    public void getting(int m, int n) {
        System.out.println("m=" + m + "  n=" + n);
    }

    public void getNum(int m, int n) {
        System.out.println("m=" + m + "  n=" + n);
    }
    
    public String method(String s) {
        return s + "大家好";
    }

    public int method(int x, int y) {
        for (int i = 0; i < 13; i++) {
            x++;
            y--;
            System.out.println("x==" + x + "  y==" + y);
        }
        return x;
    }

    public int method2(int x, int y) {
        return x + y;
    }

    public static void method2() {
        System.out.println("hello world");
    }

    private static void method3(String s) {
        System.out.println(s);
    }

    private static void method4() {
        System.out.println("成功调用私有方法");
    }

    @Override
    public String toString() {
        return "Person [gonghao=" + gonghao + ", gongzi=" + gongzi + ", id=" + id + ", name=" + name + ", age=" + age
                + "]";
    }

    public int getAge() {
        return age;
    }
}