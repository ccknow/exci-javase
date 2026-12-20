package cn.test006.t_io.test005;

import java.io.BufferedReader;
import java.io.Console;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;

public class Test003 {
    public static void main(String[] args) throws Exception {
        // 演示System.in 标准输入流，源设备默认是控制台，可以自己更换源设备
        test5();
    }

    // 从控制台输入
    private static void test1() throws Exception {
        InputStream is = System.in;
        InputStreamReader isr = new InputStreamReader(is);
        BufferedReader br = new BufferedReader(isr);
        // 将在键盘输入的数据存放到SystemIn.txt文件中
        PrintWriter pw = new PrintWriter("SystemIn.txt");
        String line = null;
        while ((line = br.readLine()) != null) {
            if ("0".equals(line))
                break;
            pw.write(line);
            pw.flush();
        }
    }

    // 改变默认的控制台输入：
    private static void test2() throws Exception {
        InputStream is = new FileInputStream("temp/西游漫注.txt");
        // 将输入源改变为文件
        System.setIn(is);

        OutputStream os = new FileOutputStream("SystemIn2.txt");
        byte[] b = new byte[1024];
        int i;
        while((i = is.read(b)) != -1){
            // 将结果打印在一个新文件中
            os.write(b, 0, i);
            os.flush();
        }
    }

    // 第二种写法
    private static void test3() throws Exception {
        InputStream is = System.in;
        is = new FileInputStream("temp/西游漫注.txt");

        OutputStream os = new FileOutputStream("SystemIn2.txt");
        byte[] b = new byte[1024];
        int i;
        while ((i = is.read(b)) != -1) {
            // 将结果打印在一个新文件中
            os.write(b, 0, i);
            os.flush();
        }
    }
    
    private static void test4() throws Exception {
        PrintStream ps = new PrintStream("");
        PrintWriter pw = new PrintWriter("");
        
        
    }
    
    
    //http://www.cnblogs.com/ChrisWang/archive/2009/11/25/1610112.html
    /*
     * (3)JDK 1.6（利用java.io.Console进行读取）
        JDK6中提供了java.io.Console类专用来访问基于字符的控制台设备. 
你的程序如果要与Windows下的cmd或者Linux下的Terminal交互,就可以用Console类代劳.（类似System.in和System.out） 
但我们不总是能得到可用的Console, 一个JVM是否有可用的Console依赖于底层平台和JVM如何被调用. 
如果JVM是在交互式命令行(比如Windows的cmd)中启动的,并且输入输出没有重定向到另外的地方,那么就可以得到一个可用的Console实例。
在使用 IDE 的情况下，是无法获取到Console实例的，原因在于在 IDE 的环境下，重新定向了标准输入和输出流，也是就是将系统控制台上的输入输出重定向到了 IDE 的控制台中
     * 
     */
    private static void test5() throws Exception {
        Console console = System.console();
        if (console == null) {
            throw new IllegalStateException("Console is not available!");
        }
        
        
        
    }
}
