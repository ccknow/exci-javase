package cn.test012.t_string;

import java.util.Arrays;

/*
 * String 类提供了多个方法对字符串进行操作
 * 常见操作：
 * 1、获取。字符串中的长度：int length（）;
 * 2、根据位置获取某个字符 char(int index);
 * 3、根据字符获取在字符串中的位置
 *  int indexOf(int ch);返回ch在字符中第一次出现的位置
 *  这个位置，不是数组的下标，从1开始。如果没有找到返回-1
 *  int indexOf(int ch,int fromIndex);
 *  从fromIndex开始，返回ch第一次出现的位置。如果没有，返回-1
 *  int indexOf(String str);返回str的位置
 */
public class Test004 {

    public static void main(String[] args) {
        t2();
    }

    public static void t1() {
        // System.out.println(s.charAt(3));
        // charAt(int i)返回下标为i位置的字符
        // 数组的length是属性，没有（）
        // 字符串的length(）是方法，有（）
        // System.out.println(s.codePointAt(4));
        // System.out.println(s.codePointBefore(4));
        // 返回字符的Unicode节点；
        // System.out.println(s.compareTo(s1));
        // System.out.println(s.codePointCount(0,3));
        // System.out.println(s.compareToIgnoreCase(s1));
        // 和compare 一样，只是不比较大小写
        // System.out.println(s.concat(s1));
        // 将s1连接到s的后面，生成一个新的字符串
        // System.out.println(s.contains("Aa"));
        // System.out.println(s.indexOf(97));
        // 根据字符获取在字符串中的位置。从数组的下标0开始。
        // 如果没有找到返回-1
        // System.out.println(s1.indexOf(65,5));
        // 从fromIndex开始，返回ch第一次出现的位置。如果没有该字符，返回-1
        // System.out.println(s1.indexOf("h"));
        method_get();
    }

    public static void t2() {
        String s = "boo:and:foo";
        String[] st = s.split(":");
        System.out.println(Arrays.toString(st));
    }

    public static void method_get() {
        String s = "iubAaejhfunmgii";
        String s1 = "iubAAejhfunAmgii";
        sop(s.charAt(3));
        sop(s.length());
        sop(s.codePointAt(4));
        sop(s.codePointBefore(4));
        sop(s.compareTo(s1));
        sop(s.codePointCount(0, 5));
        sop(s.compareToIgnoreCase(s1));
        sop(s.concat(s1));
        sop(s.contains("Aa"));
        sop(s.indexOf(97));
        /*
         * sop(s.indexOf(65)); sop(s.indexOf(65)); sop(s.indexOf(65));
         * sop(s.indexOf(65));
         */

    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }
}
