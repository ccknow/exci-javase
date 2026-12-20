package cn.test006.t_io.test005;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.PrintStream;
public class Test002 {
    public static void main(String[] args) throws Exception {
        test2();
    }

    // 第一种写法
    public static void test1() throws Exception {
        // PrintStream 是个特殊的过滤流，它直接和文件打交道
        // System.out默认输出到控制台，但是可以改变输出的位置
        PrintStream ps = System.out;
        // 向控制台打印
        ps.println("ps");
        ps.println(ps);

        // 将打印流的目的地改变
        ps = new PrintStream("temp/PrintStream.txt");//如果找不到则报错，不会自动创建。
        ps.println("ps");
        ps.println(ps);
    }

    // 第二种写法
    public static void test2() throws Exception {
        PrintStream ps = new PrintStream("z_test006_files/temp/PrintStream2.txt");
        System.setOut(ps);
        System.out.println("hahha");
        System.out.println(new Test002());
        InputStream is = new FileInputStream("z_test006_files/temp/T1.ogg");
        
        byte[] temps = new byte[1024];
        int leng = 0;
        while((leng = is.read(temps))!=-1){
            ps.write(temps,0,leng);
        }
    }
}
