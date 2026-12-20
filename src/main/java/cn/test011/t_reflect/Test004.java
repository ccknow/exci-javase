package cn.test011.t_reflect;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import cn.test011.t_reflect.t001.Person;

public class Test004 {
    public static void main(String[] args) throws Exception {
        t8();
    }

    public static void t1() throws Exception {
        Person p = new Person("张三", 20);

        // 将返回的结果向下转型。此时p1就是p的拷贝
        Person p1 = (Person) copy(p);
        System.out.println(p1);
    }

    public static void t2() throws Exception {
        Class<?> Type = Person.class;
        Person p = new Person("小明", 20);
        /*
         * Constructor cons = Type.getConstructor(new Class[]{int.class,String.class});
         * cons.setAccessible(true); 如果Person类对象构造方法不是public的，上面两个步骤不能创建Class类的实例 只能用new
         * Person();来创建对象
         */

        Method m = Type.getDeclaredMethod("getNum", new Class[] { int.class, int.class });
        m.setAccessible(true);
        Object obj = m.invoke(p, new Object[] { 2, 3 });
    }

    // 获取类中属性，修改私有属性的例子
    public static void t3() throws Exception {
        Class Type = Person.class;
        Constructor[] cons = Type.getDeclaredConstructors();
        for (Constructor c : cons) {
            System.out.println(c);
        }
        Person p = new Person("大林", 8);
        Field[] fi = Type.getDeclaredFields();
        for (Field f : fi) {
            f.setAccessible(true);
            System.out.println(f);

        }
        // System.out.println(p.name);
        Field f1 = Type.getDeclaredField("name");
        f1.setAccessible(true);
        f1.set(p, "lisi");
        Method[] m1 = Type.getDeclaredMethods();
        for (Method m : m1) {
            System.out.println(m);
        }
        Method m = Type.getDeclaredMethod("getName", new Class[] {});
        m.setAccessible(true);
        Object obj = m.invoke(p, new Object[] {});
        System.out.println(obj);
    }

    /*
     * 通过反射对Person类中变量属性进行操作 为了更好的理解反射，Person类中的变量和方法都是私有的
     */
    public static void t4() throws Exception {
        Class<?> Type = Person.class;
        /*
         * 要对属性进行操作，首先要明确属性的修饰符，先遍历一遍所有的属性的声明
         */
        Field[] f = Type.getDeclaredFields();
        for (Field f1 : f) {
            System.out.println(f1);
        }
        /*
         * 如果想要对字段进行操作，必须创建Person的Class对象的实例 这样，就要先知道Person的构造方法的声明，包括修饰符和参数类型是什么
         * 得到构造方法声明后，用构造方法创建对象， 或者用newInstance(空参数或带参数)方法创建要操作对象的实例 所以首先要对构造方法进行遍历：
         */
        Constructor[] cons = Type.getDeclaredConstructors();
        for (Constructor c : cons) {
            System.out.println(c);
        }
        /*
         * 通过对构造方法的遍历，知道构造方法是private Person(int x ,String y)
         * 此时，无法用Person构造方法创建对象，只能用newInstance(空参数或带参数)创建
         */
        Constructor cons1 = Type.getDeclaredConstructor(new Class[] { String.class, int.class, });
        cons1.setAccessible(true);
        Object obj = cons1.newInstance(new Object[] { "小明", 6 });
        // Person per = (Person)obj;
        // System.out.println(per.getAge());
        // 这两部表示即使构造方法是私有的，也可以创建其对象并调用其公有方法
        /*
         * 上面三行代码是创建了构造方法对象。然后将其设置为可操作属性 给构造方法对象传实参，创建Person的实例 obj 有了实例就可以对Person进行操作了
         */
        Field f1 = Type.getDeclaredField("age");
        f1.setAccessible(true);
        System.out.println(f1.get(obj));// age默认的值6，这个值是构造方法创建的
        f1.set(obj, 20);
        System.out.println(f1.get(obj));
        /*
         * 在上面对属性的变量结果中，知道age这个属性是private int的 所以，先创建一个age属性的对象 f1
         * 因为age是private的所以要设置为setAccessible(true)可操作 用set方法对age属性进行修改
         * 最后用set方法返回修改过的age的值，再打印出来。
         */

        // 还可以用下面的方法来输出
        Method m = Type.getDeclaredMethod("getAge", new Class[] {});
        m.setAccessible(true);
        System.out.println(m.invoke(obj, new Object[] {}));
        /*
         * 8 Person类中有getAge方法，创建其方法对象m 将访问控制符设置为true 调哟invoke方法可以调用他输出age的值
         */
    }

