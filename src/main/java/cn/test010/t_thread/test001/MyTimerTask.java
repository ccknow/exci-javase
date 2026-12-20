package cn.test010.t_thread.test001;

import java.util.TimerTask;

public class MyTimerTask extends TimerTask {
    @Override
    public void run() {

        System.out.println("MyTimerTaskRum");
    }
}
