package cn.test029.t_junit;

import org.junit.Assert;

import junit.framework.TestCase;

public class T002ArrayTest extends TestCase {
    T002Array arr = null;

    public void testGetLarget() {
        int result = 0;
        int[] array = { 1, 2, 3, 4, 5, -9 };
        try {
            result = arr.getLarget(array);
        } catch (Exception e) {
            Assert.fail("测试失败");
        }
        Assert.assertEquals(5, result);
    }

    public void testGetLargetByNull() {
        Throwable tx = null;
        int[] array = null;
        try {
            arr.getLarget(array);
            Assert.fail("测试失败");
        } catch (Exception ex) {
            tx = ex;
        }
        Assert.assertNotNull(tx);
        Assert.assertEquals(Exception.class, tx.getClass());
        Assert.assertEquals("数组不能为空", tx.getMessage());
    }

    public void testGetLargetIsZero() {
        Throwable tx = null;
        int[] array = {};
        try {
            arr.getLarget(array);
            Assert.fail("测试失败");
        } catch (Exception ex) {
            tx = ex;
        }
        Assert.assertNotNull(tx);
        Assert.assertEquals(Exception.class, tx.getClass());
        Assert.assertEquals("数组不能为空", tx.getMessage());
    }

    public void setUp() throws Exception {
        arr = new T002Array();
    }

    public void tearDown() throws Exception {
        System.out.println("T002ArrayTest测试结束");
    }
}
