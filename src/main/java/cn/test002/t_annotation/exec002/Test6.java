package cn.test002.t_annotation.exec002;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ResourceBundle;

//模拟取钱
public class Test6 
{
    private float amount;
    public Test6()
    {
        
    }
    
    public Test6(float amount)
    {
        this.amount=amount;
    }
    //取钱
    public void getMoney1(float money)
    {
        if(money>amount)
            throw new RuntimeException("余额不足");
        if(money>3000)
            throw new RuntimeException("每次取钱不能超过2000元");
        System.out.println("你取得钱是："+money);
        
        System.out.println("账户余额是："+(amount-money));
    }
    
    //实际业务中，不能把这种数额写到程序中，应该写到配置文件或注解中
    public void getMoney2(int money)
    {
        ResourceBundle rb = ResourceBundle.getBundle("cn.itcast.exec2.money");
        int limit = Integer.parseInt(rb.getString("limit"));
        if(money>amount)
            throw new RuntimeException("余额不足");
        if(money>limit)
            throw new RuntimeException("每次取钱不能超过"+limit+"元");
        System.out.println("你取得钱是："+money);
        System.out.println("账户余额是："+(amount-money));
        
    }
    
    @MyMoney(limit=3000)
    @SuppressWarnings("all")
    public void getMoney3(float money) throws Exception
    {
        //得到字节码
        Class clazz = Test6.class;
        //得到指定方法
        Method m = clazz.getMethod("getMoney3",float.class);
        //判断有没有MyMoney的方法
        MyMoney my = m.getAnnotation(MyMoney.class);
        int limit =Integer.MAX_VALUE;
        if(my!=null)
        {
            limit = my.limit();
        }
        if(money>amount)
            throw new RuntimeException("余额不足");
        if(money>limit)
            throw new RuntimeException("每次取钱不能超过"+limit+"元");
        System.out.println("你取得钱是："+money);
        System.out.println("账户余额是："+(amount-money));
    }
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyMoney
{
    int limit() default 2000;
}
