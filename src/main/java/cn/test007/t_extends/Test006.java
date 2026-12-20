package cn.test007.t_extends;

public class Test006 {
    public static void main(String args[]) {
        t1();
    }
    
    public static void t1(){
        Test006Person P = new Test006Person("张三", 250, 2500);
        Test006Jingli J = new Test006Jingli("李四", 251, 3000);
        P.get();
        J.get();
        P.set("王五", 1, 100);
        J.set("小明", 2, 200);
        P.get();
        J.get();
    }
}

// 普通员工
class Test006Person {
    String name;
    int gonghao;
    int gongzi; // 姓名，工号，工资
    private int riqi = 3;

    Test006Person(String name, int gonghao, int gongzi) {
        this.name = name;
        this.gonghao = gonghao;
        this.gongzi = gongzi;
    }

    void set(String name, int gonghao, int gongzi) // 修改普通员工的属性
    {
        this.name = name;
        this.gonghao = gonghao;
        this.gongzi = gongzi;
    }

    // 显示员工的属性
    void get() {
        System.out.println("普通员工的姓名:" + name + "工号:" + gonghao + "工资:" + gongzi);
    }

    private int method() {
        int x = 0;
        for (int i = 0; i <= 9; i++) {
            x++;
        }
        return x;
    }

    private static void method2() {
        System.out.println("我来啦，哈哈哈哈");
    }
}

// 经理继承了普通员工
class Test006Jingli extends Test006Person {
    Test006Jingli(String name, int gonghao, int gongzi) {
        super(name, gonghao, gongzi);
    }

    private int money;// 经理独有的属性

    // 显示经理的属性
    void get() {
        System.out.println("经理的姓名:" + name + "工号:" + gonghao + "工资:" + gongzi);
    }

    // 修改经理的属性 覆盖了普通员工的方法
    void set(String name, int gonghao, int gongzi) {
        this.name = name;
        this.gonghao = gonghao;
        this.gongzi = gongzi + money;
    }
}