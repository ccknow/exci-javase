package cn.jdk8.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import cn.utils.JacksonUtil;

/**
 * Stream有几个特性： 1. stream不存储数据，而是按照特定的规则对数据进行计算，一般会输出结果。 2.
 * stream不会改变数据源，通常情况下会产生一个新的集合或一个值。 3. stream具有延迟执行特性，只有调用终端操作时，中间操作才会执行。
 * Stream可以通过集合数组创建。 所有的流对象只能使用一次
 */

public class T002Demo {
    public static void main(String[] args) {
        t14();
    }
    
    // 按性别进行分组
	public static void t14() {
	    // 获取所有学生的姓名，并形成一个新的集合
	    ArrayList<T002DemoStudent> students = new ArrayList<>();
	    students.add(new T002DemoStudent(1,19,"张三","M",true));
	    students.add(new T002DemoStudent(2,18,"李四","M",false));
	    students.add(new T002DemoStudent(3,21,"王五","F",true));
	    students.add(new T002DemoStudent(4,20,"赵六","F",false));
	    Map<String, List<T002DemoStudent>> tssMap = students.stream().collect(Collectors.groupingBy(T002DemoStudent::getSex));
	    Set<Entry<String, List<T002DemoStudent>>> set = tssMap.entrySet();
	    for(Entry<String, List<T002DemoStudent>> en : set) {
	    	System.out.println(en.getKey());
	    	System.out.println(JacksonUtil.toJsonString(en.getValue()));
	    }
	    
	    List<String> collect = students.stream().map(T002DemoStudent::getSex).collect(Collectors.toList());
	    collect.forEach(s -> System.out.print(s + " "));
	}
    
    /**
        map()。它接收一个函数作为方法参数，这个函数会被应用到集合中每一个 元素上，
                    并终将其映射为一个新的元素。 案例：获取所有学生的姓名，并形成一个新的集合
     */
    public static void t13() {
        // 获取所有学生的姓名，并形成一个新的集合
        ArrayList<T002DemoStudent> students = new ArrayList<>();
        students.add(new T002DemoStudent(1,19,"张三","M",true));
        students.add(new T002DemoStudent(2,18,"李四","M",false));
        students.add(new T002DemoStudent(3,21,"王五","F",true));
        students.add(new T002DemoStudent(4,20,"赵六","F",false));
        List<String> collect = students.stream().map(T002DemoStudent::getSex).collect(Collectors.toList());
        collect.forEach(s -> System.out.print(s + " "));
    }
    
    /**
     * 统计reduce
     */
    public static void t12() {
        List<Integer> list = createList1();
        Stream<Integer> si1 = list.stream();
        Stream<Integer> si2 = list.stream();
        
        // 统计总个数
        Long total = si1.count();
        int sum = si2.mapToInt(x->x).sum();
        System.out.println(total);
        System.out.println(sum);
    }

    /**
     * 最值max,min
     */
    public static void t11() {
        List<Integer> list = createList1();
        Stream<Integer> si1 = list.stream();
        Stream<Integer> si2 = list.stream();
        Integer result1 = si1.max(Comparator.naturalOrder()).get();
        Integer result2 = si2.min(Comparator.naturalOrder()).get();
        System.out.println(result1);
        System.out.println(result2);
    }

    /**
     * 排序sorted
     */
    public static void t10() {
        List<Integer> list = createList1();
        Stream<Integer> si = list.stream();
        List<Integer> result1 = si.sorted().collect(Collectors.toList());

        // 遍历stream1
        System.out.println(list);
        result1.forEach((name) -> System.out.print(name + "    "));

        Stream<Integer> si2 = list.stream();
        List<Integer> result2 = si2.sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println();
        System.out.println(result2);
    }
    
