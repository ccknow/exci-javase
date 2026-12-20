package cn.test001.t_enum;

public class Test3 {
    public static void main(String[] args) {
        Enum2.iter2();
        System.out.println(Enum2.RED.getCode());

    }
}

enum Enum3 {
    RED(1) {
        public String getName() {
            return "红色";
        }
    },
    BLUE(2) {
        public String getName() {
            return "蓝色";
        }
    },
    WHITE(3) {
        public String getName() {
            return "白色";
        }
    };

    private int code;

    private Enum3(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    // 抽象方法
    public abstract String getName();
};// 此处加不加 ;都不影响
