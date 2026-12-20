package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class Test002 {
    //Comparable内部排序    在对象的内部覆盖compareTo方法，实现了排序，1个参数   自然排序  功能单一
    //Comparator外部排序    在对象外面，用其他类继承Comparator接口，实现compare方法2个参数   定制排序   功能强大
    public static void main(String[] args) {
        List<Node> list = new ArrayList<Node>();
        list.add(new Node("yguo", 25));
        list.add(new Node("msdfj", 22));
        list.add(new Node("skf", 20));
        list.add(new Node("sfe", 23));
        System.out.println("===Age排序===");
        Collections.sort(list, new Comparator<Node>() {
            @Override
            public int compare(Node o1, Node o2) {
                return o1.getAge() - o2.getAge();
            }
        });

        for (Iterator<Node> it = list.iterator(); it.hasNext();) {
            System.out.println(it.next());
        }
        System.out.println("===Name排序====");
        Collections.sort(list, new Comparator<Node>() {
            @Override
            public int compare(Node o1, Node o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
        for (Iterator<Node> it = list.iterator(); it.hasNext();) {
            System.out.println(it.next());
        }
        System.out.println("===Age排序===");
        Collections.sort(list);
        for (Iterator<Node> it = list.iterator(); it.hasNext();) {
            System.out.println(it.next());
        }

    }
}

class Node implements Comparable<Node> {
    private String name;
    private int age;
    public Node(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public int compareTo(Node other) {
        if (age > other.getAge())
            return -1;
        if (age < other.getAge())
            return 1;
        return 0;
    }

    public String toString() {
        return "Name " + name + " age " + age;
    }
}
