package cn.jdk8.lambda;

import java.io.File;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;

public class TTT {
    private static final ThreadLocal<Object> threadLocal = new ThreadLocal<Object>() {
        /**
         * ThreadLocal没有被当前线程赋值时或当前线程刚调用remove方法后调用get方法，返回此方法值
         */
        @Override
        protected Object initialValue() {
            System.out.println("调用get方法时，当前线程共享变量没有设置，调用initialValue获取默认值！");
            return null;
        }
    };

    public void t() {
        Comparable a = null;
        Comparator c = null;
        ThreadLocal ss = null;
        new ThreadLocal<Object>();
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
        String s = df.format(new Date());
        String dir = "f:/" + s;
        File f = new File(dir);
        f.mkdirs();// ture 943031
    }

    public static void main(String[] args) {
        TTT ttt = new TTT();
        ttt.t();
    }

    
    public void test11() {
        Consumer<String> consumer1 = str-> System.out.println(str);
        consumer1.accept("北京");

        System.out.println("*******************");
        PrintStream ps = System.out;
        Consumer<String> consumer2 = ps::println;
        consumer2.accept("北京");
        
    }
    
 // 情况二：类 :: 静态方法
    //Comparator中的int compare(T t1,T t2)
    //Integer中的int compare(T t1,T t2)
    public void test3() {
        Comparator<Integer> com1 = (t1,t2)->Integer.compare(t1,t2);
        System.out.println(com1.compare(10,54));

        System.out.println("*********************");
        Comparator<Integer> com2 = Integer::compare;
        System.out.println(com2.compare(54,13));
    }
    
    //Function中的R apply(T t)
    //Math中的Long round(Double d)
    public void test4() {
        Function<Double,Long> func = new Function <Double, Long>() {
            @Override
            public Long apply(Double aDouble) {
                return Math.round(aDouble);
            }
        };
        System.out.println(func.apply(10.1));
        System.out.println("*******************");

        Function<Double,Long> func2 = a->Math.round(a);
        System.out.println(func2.apply(10.5));

        System.out.println("*******************");
        Function<Double,Long> func3 = Math::round;
        System.out.println(func3.apply(10.8));

    }
    
    // 情况三：类 :: 实例方法 
    // Comparator中的int comapre(T t1,T t2)
    // String中的int t1.compareTo(t2)
    public void test5() {
        Comparator<String> com1 = (s1,s2)->s1.compareTo(s2);
        System.out.println(com1.compare("abc","abd"));

        System.out.println("*******************");

        Comparator<String> com2 = String::compareTo;
        System.out.println(com2.compare("abd","abm"));//第一个参数当成函数的调用者
    }
    
    //BiPredicate中的boolean test(T t1, T t2);
    //String中的boolean t1.equals(t2)
    public void test6() {
        BiPredicate<String, String> pre1 = (s1,s2)->s1.equals(s2);
        System.out.println(pre1.test("abc","abc"));

        System.out.println("************************");

        BiPredicate<String,String> pre2 = String::equals;
        System.out.println(pre2.test("abc","abd"));
    }
}
