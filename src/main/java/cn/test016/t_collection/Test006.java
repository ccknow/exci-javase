package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.Iterator;

/*
 * Collection
 *   |--List:元素是有序的，可以重复，因为有索引
 *        |--ArrayList:底层用的是数组结构
 *           查询修改快，增加删除慢
 *           线程不同步
 *           可变长度数组:
 *           默认情况下，容量为10，如果超过长度，继续添加则
 *           new一个新数组，长度自动延长50%，把原来数组中的
 *        |--LinkedList：链表数据结构
 *           增加删除快，查询慢
 *        |--Vector：
 *           可变长度数组：
 *           默认情况下，容量为10，如果超过长度，继续添加则
 *           new一个新数组，长度自动延长100%，把原来数组中的
 *           元素复制到新数组中，然后把多余的元素添加到数组的尾部
 *           底层数组结构，JDK1.0版本。1.2出现的集合
 *           Vector是线程同步的
 *           增删查询超级慢，被ArrayList替代
 *           多线程可以自己加锁
 *           一般不用Vector，用ArrayList和LinkedList
 *   |--set:元素是无序，不可以重复
 *   凡是带下标的方法都是list的特有方法
 */
public class Test006 {
    // 增 删改查方法
    public static void main(String[] args) {
        t4();
    }

    public static void t4() {
        ArrayList a1 = new ArrayList();
        a1.add(null);
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");
        // 获取迭代器，用于去除元素
        Iterator it = a1.iterator();
        /*
         * 两种迭代写法： while循环看上去直观 for循环节省内存资源
         */
        while (it.hasNext()) {
            sop(it.next());
        }

        for (Iterator i = a1.iterator(); i.hasNext();) {
            sop(i.next());
        }
        sop(it.hasNext());// false
        /*
         * sop(it.next()); 此处抛出异常： NoSuchElementException 记住这个常见异常出现的情景和名称，面试会问
         */
    }

    private static void t1() {
        // 创建一个集合容器，使用Collection接口的子类
        ArrayList<String> a1 = new ArrayList<String>();

        // 添加元素
        // 注意：集合中存放的是内存地址，不是对象实体
        // add方法中参数类型是Object，以便于接受任意类型对象
        a1.add(null);
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");
        a1.add("java5");
        a1.add(3, "wolaila");
        a1.set(4, "OK");
        // 将索引4位置上的元素替换为OK
        // 将元素添加到指定的索引位
        sop(a1);
        // [null, java1, java2, wolaila, java3, java4, java5]
        // 获取元素个数
        sop(a1.size());// 4
        // 打印集合
        sop(a1);// [java2, java3, java4, java5]
        sop(a1.contains(null));// true
        // 判断集合中是否包含元素
        a1.remove("java");// 删除指定的元素，如果元素不存在，不抱错不抛异常
        a1.remove(0);// 删除指定索引的元素
        sop(a1.isEmpty());
        sop(a1.get(0));// 返回指定索引位置的元素
        sop(a1.indexOf("java5"));// 返回指定元素的第一个索引位
        sop(a1.lastIndexOf("java4"));// 返回指定元素的最后一个索引位
        // a1.clear();//清空集合，集合长度为0
        // 按下标删除元素，如果下标错误，抛出IndexOutOfBoundsException异常
        sop(a1);// 打印集合元素
    }

    public static void t2() {
        ArrayList a1 = new ArrayList();
        a1.add(null);
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");

        ArrayList a2 = new ArrayList();
        a2.add(null);
        a2.add("java3");
        a2.add("java4");
        a2.add("java5");
        a2.add("java6");
        a2.add("java7");
        a1.addAll(3, a2);
        // 从a1的索引3开始，将a2添加到a1中
        /*
         * a1.retainAll(a2); 取交集 a1中保留和a2中相同的元素。a2不变 如果a1和a2没有相同元素，a1为null
         */
        a1.removeAll(a2);
        /*
         * a1.retainAll(a2); a1中删除和a2中相同的元素。a2不变
         */
        sop(a1.containsAll(a2));
        // 如果a1中包含a2中所有元素，返回true,否则false
        a1.addAll(a2);
        // 将a2中元素全部添加到a1中
        sop(a1);
        sop(a2);
    }

    public static void t3() {
        // List特有方法（带索引的方法）
        ArrayList a1 = new ArrayList();
        a1.add(null);
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");
        for (int i = 0; i < a1.size(); i++) {
            System.out.println(a1.get(i));
        }

    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }
}
