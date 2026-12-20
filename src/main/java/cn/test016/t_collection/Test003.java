package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Test003 {

    public static void main(String[] args) {
        t2();
    }

    public static void t1() {
        // 设置一个ArrayList容器
        ArrayList<Integer> arrList = new ArrayList<Integer>();

        // 将20-50之间的整数存入容器
        for (int i = 20; i <= 50; i++) {
            arrList.add(i);
        }

        // 删除容器中的偶数
        for (int i = 0; i < arrList.size() - 1; i++) {
            if (arrList.get(i) % 2 == 0) {
                arrList.remove(i);
            }
        }
        // 迭代器输出容器中的所有元素
        for (ListIterator li = arrList.listIterator(); li.hasNext();) {
            System.out.println(li.next());
        }
    }

    public static void t2() {
        ArrayList rr = new ArrayList();
        rr.add("java01");
        rr.add("java01");
        rr.add("java02");
        rr.add("java02");
        rr.add("java01");
        rr.add("java03");
        rr.add("java03");
        sop(rr);
        rr = singleElement(rr);
        sop(rr);
    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }

    public static ArrayList singleElement(ArrayList a) {
        ArrayList arr = new ArrayList();
        Iterator it = a.iterator();
        for (; it.hasNext();) {
            Object obj = it.next();

            if (!arr.contains(obj)) {
                arr.add(obj);
            }
        }
        return arr;
    }
}
