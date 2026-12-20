package cn.test016.t_collection;

import java.util.HashSet;
import java.util.Iterator;

/*
 * Set: 元素是无序的，（存入和取出的顺序不一定一致，元素不可重复 Set集合的功能和Collection 是一致的 常见的子类： HashSet
 * 底层结构是哈希表 Hash是如何保证元素唯一性的呢： 通过元素的两个方法，HashCode和equals来完成
 * 如果元素的HashCode值相同，才会判断equals是否为true 如果元素的HashCode值不同，不会调用equals
 * 
 * 
 */
public class Test008 {
    public static void sop(Object obj) {
        System.out.println(obj);
    }

    public static void main(String args[]) {
        HashSet hs = new HashSet();
        hs.add(new Person("张三", 30));
        hs.add(new Person("李四", 40));
        hs.add(new Person("王五", 39));
        for (Iterator it = hs.iterator(); it.hasNext();) {
            People p = (People) it.next();
            sop(p.getName() + "^^^" + p.getage());
        }
    }
}

class People {
    private String name;
    private int age;

    People(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getage() {
        return age;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Person)) {
            return false;
        }

        People p = (People) obj;
        System.out.println(this.name + "^^^" + p.name);
        return this.name.equals(p.name) && this.age == age;
    }
}
