package cn.test003.t_introspector.beanUtil;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.Converter;
import org.apache.commons.beanutils.locale.converters.DateLocaleConverter;

class Demo
{
    public void test1() throws Exception
    {
        People p = new People();
//        调用getName方法
        //String string = BeanUtils.getProperty(p,"name");
        //System.out.println(string);
        BeanUtils.setProperty(p,"name", "张三");
        //BeanUtils 仅限于基本类型的相互转换
        BeanUtils.setProperty(p,"age","200");
        String string = BeanUtils.getProperty(p, "age");
        System.out.println(string);
    }
    
    //非基本类型不支持
    //用户输入的都是String 看到的结果也都是String
    //String<----->其他类型的相互转换
    public void test2() throws Exception
    {
        People p = new People();
        String str = BeanUtils.getProperty(p, "birthday");
        System.out.println(str);
        ConvertUtils.register(new Converter(){
            //这个方法是将 arg类型转换成type类型
            /*
                if(type.equals(Date.class)){
                    //字符串转换成Date类型
                }else{
                    //Date转换为字符串
                }
                
             */
            public Object convert(Class type, Object arg) {
                DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                if(arg instanceof String)
                {
                    String s =(String)arg;
                    try {
                        Date d =df.parse(s);
                        return d;
                    } catch (ParseException e) {
                        throw new RuntimeException(e);
                    }
                }
                else {
                    Date d =(Date)arg;
                    return df.format(d);
                }
            }
        },Date.class);
        BeanUtils.setProperty(p, "birthday", "1990-01-01");
        System.out.println(p.getBirthday());
    }
    
    public void test3() throws Exception
    {
        People p = new People();
        ConvertUtils.register(new DateLocaleConverter(), Date.class);
        BeanUtils.setProperty(p,"birthday","2000-01-01");
        System.out.println(p.getBirthday());
    }
    
    public void test4() throws Exception
    {    //利用beanUtil封装属性
        //BeanUtils将Map属性自动放到Bean中
        //Map的key必须要与Bean的属性一致。
        Map<String,String> map = new HashMap<String,String>();
        map.put("name", "牛魔王");
        map.put("age", "34");
        map.put("birthday", "1979-01-05");
        People p = new People();
        System.out.println("封装数据前"+p);
        ConvertUtils.register(new DateLocaleConverter(), Date.class);
        BeanUtils.populate(p, map);
        System.out.println("封装数据后"+p);
    
    }
}



public class Test2 
{
    public static void main(String args[])throws Exception
    {
        Demo d = new Demo();
        //d.test1();
        //d.test2();
        //d.test3();
        d.test4();
    }

}
