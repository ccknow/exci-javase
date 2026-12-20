package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.Iterator;

/*
 * 需求：将自定义对象作为元素存到ArrayList集合中，并去除重复元素
 * 规则：相同姓名相同年龄为同一个人
 * 思路：
 * 创建一个人对象。
 * 定义容器，将对象存入容器
 * 取出
 * 
 */
public class Test004 {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        ArrayList arr = new ArrayList();
        arr.add(new Person004("张三", 3));
        arr.add(new Person004("李四", 4));
        arr.add(new Person004("王五", 5));
        arr.add(new Person004("陈六", 9));
        arr.add(new Person004("王五", 5));
        arr.add(new Person004("王五", 5));
        arr.add(new Person004("陈六", 9));

        System.out.println(arr);
        for (Iterator it = arr.iterator(); it.hasNext();) {
            Person004 p = (Person004) it.next();
            sop(p.getname() + "^^^" + p.getage());
        }

    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }
}

class Person004 {
    private String name;
    private int age;

    Person004(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getname() {
        return name;
    }

    public int getage() {
        return age;
    }
}