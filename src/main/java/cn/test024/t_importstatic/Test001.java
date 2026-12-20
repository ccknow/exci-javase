package cn.test024.t_importstatic;

import static java.lang.System.out;//静态导入字段
import static java.lang.Math.max;//静态导入方法
import static java.lang.Math.*;//静态导入所有方法和字段

public class Test001 {
    public static void main(String[] args) {
        /*
         * 静态导入用来简化程序对类静态属性和方法的调用 import static 包名.类名.静态属性|静态方法|* import static
         * java.lang.System.out
         * 
         * import staitc java.lang.Math.*
         */
        // 静态导入import static java.lang.System.out;
        // 不用写System.out.println("哈哈");省略了System
        out.println("哈哈");
        // 如果import static java.lang.Math.max;后
        // 就不用写out.println(Math.max(3, 5));省略了类名Math
        System.out.println(max(3, 5));
        System.out.println(PI);
    }
}