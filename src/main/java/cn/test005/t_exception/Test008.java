package cn.test005.t_exception;

/*
 * 毕老师用电脑上课
 * 1、先写一个正常的没有异常的程序
 * 2、定义可能出现的异常
 * 问题可能是：
 * 电脑蓝屏  电脑冒烟
 * 
 */
class LanPingException extends Exception {
    LanPingException(String message) {
        super(message);
    }
}

class MaoYanException extends Exception {
    MaoYanException(String message) {
        super(message);
    }
}

class KeshiException extends Exception {
    private String message;

    KeshiException(String message) {
        this.message = message;
    }
}

class Computer {
    private int start = 3;

    public void run() throws LanPingException, MaoYanException {
        if (start == 2)
            throw new LanPingException("蓝屏了");
        if (start == 3)
            throw new MaoYanException("冒烟了");
        System.out.println("电脑运行");
    }

    public void reset() {
        System.out.println("电脑重启");
    }
}

class Teacher {
    private Computer cmpt;
    private String name;

    Teacher(String name) {
        this.name = name;
        cmpt = new Computer();
    }

    public void prelect() throws KeshiException {
        try {
            cmpt.run();
        } catch (LanPingException e) {
            cmpt.reset();
        } catch (MaoYanException e) {
            throw new KeshiException("课时无法继续");
        }
        System.out.println("讲课");
    }
}

public class Test008 {
    public static void main(String[] args) {
        Teacher t = new Teacher("毕老师");
        try {
            t.prelect();
        } catch (KeshiException e) {
            e.printStackTrace();
            System.out.println("换电脑或者放假");
        }
    }
}
