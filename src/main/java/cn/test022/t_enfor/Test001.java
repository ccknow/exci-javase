package cn.test022.t_enfor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Test001 {
    public static void main(String[] args) {
        method6();
    }

    // 遍历一维数组：
    public static void method1() {
        int[] arr = { 1, 2, 3, 4, 5 };
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        // 增强for循环 int 代表数据类型，i代表具体的数据，arr是数组引用
        for (int i : arr) {
            System.out.print(i);
        }
    }

    public static void method2() { // 遍历二维数组
        int[][] arr2 = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        // 普通for
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.println(arr2[i][j]);
            }
        }
        // 增强for循环
        for (int[] an : arr2) {
            for (int at : an) {
                System.out.print(at);
            }
        }
    }

    public static void method3() { // 变量字符串数组
        String[] array = { "abc", "123", "xyz" };
        for (int i = 0; i < array.length; i++)// 普通for
        {
            System.out.println(array[i]);
        }
        for (String s : array)// 增强for
        {
            System.out.println("字符串forEach" + s);
        }
    }

    public static void method4() { // List集合中的
        List list = new ArrayList();
        list.add("ABC");
        list.add("123");
        list.add("XYZ");
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            System.out.println(obj);
        }
        for (Object o : list) {
            System.out.println("List集合forEach" + o);
        }
    }

    // Map集合中的
    public static void method5() {
        Map map = new HashMap();
        map.put("007", "邦德");
        map.put("008", "发哥");
        map.put("009", "周星驰");

        // entrySet 形式遍历 可以获得键值对
        Set entrySet = map.entrySet();
        Iterator it1 = entrySet.iterator();
        System.out.println("entrySet普通迭代器遍历");
        while (it1.hasNext()) {
            Map.Entry entry = (Entry) it1.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            System.out.println(key + "::" + value);
        }
        System.out.println("entrySet增强for循环遍历");
        for (Object o : map.entrySet()) {
            Map.Entry entry = (Entry) o;
            Object key = entry.getKey();
            Object value = entry.getValue();
            System.out.println(key + "::" + value);
        }

        // keySet 形式遍历 只能得到key，value需要通过Map去获得
        Set keySet = map.keySet();
        Iterator it2 = keySet.iterator();
        System.out.println("keySet普通迭代器遍历");
        while (it2.hasNext()) {
            Object key = it2.next();
            Object value = map.get(key);
            System.out.println(key + ":::" + value);
        }
        System.out.println("keySet增强for循环遍历");
        for (Object key : map.keySet()) {
            Object value = map.get(key);
            System.out.println(key + ":::" + value);
        }
    }

    public static void method6() {
        diGui(10);
    }

    private static void diGui(int day) {
        while (day >= 0) {
            day = day-1;
            System.out.println(day);
            diGui(day);
        }

    }
}
