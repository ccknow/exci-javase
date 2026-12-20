package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/*
 * Collection
 *   |--List :元素是有序的，元素可以重复。因为集合有索引
 *   |--Set :元素是无序的，元素不可以重复
 *  List 特有方法：凡是可以操作角标 的都是List体系的特有方法
 *  增
 *  add(index,ele)
 *  addAll(index,Collection)
 *  
 *  删
 *  remove（index）；按角标删
 *  
 *  改：
 *  set(index,ele)
 *  
 *  查
 *  get(index)
 *  subList(from,to)
 *  listInterator
 *  
  
 *  
 */
public class Test005 {
    public static void main(String[] args) {
        t3();
    }

    public static void t1() {
        // 演示列表迭代器
        ArrayList a1 = new ArrayList();

        // 添加元素：
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");
        a1.add("java5");
        sop(a1);

        /*
         * 在迭代过程中，准备添加或删除元素 for(Iterator it = a1.iterator(); it.hasNext();) { Object obj
         * = it.next(); if(obj.equals("java2")) it.remove(); sop("obj="+obj);
         * //集合中元素的引用去掉了，可是obj仍然指向java2 /*java.util.ConcurrentModificationException
         * 并发修改异常 ，要么用迭代器，要么用集合 List集合特有的迭代器，ListIterators 是Iterator的子接口
         * 在迭代时，不可以通过集合对象的方法操作集合的元素，会发生修改异常。
         * 
         * 在迭代时，只能用迭代器的方法操作元素，可是Iterator方法是有限的。 如果对方法进行修改，删除，添加，就需要使用其子接口。ListIterator
         * 该接口，只能通过List集合的ListIterator()方法获取 只有ListIterator有这个功能
         * 
         * }
         */
        ListIterator li = a1.listIterator();
        for (; li.hasNext();) {
            Object obj = li.next();
            if (obj.equals("java5"))
                li.set("java009");

        }
        sop(a1);
        sop(li.hasNext());
        sop(li.hasPrevious());

        for (; li.hasPrevious();) {
            sop(li.previous());
        }
        sop(a1);

    }

    public static void t2() {
        ArrayList a1 = new ArrayList();
        // 添加元素：
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");
        a1.add("java5");
        a1.add("javaf");
        a1.add("javad");
        a1.add("javas");
        a1.add("java3");

        // a1.sop("原集合是： "+a1);
        // 在指定位置添加元素：
        a1.add(2, "wocao");
        // sop(a1);
        // a1.remove(0);//按位置删除。删除0角标的元素
        // 修改元素
        // a1.set(3, "okokok");
        sop(a1);
        // 通过角标获取元素
        sop(a1.get(1));
        sop(a1.subList(2, 4));
        // 获取全部元素
        for (int i = 0; i < a1.size(); i++) {
            sop("a1(" + i + ")==" + a1.get(i));
        }
        /*
         * Iterator it = a1.iterator(); while(it.hasNext()) { sop("next:"+it.next()); }
         * 
         * 
         * for(Iterator it =a1.iterator();it.hasNext();) { sop(it.next()); }
         */
        // 通过indexOf（）方法的下标获取对象的位置,如果没有返回0
        sop(a1.indexOf("java5"));
        sop(a1.lastIndexOf("java3"));
        List sub = a1.subList(0, 5);
        // 返回一个List类型的新结构，从0开始，到5结束。包含头，不包含尾巴
        sop(a1.subList(0, 4));
    }

    public static void t3() {
        // 创建一个集合容器，使用Collcetion接口的子类ArrayList
        ArrayList a = new ArrayList();
        a.add("China"); // 添加元素 add(任意类型对象)
        
        // add() 中可以存储任意类型的对象 add(Object)
        // 参数类型是Object 以便于接收任意对象，容器中促存放的是对象的引用--或者地址。并不是实体
        a.add("American");
        a.add("UK");
        a.add("Japan");
        a.size();// 获取长度 size();
        sop(a);
    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }
}
