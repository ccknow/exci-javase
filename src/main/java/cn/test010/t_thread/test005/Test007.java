package cn.test010.t_thread.test005;

//线程间通信
public class Test007 {
    public static void main(String[] argStrings) {
        Reouse reouse = new Reouse();
        Input input = new Input(reouse);
        new Thread(input).start();
        Output output = new Output(reouse);
        new Thread(output).start();
    }
}

class Input implements Runnable {
    private Reouse res;

    public Input(Reouse res) {
        super();
        this.res = res;
    }

    public void run() {
        int x = 0;
        while (true) {
            synchronized (Test007.class) {
                if (x == 0) {
                    res.setName("mike");
                    res.setSex("man");
                } else {
                    res.setName("丽丽");
                    res.setSex("女女女");
                }
                x = (x + 1) % 2;
            }
        }
    }
}

class Output implements Runnable {
    private Reouse res;

    public Output(Reouse res) {
        super();
        this.res = res;
    }

    public Reouse getRes() {
        return res;
    }

    public void setRes(Reouse res) {
        this.res = res;
    }

    public void run() {
        while (true) {
            synchronized (Test007.class) {
                System.out.println(res.getName() + "....." + res.getSex());
            }
        }
    }
}

class Reouse {
    private String name;
    private String sex;

    public Reouse() {
        super();
        // TODO Auto-generated constructor stub
    }

    public Reouse(String name, String sex) {
        super();
        this.name = name;
        this.sex = sex;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}