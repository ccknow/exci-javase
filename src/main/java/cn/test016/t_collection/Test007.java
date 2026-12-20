package cn.test016.t_collection;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Vector;

/*
 * iterator的局限性
 * 用list特有的迭代器listIterator
 * 
 * Iterator与ListIterator有什么区别？ 1、Iterator是ListIterator的父接口。
 * 2、Iterator是单列集合(Collection)公共取出容器中元素的方式。 Iterator对于List，Set都通用。
 * 而ListIterator是List集合的特有取出元素方式。 3、Iterator中具备的功能只有hashNext(),next()，remove();
 * ListIterator中具备着对被遍历的元素进行增删改查的方法，可以对元素进行逆向遍历。
 * 之所以如此，是因为ListIterator遍历的元素所在的容器都有索引。 listIterator作用:可以对遍历中的元素进行增删改插
 */
public class Test007 {
    public static void main(String[] args) {
        t7();
    }

    public static void t1() {
        ArrayList a1 = new ArrayList();
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        a1.add("java4");
        for (Iterator it = a1.iterator(); it.hasNext();) {
            sop(it.next());
            /*
             * a1.add("java05");ConcurrentModificationException不能对同一种元素进行多种同时操作，
             * 会产生安全隐患。抛出并发修改异常所以在迭代时，要么用迭代器的方式，要么用集合的方式
             * 可是，iterator迭代器共性功能很少，如果想要用更多的功能就得用list特有的迭代器listiterator
             * list特有迭代器listiterator是iterator的子接口 执行method1()的结果是：、 java0 java1 java2 java3
             * java4
             */
        }
    }

    public static void t2() {
        // 用listlierator对list集合进行迭代过程中的操作：
        // 定义集合并添加元素
        ArrayList a1 = new ArrayList();
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        // sop(a1.size()); 4

        // 定义listIterator迭代器
        for (ListIterator li = a1.listIterator(); li.hasNext();) {
            li.add("java");// 迭代添加元素,在下标0开始
            // hasNext()只是判断是否有下一个元素，并不移动下标，如果不执行next，则无限循环
            li.next();// 指向下一个元素---"java"的下一个元素
            // 打印索引，如果迭代到了末尾，返回的是容器大小,相当于a1.size()
            // sop(li.nextIndex());
            li.remove();// 删除元素 ---"java"的下一个元素.即next指向的那个元素
            // 执行method2();的结果是：[java, java, java, java]
        }
        sop(a1);
    }

    public static void t3() {
        // 逆向遍历
        ArrayList a1 = new ArrayList();
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        for (ListIterator li = a1.listIterator(a1.size()); li.hasPrevious();) {
            sop(li.previous());
            li.set("java");// 替换元素，即previous指向的那个元素
            li.previous();
        }
        sop(a1);

    }

    public static void t4() {
        ArrayList a1 = new ArrayList();
        a1.add("java0");
        a1.add("java1");
        a1.add("java2");
        a1.add("java3");
        ListIterator li = a1.listIterator();
        sop(li.previousIndex());// -1
        for (; li.hasNext();) {
            sop(li.next());
        }
        sop(li.nextIndex());// 4
        for (; li.hasPrevious();) {
            sop(li.previous());
        }
    }

    public static void t5() {
        Vector v = new Vector();
        // 增：
        sop(v.add("java0"));// true
        v.add("java1");
        v.add("java2");
        v.add(2, "java3");
        v.add("java4");
        v.add("java5");
        v.add("java6");
        // 删：
        v.remove(1);
        // 改：
        sop(v.set(3, "wolaila"));
        // 查：
        v.get(3);
        for (ListIterator li = v.listIterator(); li.hasNext();) {
            sop(li.next());
        }
        for (int i = 0; i < v.size(); i++) {
            sop(v.get(i));
        }
        for (Enumeration en = v.elements(); en.hasMoreElements();) {
            sop(en.nextElement());
        } // 优先考虑Iterator或者ListIterator迭代器
        sop(v);
    }

