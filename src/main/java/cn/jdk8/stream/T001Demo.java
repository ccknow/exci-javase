package cn.jdk8.stream;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class T001Demo {
    
    
    /**
     * 创建Stream
     * @author 12706
     *
     *终止操作:
     *循环:forEach
     *计算:max,min,count,average
     *匹配:anyMatch,allMatch,noneMatch,findFirst,findAny
     *汇聚:reduce
     *收集器:toArray,collect
     *
     *中间操作:
     *过滤:filter
     *去重 :distinct
     *排序:sorted
     *截取:limit,skip
     *转换:map/flatMap
     *其他:peek
     *
     */
    public static void main(String[] sss){
        T001Demo t = new T001Demo();
        t.t2();
        
        
        
        
    }
    
    /**
     * 1、使用数组创建 int数组不行，泛型会是int[]
     * stream.of(泛型数组)
     */
    public static void t1(){
        Integer[] arr = {1,2,3,4};
        Stream<Integer> s = Stream.of(arr);
        s.forEach(System.out::println);
        
    }
    
    /**
     * 2、使用集合  collection.stream()
     */
    public static void t2(){
        Stream<Character> stream = Arrays.asList('a', 'b', 'c', 'd').stream();
        System.out.println(stream.getClass());

        //stream.forEach(System.out::println);
    }
    
    public static void t22(){
        Map<String, String> map = new HashMap<>();
        map.put("a", "1");
        map.put("b", "2");
        map.put("c", "3");
        map.entrySet().stream();
    }
    /**
     * 

        Stream API提供了两个静态方法来从函数生成流：Stream.iterate和Stream.generate。
        这两个操作可以创建所谓的无限流：不像从固定集合创建的流那样有固定大小的流。
 
     */

    /**
     * 3、使用generate
     */
    public static void t3(){
        Stream<Integer> stream = Stream.generate(() -> 2).limit(3);
        stream.forEach(System.out::println);
    }
    
    public static void t4(){
        Stream<Integer> stream = Stream.iterate(0, x -> x + 1).limit(5);
        stream.forEach(System.out::println);
    }
    
    class Teacher{
        private String name = "早上好";
        public void say(Teacher t, String context){
            System.out.println(t.getName() + context);
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        @Override
        public String toString() {
            return "Teacher [name=" + name + "]";
        }
    }
    
    public void t5(){
        Teacher t = new Teacher();
        Stream<Teacher> s = Stream.of(t);
        s.forEach(System.out::print);
        
    }
}
