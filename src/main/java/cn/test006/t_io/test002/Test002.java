package cn.test006.t_io.test002;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import cn.utils.CloseStreamUtil;

public class Test002 {
    public static void main(String args[]) throws Exception {
        test2();
    }

    // 在硬盘上读取一个文件
    public static void test1() throws Exception {
        InputStream is = new FileInputStream("d:/测试文件.txt");
        byte[] b = new byte[2048];
        int length;
        while ((length = is.read(b)) != -1) {
            String str = new String(b, 0, length, "UTF-8");
            System.out.print(str);
        }
        CloseStreamUtil.closeInputStream(is);
    }

    public static void test2() {
        OutputStream os = null;
        try {
            os = new FileOutputStream("d:/测试文件3.txt");
            String s = "今天有点累";
            byte[] buffer = s.getBytes();
            os.write(buffer);
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            CloseStreamUtil.closeOutputStream(os);
        }
    }
    
    //调用linux命令创建文件
    public static String test3() {
        String path = "touch /home/apps/apache/exci/1.txt";
        
        //判断路径是否存在：
        File f = new File(path);
        try {
            if(!f.exists()){//如果不存在
                Runtime.getRuntime().exec("mkdir -p " + path).destroy();//创建此路径
                f.setWritable(true,false);
                f.setExecutable(true,false);
                f.setReadable(true,false);
                Runtime.getRuntime().exec("touch " + path+"1.txt");//创建文件
                System.getProperty("line.separator");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "end";
    }
}