    /*
     * LinkedList的特有方法： addFirst() addLast() removeFirst() removeLast()
     */
    /*
     * 增： link.add("java1");将java1添加到link末尾(boolean)
     * link.add(2,"java1");将java1添加到下标为2的位置(void)
     * link.addAll(link2);将link中所有元素加到li1的结尾处(boolean)
     * link1.addAll(2,link2);将link2所有元素添加到link1的下标2的位置上(boolean)
     * link1.addFirst("hello");将hello添加到link1的开头(void)
     * link1.addLast("hello");将hello添加到link1的末尾(void)
     * link1.offer("hello");将hello添加到link1的末尾(boolean)
     * link1.offerFirst("hello");将hello添加到link1的开头(boolean)
     * link1.offerLast("hello");将hello添加到link1的末尾(boolean)
     * 
     * 删： link1.clear();清空link1的所有元素(void) link1.poll();获取并删除第一个元素,如果没有，返回null(E)
     * link1.pollFirst();获取并删除第一个元素,如果没有，返回null(E)
     * link1.pollLast();获取并删除最后一个元素,如果没有，返回null(E)
     * link1.pop();将link1第一个元素弹出来，此时link1减少一个元素
     * link1.push("hello");将hello压栈link1第一个元素，此时link1增加一个元素
     * 
     * 
     * 改： link1.remove();获取并删除头一个元素 link1.remove(2);获取并删除下标为3的元素
     * link1.remove("java");获取并删除第一次出现的java元素 link1.removeFirst();获取并删除第一次出现的java元素
     * link1.removeFirstOccurrence("java");
     * 
     * 查： link1.element();获取link第一个元素(Object) link1.get(3);获取link下标为3的元素(Object)
     * link1.getFirst();获取link1中的第一个元素(Object)
     * link1.getLast();获取link1中的最后一个元素(Object)
     * link1.indexOf("hello");获取集合中hello第一次出现的索引，如果没有返回-1(int)
     * link1.lastIndexOf("hello");获取最后一次出现的索引，如果没有，返回-1(int)
     * link1.peek();获取link1第一个元素,如果为空，返回null(E)
     * link1.peekFirst();获取link1第一个元素,如果为空，返回null(E)
     * link1.peekLast();获取link1最后一个元素,如果为空，返回null(E)
     * 
     * 
     * 判断： link1.contains("java01");判断link1里面是否有java01元素(boolean)
     * 
     * 迭代器： LinkedList link = new LinkedList(); ---------- 返回以逆向顺序在此双端队列的迭代器。
     * Iterator it = link.descendingIterator(); ----------
     * 返回list集合特有的迭代器，可以选择下标。(本例从下标0开始) ListIterator it = link.listIterator(0);
     * 
     * 特有方法：
     */
    public static void t6() {
        LinkedList link1 = new LinkedList();
        link1.addFirst("java01");
        link1.addFirst("java02");
        link1.addFirst("java03");
        link1.addFirst("java04");
        sop(link1);
        LinkedList link2 = new LinkedList();
        link2.addFirst("java05");
        link2.addFirst("java06");
        link2.addFirst("java07");
        link2.addFirst("java08");
        link2.addAll(link1);
        sop(link2);
        sop(link1.indexOf("HELLO"));
        LinkedList link3 = new LinkedList();
        sop(link1.pop());
        sop(link1);
    }

    /*
     * Map特点： 一对一对的存，并且保证键的唯一性 Collection 单列集合 Map双列集合 增： put(K key, V value)
     * putAll(Map<? extends K,? extends V> m) 删： chear()删除全部(void) remove(Object
     * key) 改：
     * 
     * 查： size() get(Object key) values() entrySet() keySet() 判断： containsKey(Object
     * key) containsValue(Object value) isEmpty()
     * 
     * Map集合三小块 Hashtable： 底层是哈希表数据结构，键值不能为null。该集合是同步的1.0版本 效率低 HashMap
     * 底层是哈希表数据结构，键值可以为null。该集合是不同步的1.2版本 效率高 TreeMap
     * 底层是二叉树数据解雇，线程不同步。可以给map集合中的键进行排序 和Set很像，Set底层用的是Map实现
     */
    public static void t7() {
        Map<String , String> map = new HashMap<String , String>();
        map.put("no1", "WO");
        map.put("no2","ai");
        map.put("no3","ni");
        sop(map);
    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }
}
