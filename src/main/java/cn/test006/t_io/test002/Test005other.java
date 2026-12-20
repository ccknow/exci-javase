package cn.test006.t_io.test002;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

import cn.utils.CloseStreamUtil;
public class Test005other {
    public static void main(String[] argStrings) throws Exception{
        long start = System.currentTimeMillis();
        t11();
        long end = System.currentTimeMillis();
        System.out.println(System.getProperty("line.separator")+(end-start)+"毫秒");
    }

    private static void t1()throws Exception{
        //System.out.println(System.getProperty("line.separator"));//与系统无关的换行符
        FileWriter fw = null;
        fw = new FileWriter("d:/custlist.txt",true);
        int i=0;
        while(i<50){
            fw.write("你好，hello"+System.getProperty("line.separator"));
            fw.flush();
            i++;
        }
        CloseStreamUtil.closeWriter(fw);
    }

    private static void t2()throws Exception{
        FileReader fr = null;
        fr = new FileReader("d:/custlist.txt");
        int i = -1;
        while((i=fr.read())!=-1){
            System.out.print((char)i);
        }
        CloseStreamUtil.closeReader(fr);
    }
    
    private static void t3() throws IOException{
        FileReader fr = new FileReader("D:/cpic/西游漫注.txt");
        char[] buffer = new char[1024];
        int i = -1;
        while((i=fr.read(buffer))!=-1){
            System.out.print(new String(buffer,0,i));
        }
        CloseStreamUtil.closeReader(fr);
    }
    
    private static void t4() throws IOException{
        FileReader fr = new FileReader("D:/cpic/西游漫注.txt");
        FileWriter fw = new FileWriter("D:/cpic/copy西游漫注.txt");
        char[] buffer = new char[1024];
        int number=0;
        int i = -1;
        while((i=fr.read(buffer))!=-1){
            number = number +i;
            fw.write(buffer,0,i);
            fw.flush();
        }
        System.out.println(number);
        CloseStreamUtil.closeWriter(fw);
        CloseStreamUtil.closeReader(fr);
    }

    private static void t5() throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("D:/cpic/西游漫注.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("D:/cpic/copy西游漫注.txt"));
        String line = null;
        while((line=br.readLine())!=null){
            bw.write(line);
            bw.flush();
            bw.newLine();
        }
        CloseStreamUtil.closeWriter(bw);
        CloseStreamUtil.closeReader(br);
    }
    
    private static void t6() throws IOException{
        LineNumberReader lnr = new LineNumberReader(new FileReader("D:/cpic/西游漫注.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("D:/cpic/copy西游漫注.txt"));
        String line = null;
        //设置起始点number，行号为number+1开始
        lnr.setLineNumber(0);
        while((line = lnr.readLine())!=null){
            bw.write(lnr.getLineNumber()+" :"+line);
            bw.newLine();
            bw.flush();
        }
        CloseStreamUtil.closeWriter(bw);
        CloseStreamUtil.closeReader(lnr);
    }
    
    private static void t7() throws IOException{
        FileOutputStream fos = new FileOutputStream("D:/cpic/outputstream.txt");
        int i =0;
        while(i<5){
            fos.write("你好".getBytes());
            fos.write((System.getProperty("line.separator")).getBytes());
            i++;
        }
        CloseStreamUtil.closeOutputStream(fos);
    }
    
    private static void t8()throws IOException{
        FileInputStream fis = new FileInputStream("D:/cpic/rowkeylist.txt");
        FileOutputStream fos = new FileOutputStream("D:/cpic/copy_rowkeylist.txt");
        //System.out.print(fis.available());
        byte[] bytes = new byte[40];
        int i = 0;
        while((i=fis.read(bytes))!=-1){
            fos.write(bytes,0,i);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis);
    }

    private static void t9()throws IOException{
        FileInputStream fis = new FileInputStream("D:/cpic/20151216.jpg");
        FileOutputStream fos = new FileOutputStream("D:/cpic/copy20151216.jpg");
        int i =-1;
        byte[] bytes = new byte[1024];
        while((i=fis.read(bytes))!=-1){
            fos.write(bytes,0,i);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis);
    }
    
    private static void t10()throws IOException{
        InputStream in = System.in;
        int i = in.read();
        int i1 = in.read();
        int i2 = in.read();
        System.out.println(i);
        System.out.println(i1);
        System.out.println(i2);
    }
    
    
    ///////////////////////////////////////////////////////////////
    //将文件内容由utf-8编码转换为gbk编码，保存到另一个文件
    private static void t11() throws IOException{
        char[] chars = new char[1024];
        int i = -1;
        InputStreamReader isr = new InputStreamReader(new FileInputStream("d:/cpic/chinese.txt"),"gbk");
        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("d:/cpic/chinese_charset.txt"),"utf-8");
        while((i=isr.read(chars))!=-1){
            //System.out.print(new String(chars,0,i));
            osw.write(chars, 0, i);
        }
        CloseStreamUtil.closeWriter(osw);
        CloseStreamUtil.closeReader(isr);
    }
    
    private static void t12() throws IOException{
        String charSet = Charset.defaultCharset().displayName();//Java 虚拟机的默认 字符集。
        System.out.println(charSet);
        String love_string = "今天星期三";
        ByteBuffer bb1 = ByteBuffer.wrap(love_string.getBytes("UTF-8"));
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
