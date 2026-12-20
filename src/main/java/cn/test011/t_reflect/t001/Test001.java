package cn.test011.t_reflect.t001;

import java.lang.reflect.Method;

public class Test001 {

    public static void main(String[] args)  throws Exception {
        //Class类是java反射的入口点
        //Class<?> classType = Class.forName("Person");
        Class<?> classType = Class.forName("java.lang.String");
        //java把类中所有的方法共有属性都封装成了一个类，通过Method这个对象，可以找到所有的方法声明，但是不包括方法体
        Method[] method = classType.getDeclaredMethods();
        /*
        for(Method t :methods)
        {
            System.out.println(t);
        }
        */
        
        //第二种：通过调用.class的方式：
        Class<?> classType2 = Person.class;
        
        Method[] me = classType2.getDeclaredMethods();
           for(int i =0 ;i<me.length-1;i++)
            {
                System.out.println("me["+i+"]=="+me[i]);
            }
        //获得Person类所对应的Class对象
        //Object Person = classType2.newInstance();
        //Method method = 
        Object obj = classType2.newInstance();
        System.out.println(obj instanceof Person);
        //classType2.getMethod("get",null);
        Method rec1 = classType2.getMethod("getting",new Class[]{int.class,int.class});
        Object result = rec1.invoke(obj,new Object[]{1,3});
        System.out.println(result);
        Method rec2 = classType2.getDeclaredMethod("method",new Class[]{int.class,int.class});
        Object result2 =  rec2.invoke(obj, new Object[]{0,0});
        System.out.println((Integer)result2);
        
    } 

}
