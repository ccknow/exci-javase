package cn.test013.t_gui;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class T005 {
    private Frame frame = null;
    private Button button = null;
    private void init(){
        //此例，窗体是事件源
        frame = new Frame("cn.test013.t_gui.T005");
        frame.setBounds(100,200,600,300);
        frame.setLayout(new FlowLayout());
        button = new Button("hello");
        frame.add(button);
        myEvent();
        frame.setVisible(true);
    }
    
    public static void main(String[] argStrings){
        T005 t5 = new T005();
        t5.init();
    }
    
    private void myEvent(){
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.out.println("执行关闭事件");
                System.exit(0);
            }
        });
    }
}
