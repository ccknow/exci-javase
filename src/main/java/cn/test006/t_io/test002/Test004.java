package cn.test006.t_io.test002;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

import cn.utils.CloseStreamUtil;

public class Test004 {
    public static void main(String[] args) {
        test4();

    }
    
    // 读取一个文件，将内容输出到控制台
    private static void test1(){
        Reader r = null;
        try{
            r = new FileReader("Test001_test2().txt");
            int i;
            while((i = r.read()) != -1){
                System.out.print((char)i);
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            CloseStreamUtil.closeReader(r);
        }
    }

    // 对于大文件，设置一个char[]数组做缓存
    private static void test2() {
        Reader r = null;
        char[] c = new char[1024];
        try {
            r = new FileReader("C:/存放/before1.txt");
            int i;
            while ((i = r.read(c)) != -1) {
                System.out.print(new String(c, 0, i));
            }
        }catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeReader(r);
        }
    }

    // 不要用FileInputStream读取文本文件，这个类用来处理非文本文件的
    private static void test3() {
        InputStream is = null;
        try {
            is = new FileInputStream("Test001_test2().txt");
            int i;
            // 必须要构造一个能装下is文件那样大小的字节流，这是这个类不好的地方
            byte[] b = new byte[is.available()];
            while ((i = is.read(b)) != -1) {
                System.out.print(new String(b));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 改写test3()
    private static void test4() {
        InputStream is = null;
        File f = new File("Test001_test2().txt");
        try {
            is = new FileInputStream(f);
            byte[] b = new byte[is.available()];
            int i;
            while ((i = is.read(b)) != -1) {
                System.out.println(new String(b));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(is);
        }
    }
}
