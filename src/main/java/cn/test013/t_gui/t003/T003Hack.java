package cn.test013.t_gui.t003;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.swing.JPanel;

public class T003Hack extends JPanel {
    private static final long serialVersionUID = 1L;
    public final static int WIDTH = 1920;// 改窗口大小,最好和桌面分辨率一样,装B才能到极致
    public final static int HEIGHT = 1110;
    public final static int LENGTH = 50;
    private List<T003Colorful> c = new ArrayList<T003Colorful>();
    private Random r = new Random();

    public T003Hack() {
        for (int i = 0; i < LENGTH; i++) {
            int x = i * LENGTH + 12;
            int speed = r.nextInt(4) + 6;// 改数字下落的速度
            T003Colorful o = new T003Colorful(x, speed);
            c.add(o);
        }
        new Thread(new PaintThread()).start();
    }

    private class PaintThread implements Runnable {// 主要用来画图的线程
        public void run() {
            while (true) {
                repaint();
                try {
                    Thread.sleep(1000 / 24);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void paint(Graphics g) {
        g.setColor(Color.black);
        g.fillRect(0, 0, T003Hack.WIDTH, T003Hack.WIDTH);
        Iterator<T003Colorful> it = c.iterator();
        while (it.hasNext()) {
            T003Colorful o = it.next();
            o.draw(g);
        }
    }
}