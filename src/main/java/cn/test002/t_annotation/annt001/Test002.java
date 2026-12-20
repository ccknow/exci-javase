package cn.test002.t_annotation.annt001;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Test002 {
    public static void main(String args[]) {
        int c = 5 / 0;
        System.out.println(c);
    }

    public void method() {

    }
}

class t extends Test002 {
    @Override
    // 说明是否覆盖了父类的方法。
    public void method() {
        // 子类重写的方法，修饰符必须大于等于父类修饰符 public > protected > >private
        super.method();
    }

    @Deprecated
    // 说明此方法过时了（也许线程安全问题，也许是功能少）。
    public static void method1() {

    }

    @SuppressWarnings({ "unused", "rawtypes" })
    // 抑制警告,后面有跟着1个或多高字符串
    public static void method2() {
        List li = new ArrayList();
    }

    @SuppressWarnings("all")
    public static void method3() {
        Date d = new Date();
        System.out.println(d.toLocaleString());
        method1();
    }
}
