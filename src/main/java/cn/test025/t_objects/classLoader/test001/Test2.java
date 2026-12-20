package cn.test025.t_objects.classLoader.test001;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import cn.utils.CloseStreamUtil;

public class Test2 {
    public static void main(String[] args) throws Exception {
        test1();

    }

    private static void test1() throws Exception {
        InputStream in = Test2.class.getClassLoader().getResourceAsStream("z_test006_files/temp/psb.jpg");
        byte[] b = new byte[1024];
        OutputStream os = new FileOutputStream("c:/c.jpg");
        int i;
        while ((i = in.read(b)) != -1) {
            os.write(b, 0, i);
            os.flush();
        }
        CloseStreamUtil.closeInputStream(in);
        CloseStreamUtil.closeOutputStream(os);
    }
}
