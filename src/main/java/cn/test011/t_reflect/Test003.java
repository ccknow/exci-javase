package cn.test011.t_reflect;

import java.lang.reflect.Method;
import cn.test011.t_reflect.t001.Person;

public class Test003 {
    public static void main(String[] args) throws Exception {
        t3();
    }

    public static void t1() throws Exception {
        Class<?> type = Class.forName("cn.test011.t_reflect.t001.Person");
        Method[] m1 = type.getDeclaredMethods();
        for (int i = 0; i < m1.length - 1; i++) {
            System.out.println("me[" + i + "]==" + m1[i]);
        } // 显示Persn类中定义的所有方法，不包括构造方法

        Method m = type.getDeclaredMethod("method3", new Class[] { String.class });
        m.setAccessible(true);// 强制取消私有方法的访问权限

        m.invoke(type, new Object[] { "小林桑你好" });
        Method mm = type.getDeclaredMethod("method4", new Class[] {});
        mm.setAccessible(true);
        mm.invoke(type, new Object[] {});
    }

    public static void t2() throws Exception {
        /*
         * 获取Person类的 Class对象 Type 会抛出ClassNotFoundException 异常
         * 、、、、、用这个Class类型对象可以创建Person类的实例
         */
        Class<?> Type = Class.forName("cn.test011.t_reflect.t001.Person");
        /*
         * Type对象调用Class类中的方法：getDeclaredMethods() 可以获得Person类中所有方法的类型数组
         * 这个数组中包含着所有Person的方法 要导入java.lang.reflect.*;包
         */
        Method[] m1 = Type.getDeclaredMethods();
        // 用for循环的增强写法可以打印所有的方法声明，包含私有方法
        for (Method m : m1) {
            System.out.println(m);
        }
//      //用for循环的增强写法可以打印所有的方法声明，包含私有方法
//      for(int i= 0;i<m1.length; i++)
//      {
//          System.out.println(m1[i]);
//      }
    }
    
    public static void t3() throws Exception {
        /*获取Person类的  Class对象 Type
         * 第二种方法：Person.class来获取，不会抛出异常
         *、、、、、用这个Class类型对象可以创建Person类的实例
        */
        Class<?> Type = Person.class;
        //创建Person类的Class对象的实例
        Object obj = Type.newInstance();
        /*
         * 会抛出InstantiationException异常:
         * Person类中如果没有空参数构造方法将抛出此异常
         * 
         * 抛出IllegalAccessException异常
         * 如果Person类构造方法为私有标识的时候抛出此异常
         */
        /*
         * System.out.println( obj instanceof Person );
         * 结果为true，说明obj是Person 的一个实例。
         */
        Method mString = Type.getMethod("method", new Class[]{String.class});
        /*创建要调用的方法的 方法对象
         * 导包java.lang.reflect.*;
         */
        Object result = mString.invoke(obj,new Object[]{"小明"})  ;
        //用方法的对象来调用invoke方法，第一个参数是对象的实例，第二个参数是new Object[]{"字符串实参"}
        
        System.out.println(result);//输出  小明大家好
        /*result是Object类型的，可以转换为String
         String ss = (String)result; 不会报错
        */
        Method mint = Type.getMethod("method2", new Class[]{int.class,int.class});
        Object result2 = mint.invoke(obj, new Object[]{3,3});
        System.out.println(result2);
        //invoke方法返回值类型是Object类型，所传的实参也必须是Object[]{}
    }
}
