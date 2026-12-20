package cn.test004.t_generic.t002;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Hello<T> {
}

public class Test002 {
    public static void main(String[] args) {
        method1();
        method2();
        method3();
    }

//  public<String> void print(List<String> list)
//  {
//      
//  }
//  public<Integer> void print(List<Integer> list)
//  {
//      
//  }
    public <T> void print(T s) {
    }

    public static void method1() {
        List<String> list = new ArrayList<String>();
        list.add("ABC");
        list.add("123");
        list.add("XYZ");
        for (String s : list) {
            System.out.println(s);
        }
    }

    public static void method2() {
        Map<Integer, String> map = new HashMap<Integer, String>();
        map.put(1, "杰克");
        map.put(2, "露丝");
        map.put(3, "汤姆");
        // 增强for循环是迭代器的简化写法
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            Integer key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + ":" + value);
        }
        // Map集合中步骤最多的遍历。但却是最核心的
        Set<Map.Entry<Integer, String>> set = map.entrySet();
        Iterator<Map.Entry<Integer, String>> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();
            Integer key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + "::" + value);
        }
    }

    public static void method3() {
        Map<Integer, String> map = new HashMap<Integer, String>();
        map.put(1, "杰克");
        map.put(2, "露丝");
        map.put(3, "汤姆");
        Set<Integer> key = map.keySet();
        for (Integer keys : map.keySet()) {
            String value = map.get(keys);
            System.out.println(keys + ":::" + value);
        }

    }

}
