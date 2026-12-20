package cn.test025.t_objects;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class Test006Properties {
    public static void main(String[] args) throws Exception {
        test1();
    }

    private static void test1() throws Exception {
        Properties p = new Properties();
        InputStream is = new FileInputStream("config.properties");
        p.load(is);
        String s = p.getProperty("url");
        String s1 = p.getProperty("key");
        String s2 = p.getProperty("key1");
        String s3 = p.getProperty("userid");
        String s4 = p.getProperty("pw");
        System.out.println("url=" + s);
        System.out.println("key=" + s1);
        System.out.println("key1=" + s2);
        System.out.println("userid=" + s3);
        System.out.println("pw=" + s4);

    }
}
