package cn.test025.t_objects;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Test003Double {

    public static void main(String[] args) {
        t1();
    }
    
    public static void t1() {
        float m = 3.6f;
        double n = 3.6;
        // 3.5999999046325684
        System.out.println((double) m);
        // 3.6
        System.out.println((float) n);
        // 9.536743172944284E-8
        System.out.println(n - m);
    }

    public static void t2(){
        BigDecimal b1 = new BigDecimal(1235.1235);
        String result = b1.toString();
        System.out.println(result); 
    }
    
    public static void t3(){
        Double double1 = 2.0; 
        DecimalFormat decimalFormat = new DecimalFormat("##.0000");//格式化设置   
        System.out.println(decimalFormat.format(double1));  
        System.out.println(0.000000000000000==double1); 
    }
    
    public static void t4(){
        BigDecimal bigDecimal = new BigDecimal("123456789.123456789");   
        String result = bigDecimal.toString();   
        System.out.println(result); 
    }

}
