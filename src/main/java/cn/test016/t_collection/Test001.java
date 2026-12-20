package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.collections.CollectionUtils;

public class Test001 {
    public static void main(String[] ag) {
        t11();
    }


    public static void t11() {
        List<Integer> a = Arrays.asList(new Integer[] {1,2,3,4});
        List<Integer> b = Arrays.asList(new Integer[] {1,2,3,4,5});
        
        // 并集
        Collection<Integer> c1 = CollectionUtils.union(a, b);
        System.out.println("c1   " + c1);
        
        // 交集
        Collection<Integer> c2 = CollectionUtils.intersection(a, b);
        Collection<Integer> c21 = CollectionUtils.intersection(a, b);
        System.out.println("c2   " + c2);
        System.out.println("c21   " + c21);
        
        // 交集的补集
        Collection<Integer> c3 = CollectionUtils.disjunction(a, c2);
        Collection<Integer> c31 = CollectionUtils.disjunction(b, c2);
        System.out.println("c3   " + c3);
        System.out.println("c31   " + c31);
       
        // 集合相减
        Collection<Integer> c4 = CollectionUtils.subtract(a, b);
        System.out.println("c4   " + c4);

    }

    public void t1() {
        ArrayList<String> list1 = new ArrayList<String>();
        LinkedList<String> list2 = new LinkedList<String>();
        Stack<String> list3 = new Stack<String>();

        Vector<String> list = new Vector<String>();
        list.add("111");
        list.add("222");
        list.add("333");
        list.add("444");
        list.add("555");
        list.add("666");
        list.add("777");
        list.add("888");
        list.add("999");

        if (list != null) {
            System.out.println(list.size());
            for (String s : list) {
                System.out.println(s);
            }
        }
    }

    public void t2() {
        Set<String> set = new HashSet<String>();// 可以保存null.无序
        // Set<String> set = new LinkedHashSet<String>();//可以为null有序
        // Set<String> set = new TreeSet<String>();//不可以为null,默认按照字典排序

        // set.add(null);
        set.add("");
        for (int i = 1; i <= 10; i++) {
            String temp = i + "";
            set.add(temp);
        }

        String[] ss = new String[set.size()];
        ss = set.toArray(ss);

        for (String s : set) {
            System.out.println(s);
        }
    }

    public void t3() {
        // Map<String,String> map = new HashMap<String,String>();//无序,键值都能为null
        // Hashtable<String,String> map = new Hashtable<String,String>();//无序，键值都不能为null
        // LinkedHashMap<String,String> map = new
        // LinkedHashMap<String,String>();//有序，键值都可以为null
        TreeMap<String, String> map = new TreeMap<String, String>();// 有序，键不能为null，值可以为null

        // map.put(null,null);
        map.put("111", "aaa");
        map.put("222", "bbb");
        map.put("333", "ccc");
        map.put("444", "ddd");
        map.put("555", "eee");
        map.put("666", "fff");
        for (int i = 1; i < 10; i++) {
            map.put("a" + i, i + "");
        }

        System.out.println(map.size());
        for (Entry<String, String> me : map.entrySet()) {
            System.out.println(me.getKey() + "----" + me.getValue());
        }

        Class s = int.class;
    }

    public void t4() {
        List<String> ss = new LinkedList<String>();
        ss.add("唐僧");
        ss.add("猪八戒");
        ss.add("白龙马");
        ss.add("沙僧");
        ss.add("白龙马");
        ss.add("孙悟空");

        // list从0开始
        for (int i = 3; i < ss.size(); i++) {
            System.out.println(ss.get(i));
        }
    }

}
