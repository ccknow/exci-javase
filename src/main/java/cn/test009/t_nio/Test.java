package cn.test009.t_nio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.FileChannel;

import cn.utils.CloseStreamUtil;

public class Test {

    public static void main(String[] args) {
        t3();
    }

    public static void t3() {
        CharBuffer buffer = CharBuffer.allocate(10);
        showBuffer(buffer);
        
        // 设置mark位置为3
        buffer.position(3).mark().position(5);
        showBuffer(buffer);
        
        // reset后，position=mark
        buffer.reset();
        showBuffer(buffer);
    }

    public static void t2() {
        CharBuffer buffer = CharBuffer.allocate(10);

        // buffer的初始状态
        showBuffer(buffer);

        // 存入三个字符后的状态
        buffer.put("abc");
        showBuffer(buffer);

        // flip后的状态
        buffer.flip();
        showBuffer(buffer);

        // 读取两个字符后的状态
        char c1 = buffer.get();
        char c2 = buffer.get();
        System.out.println(c1);
        System.out.println(c2);
        showBuffer(buffer);

        // clear后的状态
        buffer.clear();
        showBuffer(buffer);
    }

    /**
     * 显示buffer的position、limit、capacity和buffer中包含的字符，若字符为0，则替换为'.'
     *
     */
    private static void showBuffer(CharBuffer buffer) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < buffer.limit(); i++) {
            char c = buffer.get(i);
            if (c == 0) {
                c = '.';
            }
            sb.append(c);
        }
        System.out.printf("position=%d, limit=%d, capacity=%d,content=%s\n",
                buffer.position(), buffer.limit(), buffer.capacity(),
                sb.toString());
    }

    // 利用通道完成文件的复制(非直接缓冲区)
    public static void t1() throws Exception {
        long start = System.currentTimeMillis();

        FileInputStream fis = new FileInputStream("g:/1.mp4");
        FileOutputStream fos = new FileOutputStream("g:/2.mp4");

        // 1.获取通道
        FileChannel inChannel = fis.getChannel();
        FileChannel outChannel = fos.getChannel();

        // 2.分配指定大小的缓冲区(非直接缓冲区)单位字节，这是1MB
        ByteBuffer buf = ByteBuffer.allocate(1048576);// 1MB,48毫秒

        // 3.将通道中的数据存入缓冲区中
        while (inChannel.read(buf) != -1) {
            buf.flip();// 切换读取数据的模式
            // 4.将缓冲区中的数据写入通道中
            outChannel.write(buf);
            buf.clear();// 清空缓冲区
            // buf.flip();
        }
        CloseStreamUtil.closeInputStream(fis);
        CloseStreamUtil.closeOutputStream(fos);
        long end = System.currentTimeMillis();
        System.out.println("耗费时间：" + (end - start));// 耗费时间：1094
    }
}
