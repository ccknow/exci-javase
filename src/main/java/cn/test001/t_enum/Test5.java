package cn.test001.t_enum;

enum Week {
    Mon, Tue, Wed, Thu, Fri, Sat, Sun;
}

enum Color {
    Red, White, Blue;
    public int method() {
        return 0;
    }

    private Color() {
    }

    private Color(int i) {
    }
}

public class Test5 {
    public static void main(String[] args) {
        Week[] arr = Week.values();
        for (Week week : arr) {
            System.out.println(week.ordinal() + "::" + week.toString());
        }

        Week w_mon = Week.valueOf("Mon");
        Week w_tue = Week.valueOf(Week.class, "Tue");
        System.out.println(w_mon.name());
        System.out.println(w_tue.name());

    }

    public static void mehtod1() {
        /*
         * 枚举量主要方法： 返回枚举实例对象的名称，以字符串形式 String name() String s = Color.White.name();
         * 
         * 通过对象返回枚举的String名称 ,和name()方法一样，不过要优先考虑这个方法 String toString
         * Color.White.toString();
         * 
         * 静态方法 返回值是枚举对象： Color valueOf(枚举类字节码,"字符串枚举值") Color valueOf("字符串枚举值") Color c
         * = value(Color.class,"Blue"); Color c = value("Blue");
         * 
         * 静态方法 获得枚举所有对象，返回值是数组 用于遍历枚举元素 Color[] Color.values() Color[] arr =
         * Color.values();
         * 
         * 返回枚举对象在类中的序号 序号从0开始,按枚举类中定义的顺序 int ordinal() int i = Color.Bule.ordinal();
         */
    }

    public static void method1() {
        Color myColor = Color.White;
        System.out.println(myColor);
        for (Color c : Color.values()) {
            System.out.println(c);
        }
        Color c = Color.valueOf("Blue");
        System.out.println(c.name() + "::");
        Color.valueOf(Color.class, "Blue");
        Color[] arr = Color.values();
        for (Color b : arr) {
            System.out.println(b);
        }
    }
}
