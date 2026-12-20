package cn.test025.t_objects.classLoader.test001;

public class StaticExc {
    public static void main(String[] args) {

    }
}

interface Watch {
    public static int a = 1;

    void look();

    public int b = 4;

}

interface Bick extends Watch {

}

class TV implements Watch {
    public void look() {
        Watch watch = new TV();

    }
}

class One {
    public static final int a = new Integer(10);
    static {
        System.out.println("One静态代码块执行");
    }
}

class Exc {
    private static int a = 1;
    static {
        System.out.println("a=" + a);
    }

    private static int b = 4;
    static {
        System.out.println("b=" + b);
    }
}