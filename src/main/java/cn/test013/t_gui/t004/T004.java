package cn.test013.t_gui.t004;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;

public class T004 {
    public static void main(String[] argStrings){
        t1();
    }
    
    public static void t1() {
        Frame frame = new Frame("你好");//只要开启图形化界面，就开启了一个线程
        frame.setSize(500, 300);//横坐标，纵坐标  宽，高
        frame.setLocation(500, 100);//距离屏幕的像素。横，纵
        frame.setLayout(new FlowLayout());//设置布局(流式布局）
        //前两个是坐标值，后两个是宽和高
        //frame.setBounds(int x, int y, int width, int height)

        Button button = new Button("我是一个按钮");//Button不支持汉字排版，因为字符边距太大，按钮显示不下
        //把button加到frame中
        frame.add(button);
        
        //点右上角叉号关闭。事件源：窗体frame
        //将监听器注册到事件源
        T004MyWindowListener mw = new T004MyWindowListener();
        frame.addWindowListener(mw);
    
        frame.setVisible(true);//边界布局。默认的
    }
}
