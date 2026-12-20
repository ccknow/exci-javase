package cn.test014.t_swing;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class T003JPanel extends JFrame{
    private static final long serialVersionUID = -4979784716542665255L;
    private JPanel contentPane;

    public static void main(String[] args) {
        t1();
    }
    
    public static void t1() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    T003JPanel frame = new T003JPanel();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public T003JPanel() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);
    }
}
