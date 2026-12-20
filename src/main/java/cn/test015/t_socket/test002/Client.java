package cn.test015.t_socket.test002;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import cn.utils.CloseStreamUtil;

/**
 * Created by Administrator on 2017/7/26. 客户端
 * BIO的底层实现
 */
public class Client {
    private static final Logger logger = LoggerFactory.getLogger(Client.class);
    public static void main(String[] args) {
        Socket socket = null;
        InputStream is = null;
        BufferedReader br = null;
        PrintWriter pw = null;
        OutputStream os = null;

        try {
            // 1.创建socket用来与服务器端进行通信，发送请求建立连接，指定服务器地址和端口
            socket = new Socket("localhost", 8888);
            logger.info("----------------------");
            // 2.获取输出流用来向服务器端发送登陆的信息
            os = socket.getOutputStream();// 字节输出流
            pw = new PrintWriter(os);// 将输出流包装成打印流
            pw.write("用户名：admin；密码：123");
            pw.flush();
            socket.shutdownOutput();// 关闭输出流
            // 3.获取输入流，用来读取服务器端的响应信息
            is = socket.getInputStream();
            br = new BufferedReader(new InputStreamReader(is));// 添加缓冲
            String info = null;
            while ((info = br.readLine()) != null) {
                logger.info("我是客户端，服务器端说{}",info);
            }
        } catch (Exception e) {
            logger.info("异常啦", e);
        }finally{
            // 4.关闭其他相关资源
            CloseStreamUtil.closeReader(br);
            CloseStreamUtil.closeWriter(pw);
            CloseStreamUtil.closeInputStream(is);
            CloseStreamUtil.closeOutputStream(os);
            CloseStreamUtil.autoClose(socket);
        }
    }
}
