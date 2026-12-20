package cn.test014.t_swing;

import java.awt.Color;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.MenuShortcut;
import java.awt.PopupMenu;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

import javax.swing.JFrame;
import javax.swing.JTextArea;

import org.codehaus.plexus.util.StringUtils;



//创建色彩菜单类ColorMenu
// 官方demo:https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html
class T001ColorMenu extends JFrame implements ActionListener {
    private static final long serialVersionUID = 2931391132714905932L;

    // 声明所需的对象
    MenuBar MenuBar1;
    Menu Menu1;
    MenuItem Item1, Item2, Item3, Item4, Item5, Item6, Item7, Item8;
    JTextArea ta; // 此处使用了swing里的JTextArea
    PopupMenu popupMenu1;
    
    // 主函数
    public static void main(String args[]) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        // 创建对象，自动调用其构造方法
        new T001ColorMenu();

        byte[] b_gbk = "中".getBytes("GBK"); 
        String s_gbk = new String(b_gbk,"GBK"); 
    }

    // 构造方法
    public T001ColorMenu() {
        // 创建声明的对象
        MenuBar1 = new MenuBar();
        Menu1 = new Menu("菜单");
        setMenuBar(MenuBar1);
        MenuBar1.add(Menu1);
        // 创建快捷键和菜单项
        MenuShortcut shortcut1 = new MenuShortcut(KeyEvent.VK_1);
        Item1 = new MenuItem("红色", shortcut1);
        MenuShortcut shortcut2 = new MenuShortcut(KeyEvent.VK_2);
        Item2 = new MenuItem("绿色", shortcut2);
        MenuShortcut shortcut3 = new MenuShortcut(KeyEvent.VK_3);
        Item3 = new MenuItem("蓝色", shortcut3);
        MenuShortcut shortcut4 = new MenuShortcut(KeyEvent.VK_4);
        Item4 = new MenuItem("退出", shortcut4);
        
        // 添加菜单项到菜单
        Menu1.add(Item1);
        Menu1.add(Item2);
        Menu1.add(Item3);
        Menu1.addSeparator();
        Menu1.add(Item4);
        
        // 添加动作事件监听器
        Item1.addActionListener(this);
        Item2.addActionListener(this);
        Item3.addActionListener(this);
        Item4.addActionListener(this);
        
        // 创建文本区的菜单项
        Item5 = new MenuItem("红色");
        Item6 = new MenuItem(custUTF8toGBK("绿色"));
        Item7 = new MenuItem(custUTF8toGBK("蓝色"));
        Item8 = new MenuItem(custUTF8toGBK("退出"));
        
        // 在文本区添加右键菜单
        ta = new JTextArea();
        add(ta);
        popupMenu1 = new PopupMenu();
        ta.add(popupMenu1);
        // 匿名类--添加右键弹出式的菜单的事件
        ta.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getModifiers() == MouseEvent.BUTTON3_MASK)
                    popupMenu1.show(ta, e.getX(), e.getY());
            }
        });
        // 添加菜单项到右键菜单
        popupMenu1.add(Item5);
        popupMenu1.add(Item6);
        popupMenu1.add(Item7);
        popupMenu1.add(Item8);
        // 添加动作事件监听器
        Item5.addActionListener(this);
        Item6.addActionListener(this);
        Item7.addActionListener(this);
        Item8.addActionListener(this);
        // 设置窗口的属性
        setSize(230, 200);
        setTitle("色彩与菜单");
        setVisible(true);
        // 通过屏幕和控件的大小计算控件左上角的位置,使窗体居中
        double scr_width = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        double scr_height = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
        double x1 = (scr_width - getWidth()) / 2;
        double y1 = (scr_height - getHeight()) / 2;
        int x = new Double(x1).intValue();
        int y = new Double(y1).intValue();
        // 设定窗体的左上坐标,使窗体居中
        setLocation(x, y);
        // 窗体的默认关闭方法
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // 动作事件监听器方法
    public void actionPerformed(ActionEvent e) {
        // 点击菜单栏的菜单项时引发的事件
        if (e.getSource() == Item1)
            ta.setBackground(Color.red);
        if (e.getSource() == Item2)
            ta.setBackground(Color.green);
        if (e.getSource() == Item3)
            ta.setBackground(Color.blue);
        if (e.getSource() == Item4)
            System.exit(0);
        // 点击右键的菜单项时引发的事件
        if (e.getSource() == Item5)
            ta.setBackground(Color.red);
        if (e.getSource() == Item6)
            ta.setBackground(Color.green);
        if (e.getSource() == Item7)
            ta.setBackground(Color.blue);
        if (e.getSource() == Item8)
            System.exit(0);
    }

    private String custBytes(String param) {
        if(StringUtils.isEmpty(param)){
            return "";
        }
        String result = "";
        String src = Charset.defaultCharset().name();
        String target = System.getProperty("sun.jnu.encoding");
        byte[] b_gbk;
        try {
            b_gbk = param.getBytes();
            result = new String(b_gbk, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            result = "";
        }
        System.out.println(result);
        return result;
    }
    
    // utf8编码格式转换为gbk
    public static String custUTF8toGBK(String str) {
        if(StringUtils.isEmpty(str)) {
            return "";
        }
        
        byte[] bytes = {};
        try {
            bytes = str.getBytes();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
        
        String result = "";
        try {
            result = new String(bytes, "GBK");
        } catch (Exception e) {
            result = "";
            e.printStackTrace();
        }
        String csn = Charset.defaultCharset().name();
        System.out.println(csn);
        return result;
    }

}