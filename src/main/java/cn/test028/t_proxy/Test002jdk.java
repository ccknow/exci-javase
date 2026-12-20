package cn.test028.t_proxy;

import cn.test028.t_proxy.jdk.JdkProxy;
import cn.test028.t_proxy.jdk.Person028jdk;
import cn.test028.t_proxy.jdk.PersonInface;

public class Test002jdk {
    public static void main(String args[]) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        JdkProxy jp = new JdkProxy();
        PersonInface ss = (PersonInface) jp.newInstance(Person028jdk.class.newInstance());
        System.out.println(ss);
    }
}
