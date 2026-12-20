package cn.test021.t_autobox;

public class AutoboxTest001 {
    public static void main(String[] args) {
        t1();
        t2();
    }
    
    public static void t1() {
        /*
         * 当-128~127时，jvm在内存中事先开辟了对象，所以如果数值在这个范围之内是相同的对象
         * 如果超出了这个范围jvm就会new新的对象，此时即使不同的对象值相同，也是不同的对象
         * 这个种情况只在Integer、Byte、Short、Long中有，因为是整数 Float、Double中不存在这个情况，所有的对象都是不同的。
         * 
         * 注意：如果是这种形式的话，就不是同一个对象了 Integer inte1 = new Integer(4); Integer inte2 = new
         * Integer(4); inte1 和 inte2不是同一个对象
         */
        Integer integer1 = 3;
        Integer integer2 = 3;
        Integer integer3 = 137;
        Integer integer4 = 137;
        Integer inte1 = new Integer(4);
        Integer inte2 = new Integer(4);
        int i1 = 3;
        int i2 = 3;
        int i3 = 137;
        int i4 = 137;
        // 结果为false,对比是否是同一个对象
        System.out.println(integer1 == integer2);// true
        System.out.println(integer3 == integer4);// false
        // 结果为true,对比两个值是否相等
        System.out.println(i3 == integer4);// true
        System.out.println(integer3);// 137
        
        // **********************************
        double d1 = 3;
        double d2 = 3;
        double d3 = 137;
        double d4 = 137;
        Double double1 = 3d;
        Double double2 = 3d;
        Double double3 = 137d;
        Double double4 = 137d;
        System.out.println(double1 == double2);// false
        System.out.println(double3 == double4);// false
        System.out.println(d3 == integer4);// true 自动类型转换
        System.out.println(inte1 == inte2);// false
        
        // ****************************************
        Boolean boo1 = true;
        Boolean boo2 = true;
        System.out.println(boo1 == boo2);
        Boolean boo3 = new Boolean(true);// true
        Boolean boo4 = new Boolean(true);// false
        System.out.println(boo3 == boo4);
        
        // ****************************************
        Character character1 = '0';
        Character character2 = '0';
        Character character3 = new Character('0');
        Character character4 = new Character('0');
        System.out.println(character1 == character2);// true
        System.out.println(character3 == character4);// false
    }
    
    public static void t2() {
        Integer i = 5;// 装箱
        int j = i;// 拆箱
        /*
         * method(1)调用的优先顺序： 如果method(int i)、method(double i)、mehtod(Integer i)
         * 如果以上三个方法都没有,那么报错.不会调用method(Double i),因为类型不匹配
         */
        method(1);// int 2
        method(1.0);// int 2
    }
    
    public static void method(Integer i) {
        System.out.println("integer 1");
    }

    public static void method(int i) {
        System.out.println("int 2");
    }

    public static void method(Double i) {
        System.out.println("Double 3.0");
    }

    public static void method(double i) {
        System.out.println("double 4.0");
    }
    
}
