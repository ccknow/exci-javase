package cn.jdk8.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Stream 流提供了一个 collect() 方法， 收集流中的数据到【集合】或者【数组】中去
 */
public class T003collect {
    public static void main(String[] args) {
        t4();
    }

    // 收集流中的数据到【集合】或者【数组】中去
    public static void t1() {
        // 获取所有学生的姓名，并形成一个新的集合
        List<T003Student> students = new ArrayList<>();
        students.add(new T003Student(1, 19, "张三", "M", true));
        students.add(new T003Student(2, 18, "李四", "M", false));
        students.add(new T003Student(3, 21, "王五", "F", true));
        students.add(new T003Student(4, 20, "赵六", "F", false));
        Stream<T003Student> stream1 = students.stream();
        Stream<T003Student> stream2 = students.stream();
        Stream<T003Student> stream3 = students.stream();
        Stream<T003Student> stream4 = students.stream();

        // 1.收集流中的数据到 list
        List<T003Student> list = stream1.collect(Collectors.toList());
        System.out.println(list);

        // 2.收集数据到set集合中
        Set<T003Student> set = stream2.collect(Collectors.toSet());
        System.out.println(set);

        // 3.收集数据到指定的集合中
        ArrayList<T003Student> arrayList = stream3.collect(Collectors.toCollection(ArrayList::new));
        System.out.println(arrayList);

        // 4.收集流中的数据到 HashSet
        HashSet<T003Student> hashSet = stream4.collect(Collectors.toCollection(HashSet::new));
        System.out.println(hashSet);
        
        stream4.map(new Function<T003Student, Integer>(){
            @Override
            public Integer apply(T003Student t) {
                return t.getAge();
            }    
        });
        
        Stream<Integer> si = stream4.map(t->{
            return t.getAge();
            });
    }

    // 收集流中的数据到【集合】或者【数组】中去
    public static void t2() {
        // 获取所有学生的姓名，并形成一个新的集合
        List<T003Student> students = new ArrayList<>();
        students.add(new T003Student(1, 19, "张三", "M", true));
        students.add(new T003Student(2, 18, "李四", "M", false));
        students.add(new T003Student(3, 21, "王五", "F", true));
        students.add(new T003Student(4, 20, "赵六", "F", false));
        
        // 1.使用无参,收集到数组,返回值为 Object[](Object类型将不好操作)
        Object[] objects = students.stream().toArray();
        for (Object o : objects) {//此处无法使用.length() 等方法
            System.out.println("data:" + o);
        }

        //2.使用有参,可以指定将数据收集到指定类型数组,方便后续对数组的操作
        T003Student[] ts = students.stream().toArray(T003Student[]::new);
        for (T003Student t : ts) {
            System.out.println(t.getName());
        }
    }
    
    // 获取最大(maxBy)/最小(minBy)年龄的学生
    public static void t3() {
        // 获取所有学生的姓名，并形成一个新的集合
        List<T003Student> students = new ArrayList<>();
        students.add(new T003Student(1, 19, "张三", "M", true));
        students.add(new T003Student(2, 18, "李四", "M", false));
        students.add(new T003Student(3, 21, "王五", "F", true));
        students.add(new T003Student(4, 20, "赵六", "F", false));
        
        // 获取最大(maxBy)/最小(minBy)年龄的学生
        Optional<T003Student> maxAge = students.stream().collect(Collectors.minBy(
            new Comparator<T003Student>() {
                @Override
                public int compare(T003Student o1, T003Student o2) {
                    //比大小前值比后值大则返回非负数
                    if (o1.getAge() > o2.getAge()) {
                        return 0;
                    } else {
                        return -1;
                    }
                    // return o1.getAge() - o2.getAge();
                }
            }
        ));
        T003Student ts = maxAge.get();
        System.out.println(ts);
        
        // 或者使用lambda表达式取最大值
        // Optional<T003Student> maxCollect2 = students.stream().collect(Collectors.maxBy((s1, s2) -> s1.getAge() - s2.getAge()));
    }
    
    // 获取学生的总年龄
    public static void t4() {
        // 获取所有学生的姓名，并形成一个新的集合
        List<T003Student> students = new ArrayList<>();
        students.add(new T003Student(1, 19, "张三", "M", true));
        students.add(new T003Student(2, 18, "李四", "M", false));
        students.add(new T003Student(3, 21, "王五", "F", true));
        students.add(new T003Student(4, 20, "赵六", "F", false));
        
        // 取age总和
        Integer sumAge = students.stream().collect(Collectors.summingInt(new ToIntFunction<T003Student>() {
            @Override
            public int applyAsInt(T003Student value) {
                return value.getAge();
            }
        }));
        System.out.println(sumAge);
        
        // 获取age平均值
        // Double avgScore2 = students.stream().collect(Collectors.averagingInt(T003Student::getAge));
        Double avgAge = students.stream().collect(Collectors.averagingInt(new ToIntFunction<T003Student>() {
            @Override
            public int applyAsInt(T003Student value) {
                return value.getAge();
            }
        }));
        System.out.println(avgAge);
        
        // 获取学生总数
        Long count = students.stream().collect(Collectors.counting());
        System.out.println(count);
    }
}
