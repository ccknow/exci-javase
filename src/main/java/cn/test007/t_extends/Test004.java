package cn.test007.t_extends;

public class Test004 {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        // Fu f = new Fu();
        Test004Fu f = new Test004Fu("李四");
        // System.out.println("1 "+f.getname());
        Test004Zi z = new Test004Zi("张三");
        System.out.println("2   " + f.name);
        System.out.println("3   " + z.name);
    }
}

class Test004Fu {
    Test004Fu() {

    }

    String name;

    Test004Fu(String name) {
        this.name = name;
    }

    String getname() {
        return name;
    }
}

class Test004Zi extends Test004Fu {

    Test004Zi(String name) {
        super(name);
    }
}
