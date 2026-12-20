package cn.test013.t_gui;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

//键盘事件
public class T008 {
    public static void main(String[] argStrings){
        T008 t008 = new T008();
        t008.init();
    }
    
    private void init(){
        Frame frame = new Frame("cn.test013.t_gui.T008");
        frame.setBounds(300,250,300,220);
        frame.setLayout(new FlowLayout());
        Button button = new Button("Key");
       
        //文本框：
        TextField textField = new TextField(10);//指定文本框初始化为10个字符长度
        frame.add(textField);
        frame.add(button);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
        
        button.addKeyListener(new KeyAdapter(){
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                System.out.println(KeyEvent.getKeyText(e.getKeyCode())+"_______"+e.getKeyChar()+"______"+e.getKeyCode());
                //按住esc，就结束程序：
                if("Escape".equals(KeyEvent.getKeyText(e.getKeyCode()))){
                    System.exit(0);
                }
            }
        });
        
        //组合键   ctrl+enter
        button.addKeyListener(new KeyAdapter(){
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.isControlDown() && e.getKeyCode() == KeyEvent.VK_ENTER){
                    System.out.println("组合键");
                }
            }
        });
        
        textField.addKeyListener(new KeyAdapter() {
            
            
            
        });
        frame.setVisible(true);
    }
}
