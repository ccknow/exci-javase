package cn.test009.t_nio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import cn.utils.CloseStreamUtil;

public class Test002Channel {
    public static void main(String[] args) {
        test2();
    }
    /*
        通道：由java.nio.channels包定义。 
        Channel表示IO源与目标打开的连接。 
        Channel类似于传统的“流”。但其自身不能直接访问数据，Channel只能与Buffer进行交互。



     */
    /*
     * 一、通道(Channel):用于源节点与目标节点的连接。在java NIO中负责缓冲区中数据的传输。Channel本身不存储数据，需要配合缓冲区进行传输。
     * 
     * 二、通道的主要实现类
     *    java.nio.channels.Channel 接口：
     *        |--FileChannel：用于读取、写入、映射和操作文件的通道。
     *        |--SocketChannel：通过 TCP 读写网络中的数据。
     *        |--ServerSocketChannel：可以监听新进来的 TCP 连接，对每一个新进来的连接都会创建一个 SocketChannel。
     *        |--DatagramChannel：通过 UDP 读写网络中的数据通道。
     *        
     * 三、获取通道
     * 1.java针对支持通道的类提供了getChannel()方法
     *      本地IO：
     *      FileInputStream/FileOutputStream
     *      RandomAccessFile
     *      
     *      网络IO：
     *      Socket
     *      ServerSocket
     *      DatagramSocket
     *      
     * 2.在JDK 1.7 中的NIO.2 针对各个通道提供了静态方法 open()
     * 3.在JDK 1.7 中的NIO.2 的Files工具类的newByteChannel()
     * 
     * 四、通道之间的数据传输
     * transferFrom()
     * transferTo()
     * 
     * 五、分散(Scatter)与聚集(Gather)
     * 分散读取（Scattering Reads）：将通道中的数据分散到多个缓冲区中
     * 聚集写入（Gathering Writes）：将多个缓冲区中的数据聚集到通道中
     * 
     * 六、字符集：Charset
     * 编码：字符串-》字符数组
     * 解码：字符数组-》字符串
     * 原文：https://blog.csdn.net/zxm1306192988/article/details/60581173 
     */


    // 利用通道完成文件的复制(非直接缓冲区)
    public static void test1() {
        long start = System.currentTimeMillis();

        FileInputStream fis = null;
        FileOutputStream fos = null;

        FileChannel inChannel = null;
        FileChannel outChannel = null;
        try {
            fis = new FileInputStream("g:/1.mp4");
            fos = new FileOutputStream("g:/2.mp4");

            // 1.获取通道
            inChannel = fis.getChannel();
            outChannel = fos.getChannel();

            // 2.分配指定大小的缓冲区(非直接缓冲区)
            // ByteBuffer buf = ByteBuffer.allocate(1024);//52MB,410毫秒
            ByteBuffer buf = ByteBuffer.allocate(1048576);// 52MB,48毫秒

            // 3.将通道中的数据存入缓冲区中
            while (inChannel.read(buf) != -1) {
                buf.flip();// 切换读取数据的模式
                // 4.将缓冲区中的数据写入通道中
                outChannel.write(buf);
                buf.clear();// 清空缓冲区
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(fis);
            CloseStreamUtil.closeOutputStream(fos);
            CloseStreamUtil.autoClose(outChannel);
            CloseStreamUtil.autoClose(inChannel);
        }
        long end = System.currentTimeMillis();
        System.out.println("耗费时间：" + (end - start));// 耗费时间：1094
    }

    // 使用直接缓冲区完成文件的复制(内存映射文件)
    public static void test2() {
        long start = System.currentTimeMillis();

        FileChannel inChannel = null;
        FileChannel outChannel = null;
        try {
            inChannel = FileChannel.open(Paths.get("g:/1.mp4"),StandardOpenOption.READ);
            outChannel = FileChannel.open(Paths.get("g:/1.mp4"),StandardOpenOption.WRITE, StandardOpenOption.READ,StandardOpenOption.CREATE);

            // 内存映射文件
            MappedByteBuffer inMappedBuf = inChannel.map(MapMode.READ_ONLY, 0,inChannel.size());
            MappedByteBuffer outMappedBuf = outChannel.map(MapMode.READ_WRITE,0, inChannel.size());

            // 直接对缓冲区进行数据的读写操作
            byte[] dst = new byte[inMappedBuf.limit()];
            inMappedBuf.get(dst);
            outMappedBuf.put(dst);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.autoClose(outChannel);
            CloseStreamUtil.autoClose(inChannel);
        }

        long end = System.currentTimeMillis();
        System.out.println("耗费的时间为：" + (end - start));// 耗费的时间为：64毫秒
    }
    
    public static void test3() {
        long start = System.currentTimeMillis();

        FileChannel inChannel = null;
        FileChannel outChannel = null;
        try {
            inChannel = FileChannel.open(Paths.get("d:/1.avi"),StandardOpenOption.READ);
            outChannel = FileChannel.open(Paths.get("d:/2.avi"),StandardOpenOption.WRITE, StandardOpenOption.READ,StandardOpenOption.CREATE);
            inChannel.transferTo(0, inChannel.size(), outChannel);
            outChannel.transferFrom(inChannel, 0, inChannel.size());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.autoClose(outChannel);
            CloseStreamUtil.autoClose(inChannel);
        }
        long end = System.currentTimeMillis();
        System.out.println("耗费的时间为：" + (end - start));// 耗费的时间为：147
    }
    
    
}
