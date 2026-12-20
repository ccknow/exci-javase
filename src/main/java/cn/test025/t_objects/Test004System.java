package cn.test025.t_objects;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/*
 * System:类中的方法和属性都是静态的
 * out：标准输出，默认是控制台
 * in:标准输入，默认是键盘
 * 描述系统一些信息
 * 获取系统属性信息： Properties  getProperties();
 */
public class Test004System {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        Properties prop = System.getProperties();
        // 因为Properties是Hashtable的子类，也就是Map集合的一个子类对象
        // 那么可以通过map方法取出该集合的元素
        // 该集合存储的都是字符串，没有泛型定义
        for (Object obj : prop.keySet()) {
            String value = (String) prop.get(obj);
            System.out.println(obj + "::" + value);
        }
    }

    // 得到系统属性
    public static void test1() {
        // long time =System.currentTimeMillis();
        Properties prop = System.getProperties();
        Set<String> set = prop.stringPropertyNames();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            String key = it.next();
            String value = prop.getProperty(key);
            System.out.println(key + "=" + value);
        }
    }

    // 复制数组
    public static void test2() {
        int[] i1 = new int[] { 1, 3, 52, 9, 5, 8, 19 };
        int[] i2 = new int[i1.length];
        System.out.println(Arrays.toString(i2));
        System.arraycopy(i1, 0, i2, 0, i1.length);
        System.out.println(Arrays.toString(i2));
    }

    // 获取环境变量的值
    public static void test3() {
        Map<String, String> map = System.getenv();
        Set<String> s = map.keySet();
        Iterator<String> it = s.iterator();
        while (it.hasNext()) {
            String str = it.next();
            System.out.println(str + "=" + map.get(str));
        }
    }

    // 获取环境变量的值
    public static void test4() throws Exception {
        Map<String, String> map = System.getenv();
        Set<Map.Entry<String, String>> set = map.entrySet();
        Iterator<Map.Entry<String, String>> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> me = it.next();
            String key = me.getKey();
            String value = me.getValue();

            OutputStream os = new FileOutputStream("temp/环境变量.txt");
            PrintStream ps = new PrintStream(os, true);
            System.setOut(ps);
            ps.println(key + "=" + value);
            ps.flush();

        }
    }

    // 返回最准确的可用系统计时器的当前值，以毫微秒为单位。
    public static void test5() {
        long x = System.currentTimeMillis();
        // 返回最准确的可用系统计时器的当前值，以毫微秒为单位。
        long y = System.nanoTime();
        long z = 5688312674173L;
        System.out.println(x);
        System.out.println(y - z);
    }

    public static void test6() {
        System.exit(0);
        long x = System.currentTimeMillis();
        test1();
        test2();
        long y = System.currentTimeMillis();
        System.out.println(y - x + "毫秒");
        System.gc();
    }

}
