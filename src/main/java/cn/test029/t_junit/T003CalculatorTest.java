package cn.test029.t_junit;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class T003CalculatorTest {
    private T003Calculator ca;

    @Test
    public void testAdd() {
        int sum = ca.add(2, 4);
        Assert.assertEquals(6, sum);
        System.out.println("add");
    }

    @Test
    public void testSubtract() {
        int sum = ca.subtract(20, 4);
        Assert.assertEquals(16, sum);
        System.out.println("subtract");
    }

    @Test
    public void testMultiply() {
        int sum = ca.multiply(2, 4);
        Assert.assertEquals(8, sum);
        System.out.println("multiply");
    }

    @Test
    public void testDivide() {
        int sum = 0;
        try {
            sum = ca.divide(20, 4);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assert.assertEquals(5, sum);
        System.out.println("divide");
    }

    @Before
    public void init() {
        ca = new T003Calculator();
        System.out.println("before");
    }

    @After
    public void destory() {
        ca = new T003Calculator();
        System.out.println("destory");
    }
}
