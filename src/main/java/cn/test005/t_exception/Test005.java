package cn.test005.t_exception;
/*
 * 项目中会有特殊问题，
 * 这些额外那天没有被java描述，封装
 * 所以这些问题可以按照java封装的思想，将特有问题进行自定义异常封装
 */
class FuShuException extends Exception
{
    
}
/*建立自定义异常类的目的，就是为了生成对象
java可以自动抛出，也可以手动抛出
自定义异常只能手动抛出
当在函数内部出现了throw抛出了异常对象，那么就必须给出对应的处理动作
要么在内部try｛｝catch(){}处理，要么在问题函数上声明，让调用者处理
调用者有两种选择，要么要么在内部try｛｝catch(){}处理，要么在主函数上声明，让虚拟机处理
一般情况下，函数内出现异常，函数上需要声明
*/

class Demo5
{
    int div(int a, int b) throws FuShuException
    {
        if(a<0 || b<0)
            throw new FuShuException();//手动通过throws抛出一个自定义异常对象
        return a/b;
    }
}

public class Test005
{
    public static void main(String[] args) 
    {
        Demo5 d = new  Demo5();
        try
        {
        int x = d.div(5,-5);
        System.out.println("x="+x);
        }
        catch(FuShuException e)
        {
            System.out.println(e.toString());
            System.out.println("除数或被除数不可以为0");
        }
        System.out.println("程序结束");
    }
}

/*
 * 此题结果只有异常名称，没有异常信息，因为自定义异常没有自定义信息
 * 如何定义异常信息呢？
 * 可以在异常的构造函数中定义：
 * 详情请见：Exception_demo4
 */
