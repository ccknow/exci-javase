package cn.test013.t_gui.t004;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class T004MyWindowListener extends WindowAdapter{
    @Override
    public void windowClosing(WindowEvent e) {
        super.windowClosed(e);
        System.out.println("关闭，此窗口！！！");
        System.exit(0);
    }

    @Override
    public void windowOpened(WindowEvent e) {
        super.windowOpened(e);
        System.out.println("窗体打开后执行这个方法");
    }

    @Override
    public void windowActivated(WindowEvent e) {
        super.windowActivated(e);
        System.out.println("窗口激活后执行这个方法");
    }
    
    @Override
    public void windowStateChanged(WindowEvent e){
        super.windowStateChanged(e);
        System.out.println("窗口状态一旦改变就执行这个方法");
    }
}