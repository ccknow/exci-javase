package cn.test010.t_thread.test005;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

//用jdk1.5提供的新特性重写Test009.java
public class Test010 {
    public static void main(String[] argsStrings) {
        t1();
    }

    public static void t1() {
        Money money = new Money();
        new Thread(new SetMoney(money)).start();
        new Thread(new GetMoney(money)).start();
    }
}

class SetMoney implements Runnable {
    private Money money;

    @Override
    public void run() {
        this.getMoney().getLock().lock();
        while (!this.money.getFlag()) {// 如果flag为false，则存钱；否则取钱
            this.money.setNumber(100);
            System.out.println("存了100元！！");
            this.getMoney().setFlag(true);
            this.getMoney().getCondition_get().signalAll();
        }
        try {// 如果为true，则等待其他线程取钱
            this.getMoney().getCondition_set().await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            this.getMoney().getLock().unlock();
        }
    }

    public SetMoney(Money money) {
        super();
        this.money = money;
    }

    public Money getMoney() {
        return money;
    }

    public void setMoney(Money money) {
        this.money = money;
    }
}

class GetMoney implements Runnable {
    private Money money;

    @Override
    public void run() {
        this.getMoney().getLock().lock();
        while (this.getMoney().getFlag()) {// 如果flag为true，则取钱
            System.out.println("取了" + this.getMoney().getNumber() + "元");
            this.getMoney().setNumber(0);
            this.getMoney().setFlag(false);
            this.getMoney().getCondition_set().signalAll();
        }
        try {
            this.getMoney().getCondition_get().await();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.money.getLock().unlock();
        }
    }

    public Money getMoney() {
        return money;
    }

    public void setMoney(Money money) {
        this.money = money;
    }

    public GetMoney(Money money) {
        super();
        this.money = money;
    }
}

class Money {
    private boolean flag;
    private int number;
    private Lock lock;
    private Condition condition_get;
    private Condition condition_set;

    public Money(boolean flag, int number) {
        super();
        this.flag = flag;
        this.number = number;
    }

    public Money() {
        super();
        this.lock = new ReentrantLock();
        this.condition_get = this.lock.newCondition();
        this.condition_set = this.lock.newCondition();
    }

    public boolean getFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Lock getLock() {
        return lock;
    }

    public Condition getCondition_get() {
        return condition_get;
    }

    public void setCondition_get(Condition condition_get) {
        this.condition_get = condition_get;
    }

    public Condition getCondition_set() {
        return condition_set;
    }

    public void setCondition_set(Condition condition_set) {
        this.condition_set = condition_set;
    }

    public void setLock(Lock lock) {
        this.lock = lock;
    }
}