package cn.test003.t_introspector.intro;
//内省：操作属性的，get  set方法
import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;

public class Test1
{
    public static void main(String args[]) throws Exception
    {
        Demo d = new Demo();
        //d.test1();
        //d.test2();
        d.test3();
    }
}

class Demo
{
    public void test1() throws Exception 
    {
        //获取Person类中的属性，注意，其中包含着object中的getClass，被封装到了BeanInfo中
        //BeanInfo bi = Introspector.getBeanInfo(People.class);
        
        //获取自己的所有属性
        BeanInfo bi = Introspector.getBeanInfo(People.class,Object.class);
        //得到类中所有的属性描述器
        PropertyDescriptor[] pdf = bi.getPropertyDescriptors();
        System.out.println(pdf.length);
        for(PropertyDescriptor p:pdf)
        {
            System.out.println(p.getName());
            //System.out.println(p.getDisplayName());
        }
    }
    
    public void test2() throws Exception
    {
        //操作Bean指定的属性
        People p = new People();
        PropertyDescriptor pd = new PropertyDescriptor("name", People.class);
        Method m = pd.getReadMethod();//得到get方法
        String s = (String)m.invoke(p, null);
        System.out.println(s);
        //改变name属性的值
        Method m1 =pd.getWriteMethod();//得到set方法
        m1.invoke(p, "美国");
        System.out.println(p.getName());
    }
    public void test3() throws Exception 
    {
        People p = new People();
        PropertyDescriptor pd = new PropertyDescriptor("name",People.class);
        Method m1 = pd.getWriteMethod();
        Method m2 =pd.getReadMethod();
        m1.invoke(p,"张三");
        System.out.println(m2.invoke(p,null));
        //获取当前属性的类型
        Class clazz = pd.getPropertyType();
        System.out.println(clazz.getName());
    }
}
