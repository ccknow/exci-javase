package cn.test010.t_thread.test005;

import java.util.ArrayList;
import java.util.List;

public class Test015 {
    public static void main(String[] arg) throws Exception {
        t1();
    }
    
    public static void t1() {
        Integer i = 0;
        Session session = new Session();
        AddOne a1 = new AddOne(session);
        AddTwo a2 = new AddTwo(session);
        AddThree a3 = new AddThree(session);

        Thread t1 = new Thread(a1);
        Thread t2 = new Thread(a2);
        Thread t3 = new Thread(a3);

//      t1.start();
//      t1.join();
//      
//      t2.start();
//      t2.join();
//      
//      t3.start();
//      t3.join();

        t1.start();
        t2.start();
        t3.start();
//      
//      t1.join();
//      t2.join();  
//      t3.join();

        while (true) {
            if (t1.getState().equals(Thread.State.TERMINATED) && t2.getState().equals(Thread.State.TERMINATED)
                    && t3.getState().equals(Thread.State.TERMINATED)) {
                List<String> tempList = session.getStrings();

                tempList.addAll(a1.getSssList());
                tempList.addAll(a2.getSssList());
                tempList.addAll(a3.getSssList());

                System.out.println(session.getStrings().size());
                System.out.println(session.getStrings());
                break;
            } else {
                i++;
            }
        }
        System.out.println("while方法循环了" + i + "次");
        System.out.println("end==========");
    }
}

class Session {
    private List<String> strings;

    public Session() {
        super();
        this.strings = new ArrayList<String>();
    }

    public List<String> getStrings() {
        return strings;
    }

    public void setStrings(List<String> strings) {
        this.strings = strings;
    }
}

class AddOne implements Runnable {
    private List<String> sssList = new ArrayList<String>();

    public List<String> getSssList() {
        return sssList;
    }

    private boolean flag = true;

    public AddOne(Session session) {
        super();
        this.session = session;
    }

    private Session session;

    @Override
    public void run() {
        for (int i = 0; i < 105; i++) {
            sssList.add(i + "x");
        }
        this.flag = false;
    }

    public boolean getFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}

class AddTwo implements Runnable {
    private boolean flag = true;
    private List<String> sssList = new ArrayList<String>();
    private Session session;

    public AddTwo(Session session) {
        super();
        this.session = session;
    }

    @Override
    public void run() {
        for (int i = 20; i < 120; i++) {
            sssList.add(i + "y");
        }
        this.flag = false;
    }

    public boolean getFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public List<String> getSssList() {
        return sssList;
    }
}

class AddThree implements Runnable {
    private boolean flag = true;
    private Session session;
    private List<String> sssList = new ArrayList<String>();

    public AddThree(Session session) {
        super();
        this.session = session;
    }

    @Override
    public void run() {
        for (int i = 30; i < 130; i++) {
            sssList.add(i + "z");
        }
        this.flag = false;
    }

    public boolean getFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public List<String> getSssList() {
        return sssList;
    }
}
