package cn.test014.t_swing;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingUtilities;

public class T002Dialog extends JDialog {
    private static final long serialVersionUID = 8030392103303735664L;

    private JPanel outer;
    private JLabel one;
    private JPasswordField pw1;

    T002Dialog(JFrame frame) {
        super(frame);
        initGUI();
    }

    private void initGUI() {
        try {
            setTitle("MyTestFrame窗口");

            getContentPane().setLayout(null);

            outer = new JPanel();
            getContentPane().add(outer);
            outer.setBounds(41, 34, 313, 194);
            outer.setBorder(BorderFactory.createTitledBorder("如下所示："));
            outer.setLayout(null);

            one = new JLabel();
            outer.add(one);
            one.setText("请输入：");
            one.setBounds(44, 56, 69, 15);

            pw1 = new JPasswordField();
            outer.add(pw1);
            pw1.setText("");
            pw1.setBounds(119, 52, 133, 22);

            setSize(400, 300);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {

                T002Dialog inst = new T002Dialog(null);
                inst.setResizable(false);
                inst.setLocationRelativeTo(null);
                inst.setVisible(true);
            }
        });
    }
}