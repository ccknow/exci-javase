package cn.test002.t_annotation.annt001;
import java.util.Date;
public class Test001 {
    public static void main(String args[]) {
        Date date = new Date();
        System.out.println(date.toLocaleString());
        DeprecatedTest de = new DeprecatedTest();
        de.doSomething();

        OverrideTest ov = new OverrideTest();
        System.out.println(ov);
    }
}

class DeprecatedTest {
    @Deprecated
    // Deprecated 过时的,不建议使用的
    public void doSomething() {
        System.out.println("doSomething");
    }

}

class OverrideTest {
    // 覆盖了Object类中的toString()方法
    @Override
    public String toString() {
        return "This is overrideTest";
    }
}
