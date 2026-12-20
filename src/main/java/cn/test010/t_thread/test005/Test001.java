package cn.test010.t_thread.test005;

//线程状态
//创建、阻塞、运行、睡眠（时间到之后进入阻塞状态等待执行）、等待（需要被其他线程唤醒才能进入阻塞状态等待执行）、结束
public class Test001 {
    public static void main(String[] argsStrings) {
        t1();
    }

    public static void t1() {
        Teacher teacher1 = new Teacher("one");
        Teacher teacher2 = new Teacher("two");
        teacher1.start();
        teacher2.start();

        for (int i = 0; i < 50; i++) {
            System.out.println("main" + i);
        }
    }
}

class Teacher extends Thread {
    public Teacher(String vname) {
        this.vname = vname;
    }

    private String vname;

    public String getVname() {
        return vname;
    }

    public void setVname(String vname) {
        this.vname = vname;
    }

    public void run() {
        for (int i = 0; i < 50; i++) {
            System.out.println(vname + i);
        }
    }
}