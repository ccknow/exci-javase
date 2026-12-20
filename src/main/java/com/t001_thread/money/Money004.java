package com.t001_thread.money;
/**
 * 账号
 */
class Account4 {
    // 余额
    private double balance;
    public Account4(double balance) {
        super();
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

class ATM4 extends Thread {
    private double drawMoeny;
    private Account4 a;
    public ATM4(double drawMoeny, Account4 a,String name) {
        super(name);
        this.drawMoeny = drawMoeny;
        this.a = a;
    }

    /**
     * 继承方式,同步监听对象不能使用this
     */
    public void run() {
        //synchronized (this) {//ERROR
        //synchronized (a) {//TES
        //Class clz = ATM.class;ATM这一份字节码
        synchronized (this) {//TES
            if (a.getBalance() >= drawMoeny) {// 余额>= 提款金额
                System.out.println(Thread.currentThread().getName() + "-->,吐出" + drawMoeny);
                a.setBalance(a.getBalance() - drawMoeny);
                System.out.println(Thread.currentThread().getName() + "剩余" + a.getBalance());
            } else {
                System.out.println(Thread.currentThread().getName() + "余额不足" + a.getBalance());
            }
        }
    }
}

public class Money004 {
    public static void main(String[] args) throws InterruptedException {
        Account4 a = new Account4(1000);
        new ATM4(800,a,"A").start();
        //Thread.sleep(1000L);
        new ATM4(800,a,"B").start();
    }
}
