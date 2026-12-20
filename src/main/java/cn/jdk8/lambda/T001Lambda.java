package cn.jdk8.lambda;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public interface T001Lambda {
    public static void main(String[] args) {
        t3();
    }
    
//    说明： 
//    (参数1，参数2…)表示参数列表；->表示连接符；{}内部是方法体 
//    1、=右边的类型会根据左边的函数式接口类型自动推断； 
//    2、如果形参列表为空，只需保留()； 
//    3、如果形参只有1个，()可以省略，只需要参数的名称即可； 
//    4、如果执行语句只有1句，且无返回值，{}可以省略，若有返回值，则若想省去{}，则必须同时省略return，且执行语句也保证只有1句； 
//    5、形参列表的数据类型会自动推断； 
//    6、lambda不会生成一个单独的内部类文件； 
//    7、lambda表达式若访问了局部变量，则局部变量必须是final的，若是局部变量没有加final关键字，系统会自动添加，此后在修改该局部变量，会报错；

    public static void t1(){
        String[] atp = {"Rafael Nadal", "Novak Djokovic", "Stanislas Wawrinka",
                "David Ferrer", "Roger Federer", "Andy Murray",
                "Tomas Berdych", "Juan Martin Del Potro"};
        List<String> players = Arrays.asList(atp);

        // jdk7以前的循环方式
        for (String player : players) {
            System.out.print(player + "; ");
        }
        System.out.println();
        
        // 使用 lambda 表达式以及函数操作(functional operation)
        players.forEach((player) -> System.out.print(player + "; "));
        System.out.println();
        
        //在 Java 8 中使用双冒号操作符(double colon operator)
        System.out.println("在 Java 8 中使用双冒号操作符");
        players.forEach(System.out::println);
    }

    public static void t2(){
        new Thread(new Runnable(){
            @Override
            public void run() {
                System.out.println("我日");
            }
        });
        
        new Thread(()->System.out.println("我日"));

    }

    //java8 双冒号运算符::
    //类名::方法名 
    //注意是方法名，后面没有括号()。
    //为啥不要括号，因为这样的是式子并不代表一定会调用这个方法。
    //这种式子一般是用作Lambda表达式，Lambda有所谓懒加载嘛，不要括号就是说，看情况调用方法。 
    public static void t3(){
        String[] cloursArr = {"red", "yellow", "blue", "black"};
        List<String> cloursList = Arrays.asList(cloursArr);
        System.out.println("排序前："+cloursList);
        Collections.sort(cloursList, (s1, s2) -> s1.compareTo(s2));
        System.out.println("排序后："+cloursList);
        
        //191435
        

    }
    
//    public static void t4(){
//        LambdaExci a1 = () -> 2;
//        
//
//    }
    
    interface LambdaExci{
        public Integer getName();
        public void get();
        public Integer add(Integer x,Integer y);
        public Integer sum(Integer x);    
    }

    
}
