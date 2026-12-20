package cn.test015.t_socket.test001;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;

import cn.utils.CloseStreamUtil;
public class Test001_send {
    public static void main(String[] argsStrings) throws IOException{
        ip();
        sendSocket();
    }

    private static void ip() throws UnknownHostException{
        //192.168.0.110    JTTLL-1QKF31G
        InetAddress address = InetAddress.getByName("192.168.0.110");//可以为IP或主机名
        System.out.println(address.getHostName());//主机名
        System.out.println(address.getHostAddress());//ip
    }

    private static void sendSocket() throws IOException{
        DatagramSocket ds = new DatagramSocket();
        byte[] bytes = "北京欢迎你".getBytes();
        int leng = bytes.length;
        InetAddress ia = InetAddress.getByName("192.168.0.110");
        DatagramPacket dp = new DatagramPacket(bytes,leng,ia,10086);
        ds.send(dp);
        CloseStreamUtil.autoClose(ds);
    }
}
