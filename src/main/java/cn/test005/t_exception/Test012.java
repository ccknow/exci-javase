package cn.test005.t_exception;

/*
 * 本例演示人做飞机出现故障的小程序
 */
public class Test012 {
    public static void main(String[] args) {
        t1();
    }
    
    public static void t1() {
        Test012Person p1 = new Test012Person("小明", 20, "北方航空公司");// 定义两个人做飞机
        Test012Person p2 = new Test012Person("傻根", 250, "南方航空公司");
    }
}

// 定义人这个类
class Test012Person {
    private String name;
    private int age;

    Test012Person(String name, int age, String feijimingcheng) {
        this.name = name;
        this.age = age;
        Test012Plane feiji = new Test012Plane(feijimingcheng);
    }

    public String getname() {
        return name;
    }
}

class Test012Plane {
    private String name;

    Test012Plane(String name) {
        this.name = name;
    }

    public void fly() throws Test012FeijiguzhangException {
        System.out.println(name + "飞机正常飞行");
        throw new Test012FeijiguzhangException(new Test012Person("傻根", 250, "南方航空公司"));
    }

    public void stop() {
        System.out.println(name + "飞机降落");
    }
}

// 定义飞机故障的异常类,可以控制的异常
class Test012FeijiguzhangException extends Exception {
    private static final long serialVersionUID = -6672143216805669616L;

    String name;

    Test012FeijiguzhangException(Test012Person p) {
        name = p.getname();
        shit();
    }

    public void shit() {
        System.out.println(name + "想开飞机窗户");
    }

    public void fuck() {
        System.out.println(name + "随地大小便");
    }
}

// 不可以处理的异常，比如不可抗力
class Test012BukekangliException extends RuntimeException {
    private static final long serialVersionUID = -8289673342544056641L;

    public void over() {
        System.out.println("飞机爆炸完蛋");
    }
}
