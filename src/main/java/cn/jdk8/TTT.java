package cn.jdk8;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class TTT {

    transient int k = 30;
    public static void main(String[] args) {
        try {
            t11();
        }finally {
            
        }
        

    }
    
    public static void t11() {

//   B+ 树插入操作平均时间复杂度是O(logn)，最坏时间复杂度是O(nlogn)
//   哈希表的插入时间复杂度平均O(1),最好O(1),最差O(n)。
//        排序链表的插入时间复杂度平均O(n),最好O(1),最差O(n)。
//        数组的查询时间复杂度平均O(n),最好O(1),最差O(n)。
//        二叉树的查询时间复杂度平均O(logn),最好O(logn),最差O(n)。
//        二叉查找树的时间复杂度平均O(logn),最好O(logn),最差O(logn)。
//        二叉平衡树的时间复杂度平均O(logn),最好O(logn),最差O(logn)。
//        红黑树插入的操作平均时间复杂度为O(logn)，最坏的时间复杂度是O(2logn)
//        快排的时间复杂度平均O(nlogn),最好O(nlogn),最差O(n2)。
//        堆排序的时间复杂度平均O(nlogn),最好O(nlogn),最差O(nlogn)。
//        冒泡排序的时间复杂度平均O(n2),最好O(n),最差O(n2)。
//        插入排序的时间复杂度平均O(n2),最好O(n),最差O(n2)。
//        选择排序的时间复杂度平均O(n2),最好O(n2),最差O(n2)。
//        归并排序的时间复杂度平均O(nlogn),最好O(nlogn),最差O(nlogn)。
//        希尔排序的时间复杂度最好O(n),最差O(n2)。
//比较次数与初始序列无关的排序方法：选择排序和堆排序
        
        



    }
    
    
    

    public static void t1() {
        int x = 1, y = 2, z = 3;
        // System.out.println(y+=z--/++y);
        int arr[] = { 2, 3, 4, 5 };
        System.out.println(1 << 31);

        
Callable<Integer> obj = () -> Math.round(20);
Runnable rrr = () -> {
    System.out.println("Hello, World!");
};
Function<String, Integer> fff = s -> s.length();
Consumer<String> ccc = s -> System.out.println(s.toUpperCase());
Predicate<Integer> ppp = n -> n % 2 == 0;
Supplier<Double> sss = () -> Math.random();
    }

    public static void t2() {
        byte x = 22;
        byte y = 022;
        byte z = 0x22;
        System.out.println("" + x);
        System.out.println("" + y);
        System.out.println("" + z);
    }

    public static void t3() {
        for (int i = 5; i > 0; i--) {
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
    public static void t4() {
        char c = 'b';
        switch (c) {
            case 'p' : System.out.println("阿富汗"); 
            case 'b' : System.out.println("波士顿"); 
            case 'c' : System.out.println("长岛"); 
            case 'd' : System.out.println("多伦多"); 
            case 'e' : System.out.println("意大利"); 
            case 'f' : System.out.println("佛罗里达"); 
            default : System.out.println("旧金山");
        }
    }

    double method(byte x, double y) {
        return (short) x / y * 2;
    }

}
