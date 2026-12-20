package cn.test013.t_gui;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class T007 {
    private int i = 0;

    public static void main(String[] argStrings){
        T007 t007 = new T007();
        t007.init();
    }

    private void init(){
        Frame frame = new Frame("cn.test013.t_gui.T007");
        frame.setBounds(100,200,600,300);
        frame.setLayout(new FlowLayout());
        Button button = new Button("fuck!!");
        frame.add(button);
        myEvent(frame,button);
        frame.setVisible(true);
    }
    private void myEvent(Frame frame,Button button){
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.out.println("执行关闭事件");
                System.exit(0);
            }
        });
        
        button.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("鼠标进入该组件");
                super.mouseEntered(e);
            }
        });
        
        button.addMouseListener(new MouseAdapter(){
            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("我点点点___"+i++);
                super.mousePressed(e);
            }
        });

//      button.addActionListener(new ActionListener() {
//          @Override
//          public void actionPerformed(ActionEvent e) {
//              System.out.println("按钮执行了退出程序");
//              System.exit(0);
//          }
//      });
        
        button.addMouseListener(new MouseAdapter(){
            @Override
            public void mousePressed(MouseEvent e) {
                if(e.getClickCount() == 2){
                    System.out.println("这是双击");
                }
                //super.mousePressed(e);
            }
        });
        
    } 
}
