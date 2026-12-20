package cn.test002.t_annotation.exec001;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
@SuppressWarnings("all")
public class MyJunitRunner 
{
    public static void main(String args[]) throws Exception
    {
        //method1();
        method2();
    }
    
    public static void method1()throws Exception
    {
        //思路：取得类的字节码
        Class clazz = Test5.class;
        //反射其中的成员，此处是方法成员
        Method methods[]= clazz.getMethods();
        //谁有MyTest注解，就执行谁
        for(Method m:methods)
        {
            boolean b = m.isAnnotationPresent(MyTest.class);
            System.out.println(b+"==="+m.getName());
            if(b)
                m.invoke(clazz.newInstance(), null);
        }
    }
    
    public static void method2() throws Exception 
    {
        Class clazz = Test5.class;
        Method methods[] = clazz.getMethods();
        for(Method m:methods)
        {
            boolean b = m.isAnnotationPresent(MyTest.class);
            //System.out.println(b+"==="+m.getName());
            if(b)
            {
                //进一步判断是否有time属性，有的话，方法执行时间必须控制在time指定的范围内
                MyTest mt = m.getAnnotation(MyTest.class);//获取方法上注解的实例
                long time = mt.time();//获取注解的属性值，注意！ time()是属性，不是方法。
                System.out.println("time参数："+time+"毫秒");
                long before =System.currentTimeMillis();
                m.invoke(clazz.newInstance(), null);
                long now = System.currentTimeMillis()-before;
                System.out.println("用时："+now+"毫秒");
                if(now>time)
                {
                    throw new RuntimeException("超时了");
                }
            }
        }
    }
}
