package cn.test006.t_io.test002;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.OutputStream;
import java.io.Writer;
import cn.utils.CloseStreamUtil;

public class Test003 {
    public static void main(String rags[]) {
        // 作为字符流的write方法，自然会有写单个字符，写字符串，写字符数组等功能，不做特别举例
        // 作为字节流的write方法，自然会有写单个字节，写字节数组，不做过多单独举例
        test4();
    }

    // 最简单的IO程序：将字符串保存到文件中
    public static void test1() {
        Writer w = null;
        try {
            // w = new FileWriter("Test001_test1().txt");
            w = new FileWriter("Test001_test1().txt", true);
            String s = "白日依山尽，黄河入海流";
            w.write(s);
            w.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeWriter(w);
        }
    }

    // 构造方法带file对象改写test1()
    public static void test2() {
        File file = new File("Test001_test2().txt");
        String s = System.getProperty("line.separator");//与系统无关的换行符
        Writer w = null;
        try{
            // w = new FileWriter(file);
            w = new FileWriter(file, true);
            w.write("朝辞白帝彩云间" + s);
            w.write("千里江陵一日还" + s);
            w.write("两岸猿声啼不住" + s);
            w.write("轻舟已过万重山" + s);
            w.flush();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            CloseStreamUtil.closeWriter(w);
        }
    }

    // 用字节流去写字符，应在实际项目中避免
    public static void test3() {
        OutputStream os = null;
        String s = System.getProperty("line.separator");
        try {
            os = new FileOutputStream("Test001_test3().txt", true);
            os.write(("锄禾日当午" + s).getBytes());
            os.write(("汗滴禾下土" + s).getBytes());
            os.write(("谁知盘中餐" + s).getBytes());
            os.write(("粒粒皆辛苦" + s).getBytes());
            os.flush();
        }catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeOutputStream(os);
        }
    }

    // 构造方法带file对象改写test4()
    private static void test4() {
        File f = new File("Test001_test4().txt");
        OutputStream os = null;
        String s = System.getProperty("line.separator");
        try {
            os = new FileOutputStream(f, true);
            os.write(("黄河远上白云间" + s).getBytes());
            os.write(("一片孤城万仞山" + s).getBytes());
            os.write(("羌笛何须怨杨柳" + s).getBytes());
            os.write(("春风不度玉门关" + s).getBytes());
        }catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeOutputStream(os);
        }
    }
}
