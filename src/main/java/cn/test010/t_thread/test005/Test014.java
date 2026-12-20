package cn.test010.t_thread.test005;

import java.util.ArrayList;
import java.util.List;

public class Test014 {
    public static void main(String[] argStrings) throws Exception {
        t1();
    }
    
    public static void t1() throws InterruptedException {
        Rice rice = new Rice();
        RemoveRice_1 r1 = new RemoveRice_1(rice);
        RemoveRice_2 r2 = new RemoveRice_2(rice);
        RemoveRice_3 r3 = new RemoveRice_3(rice);

        new Thread(r1).start();
        new Thread(r2).start();
        new Thread(r3).start();

        Thread.sleep(1000);
        System.out.println(r1.getSsList().size() + "..." + r2.getSsList().size() + "..." + r3.getSsList().size());
        System.out.println(r1.getSsList());
        System.out.println(r2.getSsList());
        System.out.println(r3.getSsList());
    }
}

class Rice {
    private List<String> numberList;

    public Rice() {
        numberList = new ArrayList<String>();
        for (int i = 0; i < 200; i++) {
            numberList.add("" + i);
        }
    }

    public List<String> getNumberList() {
        return numberList;
    }

    public void setNumberList(List<String> numberList) {
        this.numberList = numberList;
    }
}

class RemoveRice_1 implements Runnable {
    private List<String> ssList;
    private Rice rice;

    public RemoveRice_1(Rice rice) {
        super();
        this.rice = rice;
        ssList = new ArrayList<String>();
    }

    public void tt() {
        rice.getNumberList().remove(200);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (rice) {
                if (rice.getNumberList().size() != 0) {
                    String ss = rice.getNumberList().get(0);
                    ssList.add(ss);
                    rice.getNumberList().remove(0);
                } else {
                    break;
                }
            }
        }
        System.out.println("1111111111111");
    }

    public List<String> getSsList() {
        return ssList;
    }

    public void setSsList(List<String> ssList) {
        this.ssList = ssList;
    }
}

class RemoveRice_2 implements Runnable {
    private List<String> ssList;
    private Rice rice;

    public RemoveRice_2(Rice rice) {
        super();
        this.rice = rice;
        ssList = new ArrayList<String>();
    }

    public void tt() {
        rice.getNumberList().remove(200);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (rice) {
                if (rice.getNumberList().size() != 0) {
                    String ss = rice.getNumberList().get(0);
                    ssList.add(ss);
                    rice.getNumberList().remove(0);
                } else {
                    break;
                }
            }
        }
        System.out.println("2222222222");
    }

    public List<String> getSsList() {
        return ssList;
    }

    public void setSsList(List<String> ssList) {
        this.ssList = ssList;
    }
}

class RemoveRice_3 implements Runnable {
    private List<String> ssList;
    private Rice rice;

    public RemoveRice_3(Rice rice) {
        super();
        this.rice = rice;
        ssList = new ArrayList<String>();
    }

    public void tt() {
        rice.getNumberList().remove(200);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (rice) {
                if (rice.getNumberList().size() != 0) {
                    String ss = rice.getNumberList().get(0);
                    ssList.add(ss);
                    rice.getNumberList().remove(0);
                } else {
                    break;
                }
            }
        }
        System.out.println("33333333333333");
    }

    public List<String> getSsList() {
        return ssList;
    }

    public void setSsList(List<String> ssList) {
        this.ssList = ssList;
    }
}
