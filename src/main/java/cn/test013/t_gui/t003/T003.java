package cn.test013.t_gui.t003;

import javax.swing.JFrame;

public class T003 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("装逼专用……");
        T003Hack hack = new T003Hack();
        frame.add(hack);
        frame.setSize(T003Hack.WIDTH, T003Hack.HEIGHT);
        frame.setUndecorated(true);// 这句注释掉就没有窗口了,也是为了装X
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setAlwaysOnTop(true);
    }
}
