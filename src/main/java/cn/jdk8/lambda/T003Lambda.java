package cn.jdk8.lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class T003Lambda {
    /**怎么编写lambda表达式?
     * 1：看参数
     * 2：看返回值
     *
     * 下面的是函数式接口:Object中的方法除外，static方法除外，default方法除外
     * jdk1.8之前的一些函数式接口
     * java.lang.Runnable
     * java.util.concurrent.Callable<V>
     * java.util.Comparator<T>
     * 下面介绍几个常用的：都在java.util.function包下。
     * Supplier<T>:代表一个输出
     * Consumer<T>:代表一个输入
     * Predicate<T>:输入是T，输出是boolean
     * BiConsumer<T, U>:代表两个输入
     * Function<T, R>:代表一个输入和输出
     * BiFunction<T, U, R>:代表两个输入和一个输出。
     * UnaryOperator<T>:代表一个输入，一个输出，但是，输入和输出是相同类型。
     * BinaryOperator<T>:代表两个输入，一个输出，但是全都是相同类型。
     * 其他的都与上面的类似，属于上面的基础上进行的扩展。
     * @author 12706
     *
     *1、静态方法的引用
     *2、实例方法的引用
     *3、对象方法的引用
     *4、构造方法的引用
     */
    //原文链接：https://blog.csdn.net/qq_37334135/article/details/94324547
    //https://www.cnblogs.com/mrhgw/p/9171883.html
    //https://blog.csdn.net/qq_28410283/article/details/80633292
    public static void main(String[] args) {
        // T003Lambda t = new T003Lambda();
        // t.t6x();
        t15();
    }
    
    public static void t14(){
        
    }
    
    public static void t15(){
        int result = calculateNum((left, right)->{
            return left + right;
        });
        System.out.println(result);
    }
    
    public static int calculateNum(IntBinaryOperator operator) {
        int left = 20;
        int right = 10;
        return operator.applyAsInt(left, right);
    }
    
    public static void t1(){
        //1、无参无返回值,没有参数括号是不能省的，只有一句代码那么{}就可以省了
        Runnable r = () -> System.out.println("helloWorld");
        r.run();
    }
    
    public static void t2() throws Exception{
        //2、无参有返回值，只有一句话那么return就可以省了
        Callable<Integer> c = () -> 5;
        Supplier<String> supplier = () -> "world";
        c.call();
        supplier.get();
    }
    
    public static void t3(){
        //3、有参无返回值
        Consumer<String> c = s -> System.out.println(s+":world");
        c.accept("oko");
    }
    
    public static void t4(){
        //4、有参有返回值
        Function<String, Integer> f = s -> Integer.valueOf(s) * 15;
        f.apply("2");
        
        Supplier<String> supplier = () -> "world";
    }
    
    
    public static void txx(){
        Supplier<String> supplier = () -> "老唐是个渣渣……";
        supplier.get();
    }
    
    public static void t44(){
        //4、有参有返回值
        ToIntFunction<String> f = s -> Integer.valueOf(s) * 15;
        f.applyAsInt("4");
    }
    
    public static void t444(){
        /**
            Function<Integer, R> IntFunction<R> 
            Function<Long, R> LongFunction<R> 
            Function<Double, R> DoubleFunction<R> 
            Function<Double,Integer>  DoubleToIntFunction  
            Function<Double,Long>  DoubleToLongFunction  
            Function<Long,Double>  LongToDoubleFunction  
            Function<Long,Integer>  LongToIntFunction 
            Function<R,Integer>  ToIntFunction<R> 
            Function<R,Long>  ToLongFunction<R> 
            Function<R,Double>  ToDoubleFunction<R> 
            Function<T,T>  UnaryOperator<T>  
            BiFunction<T,T,T>  BinaryOperator<T>  
            Consumer<Integer> IntConsumer 
            Consumer<Double> DoubleConsumer 
            Consumer<Long> LongConsumer 
            BiConsumer<T,Integer>  ObjIntConsumer<T> 
            BiConsumer<T,Long>  ObjLongConsumer<T> 
            BiConsumer<T,Double>  ObjDoubleConsumer<T> 
            Predicate<Integer> IntPredicate 
            Predicate<Double> DoublePredicate 
            Predicate<Long> LongPredicate 
            Supplier<Integer> IntSupplier 
            Supplier<Double> DoubleSupplier 
            Supplier<Long> LongSupplier 
            Supplier<Boolean>  BooleanSupplier 
            UnaryOperator<Integer> IntUnaryOperator 
            UnaryOperator<Double> DoubleUnaryOperator 
            UnaryOperator<Long> LongUnaryOperator 
            BinaryOperator<Integer>  IntBinaryOperator 
            BinaryOperator<Long>  LongBinaryOperator 
            BinaryOperator<Double>  DoubleBinaryOperator 
            Function<T, Boolean>  Predicate<T> 
            BiFunction<T,U,Boolean>   
         */
    }
    
    public static void t5(){
         /*
        最基础的：Consumer<T>,Supplier<>,Predicate<T>返回boolean用来测试，比如filter的参数,Function<T,U>
        双重：BiConsumer<T,U>两个输入，BiFunction<T, U, R>T,U表示输入，R表示输出
            BiPredicate<T, U>两个输入
        UnaryOperator<T>:代表一个输入，一个输出，但是，输入和输出是相同类型。继承Function
        BinaryOperator<T>:代表两个输入，一个输出，但是全都是相同类型。继承BiFunction
        IntConsumer输入int,IntSupplier输入int,IntFunction<R>输入int,IntPredict输入int
        此外还有Doublexxx,Longxxx等，另外还有些感觉用不到的，看源代码即可。
        比如ToLongFunction<T>输入是T，输出是Long
         */
        Predicate<String> predicate = str -> str.charAt(0)>'a';
        BiConsumer<Integer,String> biConsumer = (num,str)->System.out.println(num+":"+str);
        BiFunction<Integer,String,Integer> biFunction = (num,str)->Integer.valueOf(str)+num;
        BiPredicate<Integer,Integer> biPredicate = (num1,num2)->num1>num2+3;

    }
    
    public static void t6(){
        /*
        通过对象名引用成员方法  实例方法的引用
        使用前提是对象名是已经存在的,成员方法也是已经存在  实例对象的方法能满足函数式接口的实现
        就可以使用对象名来引用成员方法
        */
        Supplier<String> supplier = () -> {
            T003Lambda express = new T003Lambda();
            return express.t66();
        };
        String result = supplier.get();
        System.out.println(result);
            
        //使用实例方法引用改造
        //对象存在  express
        //方法存在 pop
        T003Lambda ex = new T003Lambda();
        Supplier<String> supplier2 = ex::t66;
        System.out.println(supplier.get());
        System.out.println(supplier2.get());
    }

    public String t66(){
        return "success";
    }
    
    public void t6x(){
        Consumer<Object> cc = System.out::println;
        cc.andThen(cc);
    }
    
     /**
     * 静态方法的引用
     */
    public static void t7(){
        Function<Integer,Integer> f1 = num1 -> Math.abs(num1);
        //静态方法引用
        //类存在 Math
        //静态方法存在 abs
        Function<Integer, Integer> f2 = Math::abs;
        System.out.println(f1.apply(-10));
        System.out.println(f2.apply(-10));
    }
    
    static class Person{
        private String name;
        public Person(){
            super();
            System.err.println("无参");
        }
        public Person(String name){
            this.name = name;
            System.err.println("有参数");
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }
    
    /**
     * 构造方法的引用
     */
    public static void t8(){
        Function<String, Person> f1 = name -> new Person(name);
        Function<String, Person> f2 = Person::new;
        System.out.println(f1.apply("tom"));
        System.out.println(f2.apply("f2"));
        int[] ss = new int[30];
    }
    
    class Teacher{
        private String name = "早上好";
        public void say(Teacher t, String context){
            System.out.println(t.getName() + context);
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }

    public void t9(){
        Teacher teacher = new Teacher();
        BiConsumer<Teacher, String> bi = (t, s) -> System.err.println(t.getName() + s);
        bi.accept(teacher, "哈利波特");
    }
    
    /**
     * 对象方法的引用
     * 抽象方法的第一个参数刚好是实例的类型，后面的参数和实例方法的参数类型一致（即输入参数类型和返回类型一致）
     * 类名::方法名， 和静态方法引用的写法一样
     * 了解就好，前面两个是重点
     * 注:要求函数一定要求有参数像Suppier就不行
     * 真的很诡异
     *
     */
    public void t10(){
        Teacher teacher = new Teacher();
        BiConsumer<Teacher, String> bi = teacher::say;
        bi.accept(teacher, "哈利波特");
    }
    
    public static void t11(){
        List<String> strList = Arrays.asList("YangHang", "AnXiaoHei", "LiuPengFei");
        strList.forEach(x -> {
            System.out.println(x);
        });
        
        Consumer<Integer> fun = System.out::println;
    }
    
    public static void t12(){
        Map<String, String> map = new LinkedHashMap<>();
        map.put("a", "1");
        map.put("b", "2");
        map.put("c", "3");
        map.put("d", "4");
        map.put("e", "5");
        map.put("f", "6");
        map.forEach((k, v) -> {
            String key = k + "|";
            String value = v + '@';
            System.out.println(key + "====" + value);
        });
    }
    
    public static void t13(){
        List<String> arr = new ArrayList<>();
        arr.add("1a");
        arr.add("2b");
        arr.add("3c");
        arr.add("4d");
        arr.add("5e");
        arr.add("6f");
        arr.add("7g");
        arr.forEach((temp) -> {
            temp = temp + "sf";    
            System.out.println(temp);
        });
    }
}