    public static void t92() {
        // 从集合第三个开始截取5个数据
        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 4, 5, 5, 6, 7, 8, 2, 2, 2, 2);
        List<Integer> collect = integers.stream().limit(5).skip(2).collect(Collectors.toList());
        collect.forEach(integer -> System.out.print(integer+" "));
    }
    
    public static void t91() {
        // 从集合第三个开始截取5个数据
        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 4, 5, 5, 6, 7, 8, 2, 2, 2, 2);
        List<Integer> collect = integers.stream().skip(3).limit(5).collect(Collectors.toList());
        collect.forEach(integer -> System.out.print(integer+" "));
    }

    /**
     * skip跳过 skip方法：用于跳过元素 skip(long n) 如果流的当前长度大于n，则跳过前n个，否则将会得到一个长度为0的空流
     */
    public static void t9() {
        List<Integer> list = createList1();
        Stream<Integer> si = list.stream();
        List<Integer> result = si.skip(5).collect(Collectors.toList());

        // 遍历stream1
        System.out.println(list);
        result.forEach((name) -> System.out.print(name + "    "));
    }

    /**
     * limit截取 limit:用于截取流中的元素 limit可以对流进行截取，只取用前n个 limit（long maxSize）;
     * 参数是一个long型，如果集合当前长度大于参数则进行截取前n个，否则返回整个list limit是一个延迟方法，可以继续使用Stream流方法
     */
    public static void t8() {
        List<Integer> list = createList1();
        Stream<Integer> si = list.stream();
        List<Integer> result = si.limit(10L).collect(Collectors.toList());

        // 遍历stream1
        result.forEach((name) -> System.out.print(name + "    "));
    }

    /**
     * filter：用于对Stream流中的数据进行过滤 filter(Predicate<? super T>predicate)
     * filter方法的参数Predicate是一个函数式接口，可以使用lambda表达式 Predicate中的抽象方法 boolean test（T t）
     */
    public static void t7() {
        List<Integer> list = createList1();
        Stream<Integer> si = list.stream();
        List<Integer> result = si.filter((Integer temp) -> {
            return temp > 10;
        }).collect(Collectors.toList());

        // 遍历stream1
        result.forEach((name) -> System.out.println(name));
    }

    public static void t6() {
        // Stream.of如果是list则stream泛型里面是list类型
        // 如果是数组，则stream泛型里面是元素类型。所以stream.of不常用，除非是数组
        List<Integer> list = createList1();
        Stream<List<Integer>> stream = Stream.of(list);

        // 使用Stream流的方法forEach对stream流中的数据遍历
//        stream.forEach((String name)->{
//            System.out.println(name);
//        });

        stream.forEach((List<Integer> intListList) -> {
            System.out.println(intListList + "   ");
        });

    }

    public static void t5() {
        Stream<Integer> stream1 = Stream.of(23, 53, 39, 21, 10, 1, 8);
        // stream1.forEach(num-> num = num+1);

        Stream<Integer> stream2 = Stream.of(23, 53, 39, 21, 10, 1, 8);
        // List<Integer> result = stream1.forEach(num-> num =
        // num+1).collect(Collectors.toList());
        // System.out.println(result);

        List<Integer> result = stream1.map(x -> (x + "A").hashCode()).collect(Collectors.toList());
        System.out.println(result);
    }

    // map可以把对流中的元素进行计算或转换。
    // map：接收一个函数作为参数，该函数会被应用到每个元素上，并将其映射成一个新的元素。
    // flatMap：接收一个函数作为参数，将流中的每个值都换成另一个流，然后把所有流连接成一个流。
    public static void t4() {
        Stream<Integer> stream1 = Stream.of(23, 53, 39, 21, 10, 1, 8);
        // stream1.forEach(num-> num = num+1);

        Stream<Integer> stream2 = Stream.of(23, 53, 39, 21, 10, 1, 8);
        // List<Integer> result = stream1.forEach(num-> num =
        // num+1).collect(Collectors.toList());
        // System.out.println(result);

        List<Integer> result = stream1.map(x -> (x + "A").hashCode()).collect(Collectors.toList());
        System.out.println(result);
    }

    // filter可以对流中的元素进行条件过滤，符合过滤条件的才能继续留在流中。
    // forEach:该方法接收一个Consumer接口函数，将每一个流元素交给该函数处理
    // forEach方法：用来遍历流中的数据,是一个终结方法，遍历之后就不能继续调用Stream流中的其他方法
    public static void t3() {
        Stream<Integer> stream1 = Stream.of(23, 53, 39, 21, 10, 1, 8);
        stream1.filter(num -> num > 21).forEach(num -> System.out.println(num));

        // list.forEach(str-> System.out.println(str));
        // 最终简写
        Stream<Integer> stream2 = Stream.of(23, 53, 39, 21, 10, 1, 8);
        stream2.forEach(System.out::println);

    }

    public static void t2() {
        List<String> list = Arrays.asList("a", "b", "c", "d", "e", "f", "g");

        // 创建一个顺序流
        Stream<String> stream = list.stream();
        System.out.println(stream);
        System.out.println(stream.collect(Collectors.toList()));

        // 创建一个并行流
        Stream<String> parallelStream = list.parallelStream();
        System.out.println(parallelStream);

        stream.forEach((String str) -> {
            System.out.print(str);
        });

        System.out.println();
        parallelStream.forEach(str -> {
            System.out.print(str);
        });
    }

    public static void t1() {
        // 双列集合流
        Map<String, Integer> map = new HashMap<>();
        Stream<Map.Entry<String, Integer>> stream1 = map.entrySet().stream();
        System.out.println(stream1);

        // 单列集合流
        ArrayList<Integer> list = new ArrayList<>();
        Stream<Integer> stream2 = list.stream();
        System.out.println(stream2);

        // 基本数据类型数组流
        int[] arr = { 1, 2, 3, 4, 5, 6, 6, 7, 8, 21 };
        IntStream stream3 = Arrays.stream(arr);
        Stream<int[]> stream31 = Stream.of(arr);
        System.out.println(stream3);
        System.out.println(stream31);

        // 包装类数组流
        Integer[] arr2 = { 1, 2, 3, 4, 5, 5 };
        Stream<Integer> stream4 = Arrays.stream(arr2);
        System.out.println(stream4);

        Integer[] arr3 = { 1, 2, 3, 4, 5, 5 };
        Stream<Integer> stream41 = Stream.of(arr3);
        System.out.println(stream41);
        System.out.println(stream41);

        // 数据生成流
        Stream<String> stream5 = Stream.of("123", "qdqweq", "1241rfq234r");
        System.out.println(stream5);
    }

    private static List<Integer> createList1() {
        List<Integer> list = Arrays.asList(23, 6, 1, 9, 0, 11, 1, 2, 3, 4, 5);
        return list;
    }

    private static List<List<Integer>> createList2() {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(10, 20, 30, 40, 50);
        List<Integer> list3 = Arrays.asList(100, 200, 300, 400, 500);
        list.add(list1);
        list.add(list2);
        list.add(list3);
        return list;
    }

}
