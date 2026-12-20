package cn.test007.t_extends.test003;

public class Test003Son extends Test003Parent {
    public void init() {
        super.init();
        System.out.println("3 son init");
        this.demo();
    }

    public void demo() {
        System.out.println("4 son demo");
    }

    public static void main(String[] args) {
        // this 方法 指当前运行类
        Test003Son son = new Test003Son();
        son.init();
    }
}
