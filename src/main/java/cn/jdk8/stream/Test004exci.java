package cn.jdk8.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import cn.utils.JacksonUtil;

public class Test004exci {
    public static void main(String[] args) {
        t3();
    }
    
    
    // 有如下7个元素黄药师，冯蘅，郭靖，黄蓉，郭芙，郭襄，郭破虏，将以郭字开头的元素存入新list集合
    public static void t1() {
        String[] nameArr = {"冯蘅", "郭靖", "黄蓉", "郭芙", "郭襄", "郭破虏", "郭槐"};
        Stream<String> stream = Stream.of(nameArr);
        ArrayList<String> as = stream.filter(s->s.startsWith("郭")).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(JacksonUtil.toJsonString(as));
    }
    
    // 有如下7个元素黄药师，冯蘅，郭靖，黄蓉，郭芙，郭襄，郭破虏，将以郭字开头的元素存入新数组
    public static void t2() {
        String[] nameArr = {"冯蘅", "郭靖", "黄蓉", "郭芙", "郭襄", "郭破虏", "郭槐"};
        Stream<String> stream = Stream.of(nameArr);
        String[] newArr = stream.filter(s->s.startsWith("郭")).toArray(String[]::new);
        System.out.println(JacksonUtil.toJsonString(newArr));
    }
    
    // 已知ArrayList集合中有如下元素{陈玄风、梅超风、陆乘风、曲灵风、武眠风、冯默风、罗玉风}
    // 1、取出前2个元素并在控制台打印输出。
    // 2、取出后2个元素并在控制台打印输出。
    public static void t3() {
        List<String> names = new ArrayList<>();
        names.add("陈玄风");
        names.add("梅超风");
        names.add("陆乘风");
        names.add("曲灵风");
        names.add("武眠风");
        names.add("冯默风");
        names.add("罗玉风");
        names.stream().limit(2).forEach(System.out::println);
        names.stream().skip(5).forEach(System.out::println);
    }
    
}
