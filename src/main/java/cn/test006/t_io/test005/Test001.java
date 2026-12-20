package cn.test006.t_io.test005;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

import cn.utils.CloseStreamUtil;
//关键的一章：
public class Test001 {
    public static void main(String args[]) throws Exception {
        test003();
    }

    // 将gbk文本文件按utf-8字符集规律输出
    // 对于英文来讲：GBK和UTF-8所占的字节都一样，对中文来讲，GBK要好，占用的空间小
    private static void test001() {
        FileInputStream fis = null;
        FileOutputStream fos = null;
        try {
            fis = new FileInputStream("temp/GBK.txt");
            InputStreamReader isr = new InputStreamReader(fis, "gbk");
            fos = new FileOutputStream("temp/UTF-8.txt", true);
            OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
            int i;
            char[] ch = new char[1024];
            while ((i = isr.read(ch)) != -1) {
                osw.write(ch, 0, i);
                osw.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(fis);
            CloseStreamUtil.closeOutputStream(fos);
        }
    }

    // 演示从控制台输入数据
    private static void test002() {
        InputStream is = null;
        BufferedReader br = null;
        try {
            is = System.in;
            // 用这个包装1次只能读取一个字符或字符数组
            InputStreamReader isr = new InputStreamReader(is);
            // 再用这个包装1次可以读一行
            br = new BufferedReader(isr);
            String line = null;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                if ("stop".equals(line)) {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeReader(br);
            CloseStreamUtil.closeInputStream(is);
        }
    }

    private static void test003() {
        // 输出系统支持的字符集
        SortedMap<String, Charset> map = Charset.availableCharsets();

        Set<String> keys = map.keySet();

//        for (Iterator<String> iter = set.iterator(); iter.hasNext();) {
//            System.out.println(iter.next());
//        }
        
        for(String key : keys){
            System.out.println(key);
        }

        Set<Map.Entry<String,Charset>> ssss = map.entrySet();
        for(Map.Entry<String,Charset> me :ssss){
            System.out.println(me.getKey()+"-----"+me.getValue());
        }

        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
