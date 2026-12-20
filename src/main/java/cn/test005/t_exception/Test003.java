package cn.test005.t_exception;

public class Test003 {
    public static void main(String[] args) {
        Demo3 d = new Demo3();
        /*
         * 当使用一个已经声明异常的方法时。有两种选择： 1、继续抛出 throws Excetpion
         * 当遇见异常的时候，主函数把异常抛给虚拟机，程序终止。 2、try{} catch(){}处理
         * 当遇到异常的时候，主函数会执行catch(){},程序继续向下执行
         */
        try {
            d.vid(2, 0);
        } catch (Exception e) {
            System.out.println(e.toString());
            System.out.println(e.getMessage());
        }
        System.out.println("over");

    }

}

class Demo3 {
    // 当设计一个功能模块 时候，模块有可能会出现异常。那么就应该在设计的时候声明异常。
    // 在功能上通过throws的关键字声明了该功能
    public int vid(int a, int b) throws Exception {
        return a / b;
    }
}
