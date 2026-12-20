package cn.test001.t_enum;

public class Test2 {
    public static void main(String[] args) {
        Enum2.iter1();
        System.out.println(Enum2.RED.getCode());

    }
}

enum Enum2 {
    RED(1), BLUE(2), WHITE(3);
    private int code;
    private Enum2(int code) {
        this.code = code;
    }
    public int getCode() {
        return code;
    }

    // 可以重写toString()方法
    @Override
    public String toString() {
        // ordinal返回此元素在枚举中的位置，从0开始
        return String.valueOf(this.ordinal());
    }

    // 枚举的迭代，先用values()方法将其转换成数组
    public static void iter1() {
        Enum1[] enum1 = Enum1.values();
        for (int i = 0; i < enum1.length; i++) {
            System.out.println(enum1[i]);
        }
    }

    public static void iter2() {
        for (Enum1 e : Enum1.values()) {
            System.out.println(e);
        }
    }
};
