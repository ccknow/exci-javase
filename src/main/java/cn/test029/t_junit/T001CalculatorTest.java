//测试类包必须和被测试类的包名一致
package cn.test029.t_junit;

import org.junit.Assert;
import junit.framework.TestCase;

//继承TestCase类，类名后要加Test
public class T001CalculatorTest extends TestCase {
    T001Calculator ca = null;

    // 方法必须是public void testXXX(无参数)
    public void testAdd() {
        /*
         * T001Calculator ca = new T001Calculator(); 每个测试方法都创建类，不符合软件开发的特点
         * 用setUp()和tearDown()来重构, 将Calculator ca = null;设置为全局变量 在setUp()方法里面初始化的时候生成ca
         * = new Calculator();对象
         */
        int result = ca.add(10, 2);
        Assert.assertEquals(12, result);
    }

    public void testSubtract() {
        int result = ca.subtract(10, 2);
        Assert.assertEquals(8, result);
    }

    public void testMultiply() {
        int result = ca.multiply(10, 2);
        Assert.assertEquals(20, result);
    }

    public void testDivide() {
        // 测试方法中不能抛异常，要用try catch
        int result;
        try {
            result = ca.divide(10, 2);
            Assert.assertEquals(5, result);
        } catch (Exception e) {
            e.printStackTrace();
            // 执行这个方法，必定会返回一个测试失败的结果
            Assert.fail();
        }
    }

    public void testDivideByZero() {
        Throwable tx = null;
        try {
            ca.divide(10, 0);
            System.out.println("此测试为了测试除数为0时的情况，如果除数不为0，测试失败");
            Assert.fail("此测试为了测试除数为0时的情况，如果除数不为0，测试失败");
        } catch (Exception ex) {
            tx = ex;
        }
        Assert.assertEquals(Exception.class, tx.getClass());
        Assert.assertEquals("除数不能为0！", tx.getMessage());
    }

    public void setUp() throws Exception {
        ca = new T001Calculator();
    }

    public void tearDown() throws Exception {
        System.out.println("T001CalculatorTest测试结束");
    }
}