    /*
     * 反射中关于数组的用法：
     */
    public static void t5() throws Exception {
        // 设置一个长度为8 的字符串一维数组，并给第3个元素赋值"哈哈"
        // 固定步骤：第一步创建字符串类型的Class对象
        Class<?> Type = String.class;
        // 第二步，创建字符串类型数组数组，并指定长度：
        Object arr = Array.newInstance(Type, 8);
        // 导入java.lang.reflect.Array;包
        Array.set(arr, 3, "哈哈");
        // 用set方法在指定的对象 arr 的第三个索引 上，赋值 ： "哈哈"
        // java.lang.reflect.Array中的方法都是静态方法
        // set方法都是三个参数，get方法都是两个参数
        System.out.println(Array.get(arr, 3));
        System.out.println(Integer.TYPE);
        System.out.println(Integer.class);
    }

    /*
     * 反射中关于数组的用法： 创建一个一维数组，并且遍历
     */
    public static void t6() throws Exception {
        // 设置一个长度为9的一维数组，给其第三个索引赋值6
        /*
         * Class<Integer> Type = Integer.TYPE; int[] arr =
         * (int[])Array.newInstance(Type,9); 如果这样写是创建了int类型的数组，元素默认为0
         */
        Class<Integer> Type = Integer.class;
        Integer[] arr = (Integer[]) Array.newInstance(Type, 9);
        /*
         * Array.newInstance()创建的是一个数组对象， 可以用一个包装类型的数组来接收，如果不知道其类型也可用Object[]接受
         * 在需要遍历数组元素的的情况下可以这么做。 默认为null
         */
        Array.set(arr, 3, 6);
        System.out.println(Array.get(arr, 3));
        for (Integer a : arr) {
            System.out.println(a);
        }
    }

    /*
     * Java反射中的多维数组
     */
    public static void t7() throws Exception {
        int[] dims = new int[] { 5, 10, 15 };
        // 创建一个长度为3的一维数组。前三个元素分别为5，10 ，15
        Object arr1 = Array.newInstance(Integer.TYPE, dims);
        System.out.println(arr1 instanceof int[][][]);
        // 结果是true
        // 其实是创建了一个int类型的三维数组，Integer.TYPE==int dims==3
        // (int[][][])Array.newInstance(Integer.TYPE,dims);不报错
        Object arr2 = Array.get(arr1, 3);
        // arr2是一个二维数组
        Object arr3 = (int[]) Array.get(arr2, 7);
        // arr3是一个一维数组
        Array.setInt(arr3, 11, 86);
        // 给arr3这个一维数组下标为11的变量赋值86
        int[][][] arr4 = (int[][][]) arr1;
        // 用一个三维数组arr4来接受arr1
        System.out.println(arr4[3][7][11]);
        // 打印角标为arr4[3][7][11]的值，结果为86
    }

    public static void t8() throws Exception {
        /*
        int[] Arr = new int[]{7,6,9,8};
        int[][][][] arr1 = (int[][][][])Array.newInstance(Integer.TYPE,Arr);
        int[][][] arr2 = (int[][][])Array.get(arr1, 5);
        int[][] arr3 = (int[][])Array.get(arr2, 3);
        int[] arr4 = (int[])Array.get(arr3, 7);
        Integer i = (Integer)Array.get(arr4,5);
        //Array.get(arr4,5)返回值类型是Object，必须用Object数组接受，或者转换成包装类型
        Array.set(arr4,5,89);
        Integer y =(Integer)Array.get(arr4,5);
        System.out.println(y);
        */
        int[] Arr = new int[]{7,6,9,8};
        Integer[][][][] arr1 = (Integer[][][][])Array.newInstance(Integer.class,Arr);
        Integer[][][] arr2 = (Integer[][][])Array.get(arr1, 5);
        Integer[][] arr3 = (Integer[][])Array.get(arr2, 3);
        Integer[] arr4 = (Integer[])Array.get(arr3, 7);
        Integer i = (Integer)Array.get(arr4,5);
        //Array.get(arr4,5)返回值类型是Object，必须用Object数组接受，或者转换成包装类型
        Array.set(arr4,5,89);
        Integer y =(Integer)Array.get(arr4,5);
        System.out.println(Array.get(arr4,7));
        //没有设置值的时候，默认值为null
    }
    
    public static Object copy(Object obj) throws Exception {
        /*
         * Exceptin包括下面的异常 NoSuchMethodException SecurityException
         * InstantiationException IllegalAccessException IllegalArgumentException
         * InvocationTargetException
         */
        Class<?> Type = obj.getClass();
        Constructor cons = Type.getConstructor(new Class[] { String.class, int.class });
        cons.setAccessible(true);
        /*
         * 注意：Person类中的构造方法必须是public才能用getConstructor()方法
         * 否则，必须使用getDeclaredConstructor()方法， 并且还要调用setAccessible(true)
         */
        /*
         * 抛出这些异常 NoSuchMethodException SecurityException
         */
        cons.setAccessible(true);
        Object o1 = cons.newInstance(new Object[] { "王五", 98 });
        Person p = (Person) o1;
        /*
         * 抛出这些异常 InstantiationException IllegalAccessException IllegalArgumentException
         * InvocationTargetException
         */
        return p;// 此时p就是参数对象的拷贝
    }
}
