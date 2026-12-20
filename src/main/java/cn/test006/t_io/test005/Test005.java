package cn.test006.t_io.test005;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

import cn.utils.CloseStreamUtil;

public class Test005 {
    public static void main(String[] args) throws Exception {
        //test4();
        test11();
    }

    // 演示文件切割
    /*
     * 将一个文件按照指定的大小进行切割。 思路： 1，一个输入流关联源文件。 2，当缓冲的数据满足了指定的大小后，则新建一个目的地进行继续的数据存储。
     * 3，给每一个碎片文件编号。
     */
    private static void test1() throws Exception {
        File file = new File("split1/音乐.f4v");
        FileInputStream is = new FileInputStream(file);
        FileOutputStream os = null;
        byte[] b = new byte[200 * 1024];//200K
        int num = 1;
        int i;
        while((i = is.read(b)) != -1){
            os = new FileOutputStream("split2/音乐" + (num++) + ".f4v");
            os.write(b, 0, i);
            os.flush();
        }
        CloseStreamUtil.closeInputStream(is);
        CloseStreamUtil.closeOutputStream(os);
    }
    
    private static void test11() throws Exception {
        File file = new File("E:/chromeDown/北京飞厦门.mp4");
        FileInputStream is = new FileInputStream(file);
        FileOutputStream os = null;
        byte[] b = new byte[20 * 1024 * 1024];//20MB
        int num = 1;
        int i;
        while((i = is.read(b)) != -1){
            os = new FileOutputStream("E:/chromeDown/北京飞厦门" + (num++) + ".mp4");
            os.write(b, 0, i);
            os.flush();
        }
        CloseStreamUtil.closeInputStream(is);
        CloseStreamUtil.closeOutputStream(os);
    }

    // 将test1()中分割的文件再合并
    private static void test2() throws Exception {
        ArrayList<FileInputStream> al = new ArrayList<FileInputStream>();
        FileInputStream fis = null;
        for (int i = 1; i < 10; i++) {
            fis = new FileInputStream("split2/音乐" + i + ".f4v");
            al.add(fis);
        }

        Enumeration<FileInputStream> en = Collections.enumeration(al);
        SequenceInputStream sis = new SequenceInputStream(en);
        byte[] b = new byte[200 * 1024];
        FileOutputStream fos = new FileOutputStream("split2/xxx.f4v");
        int i;
        while ((i = sis.read(b)) != -1) {
            fos.write(b, 0, i);
        }
        CloseStreamUtil.closeInputStream(fis);
        CloseStreamUtil.closeOutputStream(fos);
    }
    
    //把f.flv分割成多份，每份1MB，保存到d:/cpic/music下
    private static void test3() throws Exception {
        byte[] bytes = new byte[1024];//1KB
        long size = 0;
        int flag=1;
        int i = -1;
        FileInputStream fis = new FileInputStream("d:/cpic/f.flv");
        FileOutputStream fos = null;
        while((i=fis.read(bytes))!=-1){
            if(size%1048576==0){
                fos = new FileOutputStream("d:/cpic/music/f"+flag+".flv");
                flag ++;
            }
            fos.write(bytes,0,i);
            size = size+i;
        }
        CloseStreamUtil.closeInputStream(fis);
        CloseStreamUtil.closeOutputStream(fos);
    }
    
    private static void test4() throws Exception {
        byte[] bytes = new byte[2048];//2KB
        int length = -1;
        List<FileInputStream> fis_list = new ArrayList<>();
        FileInputStream fis = null;
        for(int i=1;i<=16;i++){
            fis = new FileInputStream("d:/cpic/music/f"+i+".flv");
            fis_list.add(fis);
        }
        Enumeration<FileInputStream> ens = Collections.enumeration(fis_list);
        SequenceInputStream sos = new SequenceInputStream(ens);
        FileOutputStream fos = new FileOutputStream("d:/cpic/music/fend.flv");
        while((length = sos.read(bytes))!=-1){
            fos.write(bytes, 0, length);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(sos);
        for(FileInputStream fs : fis_list) {
            CloseStreamUtil.closeInputStream(fs);
        }
    }
    
}
