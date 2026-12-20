package cn.test002.t_annotation.exec001;
//模拟单元测试，遇到@MyTest的注解就执行
public class Test5 
{
    @MyTest(time=10)
    public void test1()
    {
        for(int i=0;i<100000000;i++)
        {
            
        }
            System.out.println("test1 执行了");
    }
    
    //@MyTest(time=1)
    public void test2()
    {
        System.out.println("test2  执行了");
    }
}
