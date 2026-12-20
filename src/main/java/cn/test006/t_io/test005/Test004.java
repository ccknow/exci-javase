package cn.test006.t_io.test005;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

import cn.utils.CloseStreamUtil;

public class Test004 {
    // 演示序列流
    public static void main(String[] args) throws Exception {
        test2();
    }

    public static void test1() throws Exception {
        FileInputStream fis1 = new FileInputStream("temp/Test001_test1().txt");
        FileInputStream fis2 = new FileInputStream("temp/Test001_test2().txt");
        FileInputStream fis3 = new FileInputStream("temp/Test001_test3().txt");
        FileInputStream fis4 = new FileInputStream("temp/Test001_test4().txt");
        FileInputStream fis5 = new FileInputStream("temp/Test003_test2().txt");
        ArrayList<FileInputStream> al = new ArrayList<FileInputStream>();
        al.add(fis1);
        al.add(fis2);
        al.add(fis3);
        al.add(fis4);
        al.add(fis5);
        System.out.println(al);
        Enumeration<FileInputStream> en = Collections.enumeration(al);
        SequenceInputStream sis = new SequenceInputStream(en);
        FileOutputStream fos = new FileOutputStream("F:/歌曲/铃声/xxx.txt");
        byte[] b = new byte[1024];
        int len;
        while ((len = sis.read(b)) != -1) {
            fos.write(b, 0, len);
            fos.flush();
        }
        CloseStreamUtil.closeInputStream(sis);
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis1);
        CloseStreamUtil.closeInputStream(fis2);
        CloseStreamUtil.closeInputStream(fis3);
        CloseStreamUtil.closeInputStream(fis4);
        CloseStreamUtil.closeInputStream(fis5);
    }

    private static void test2() throws IOException{
        FileInputStream fis1 = new FileInputStream("H:/veight/apple1.flv");
        FileInputStream fis2 = new FileInputStream("H:/veight/apple2.flv");
        List<FileInputStream> fs = new ArrayList<FileInputStream>();
        fs.add(fis1);
        fs.add(fis2);
        Enumeration<FileInputStream> enfis = Collections.enumeration(fs);
        SequenceInputStream sis = new SequenceInputStream(enfis);
        FileOutputStream fos = new FileOutputStream("H:/veight/apple.flv");
        byte[] b = new byte[10240];
        int len=0;
        while((len=sis.read(b))!=-1){
            fos.write(b,0,len);
            fos.flush();
        }
        CloseStreamUtil.closeInputStream(sis);
        CloseStreamUtil.closeOutputStream(fos);
    }
}
