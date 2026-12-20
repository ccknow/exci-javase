package cn.test006.t_io.test003;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import cn.utils.CloseStreamUtil;

public class Test002 {
    public static void main(String[] args) throws Exception {
        test001();

    }

    // 用字符流来复制文本
    private static void test001() {
        Reader r = null;
        Writer w = null;
        try {
            r = new FileReader("西游漫注.txt");
            w = new FileWriter("copy_西游漫注.txt", true);
            char[] buffer = new char[4096];
            int i;
            while ((i = r.read(buffer)) != -1) {
                w.write(buffer, 0, i);
                w.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeWriter(w);
            CloseStreamUtil.closeReader(r);
        }

    }
}
