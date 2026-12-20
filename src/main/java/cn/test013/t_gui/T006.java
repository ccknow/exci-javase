package cn.test013.t_gui;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class T006 {
    //点击按钮关闭窗体，此例按钮时事件源
    Frame frame = null;
    Button button = null;
    
    public static void main(String[] argStrings){
        T006 t006 = new T006();
        t006.init();
    }

    private void init(){
        frame = new Frame("cn.test013.t_gui.T006");
        frame.setBounds(100,200,600,300);
        frame.setLayout(new FlowLayout());
        button = new Button("close");
        //适配器出现的原因：方便创建监听器对象。因为监听器可能有很多未实现的空方法。（其本身可能是接口或抽象类）
        //api中的适配器（适配器一般都是api中已经写好的普通类，可以new对象的）已经实现了这些空方法，只是没写具体事件实现过程
        //开发者直接new这些适配器，然后覆盖我们需要的空方法即可实现事件
        //几乎所有的listener都有适配器，只要接口方法超过3个的。
        //注意方法的单词，有规律
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("按钮执行了退出程序");
                System.exit(0);
            }
        });
        frame.add(button);
        frame.setVisible(true);
    }
    
    
}
