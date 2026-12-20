package cn.test006.t_io.test003;

import java.io.FileInputStream;
import java.util.Scanner;

import cn.utils.CloseStreamUtil;

public class Test004 {
    public static void main(String[] args) throws Exception {
        t1();
    }
    
    private static void t1() throws Exception {
        FileInputStream inputStream = null;
        String filePath = "";
        Scanner sc = null;
        try {
            inputStream = new FileInputStream(filePath);
            sc = new Scanner(inputStream, "UTF-8");
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println(line);
            }
            // note that Scanner suppresses exceptions
            if (sc != null) {
                throw sc.ioException();
            }
        } finally {
            CloseStreamUtil.closeInputStream(inputStream);
            CloseStreamUtil.autoClose(sc);
        }
    }

}
