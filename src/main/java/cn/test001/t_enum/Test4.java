package cn.test001.t_enum;
public class Test4 {
    public static void main(String[] args) {
        Enum4 enum4 = Enum4.RED;
        switch (enum4) {
            case BLUE:
                System.out.println("colour is blue");
                break;
            case RED:
                System.out.println("colour is red");
                break;
            default:
                System.out.println("default out");
                break;
            case WHITE:
                System.out.println("colour is white");
                break;
        }
        /*
         * //获取枚举的个数
         * System.out.println("ColorEnum枚举中的值有"+enum4.values().length+"个");
         * //获取枚举的索引位置，默认从0开始 System.out.println(enum4.RED.ordinal());//0
         * System.out.println(enum4.BLUE.ordinal());//1
         * System.out.println(enum4.WHITE.ordinal());//2
         * //枚举默认实现了java.lang.Comparable接口
         * System.out.println(enum4.RED.compareTo(enum4.WHITE));//-2
         */
    }
}

enum Enum4 {
    RED(1, "红色"), BLUE(2, "蓝色"), WHITE(3, "白色");
    private int code;
    private String name;
    private Enum4(int code, String name) {
        this.code = code;
        this.name = name;
    }
    public int getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
};
