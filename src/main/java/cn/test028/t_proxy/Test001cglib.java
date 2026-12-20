package cn.test028.t_proxy;

import cn.test028.t_proxy.cglib.CGLibProxy;
import cn.test028.t_proxy.cglib.Person028cglib;

public class Test001cglib {
    public static void main(String args[]) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        CGLibProxy cg = new CGLibProxy();
        Person028cglib p = (Person028cglib) cg.newInstance(Person028cglib.class.newInstance());
        System.out.println(p.toString());
    }
}
