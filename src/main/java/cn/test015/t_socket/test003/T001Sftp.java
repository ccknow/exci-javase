package cn.test015.t_socket.test003;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Properties;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import cn.utils.CloseStreamUtil;

public class T001Sftp {
    
    public static void main(String[] args) throws Exception {
        t2();
    }
    
    public static void t2() throws Exception {
        T001Sftp sf = new T001Sftp();
        String host = "192.168.56.101";
        int port = 22;
        String username = "root";
        String password = "hadoop";
        String directory = "/home/apps";
        String targetPath = "/home/apps/sjzmd.mp4";
        
        sf.downloadFile(host, port, username, password, targetPath);
    
    }
    
    public static void t1() throws Exception {
        T001Sftp sf = new T001Sftp();
        String host = "192.168.56.101";
        int port = 22;
        String username = "root";
        String password = "hadoop";
        String directory = "/home/apps";
        String uploadFile = "E:/chromeDown/【世界那么大还是遇见你】缅甸版.mp4";
        ChannelSftp sftp = sf.connect(host, port, username, password);
        System.out.println(sftp);
        //System.err.println(sftp.getHome());
        directory = "/home/apps";
        File file = new File(uploadFile);
        if (!file.exists()) {
            throw new RuntimeException("文件不存在");
        }
        System.out.println(file.getAbsolutePath());
        sf.upload(directory, uploadFile, sftp);
        try {
            sftp.cd(directory);
            sftp.mkdir("ss");
            System.out.println("finished");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 连接sftp服务器
     * 
     * @param sftpIp       主机
     * @param sftpPort     端口
     * @param sftpUsername 用户名
     * @param sftpPassword 密码
     */
    public ChannelSftp connect(String sftpIp, int sftpPort, String sftpUsername, String sftpPassword) {
        ChannelSftp sftp = null;
        try {
            JSch jsch = new JSch();
            jsch.getSession(sftpUsername, sftpIp, sftpPort);
            Session sshSession = jsch.getSession(sftpUsername, sftpIp, sftpPort);
            System.out.println("Session created.");
            sshSession.setPassword(sftpPassword);
            Properties sshConfig = new Properties();
            sshConfig.put("StrictHostKeyChecking", "no");
            sshSession.setConfig(sshConfig);
            sshSession.connect();
            System.out.println("Session connected.");
            System.out.println("Opening Channel.");
            Channel channel = sshSession.openChannel("sftp");
            channel.connect();
            sftp = (ChannelSftp) channel;
            System.out.println("Connected to " + sftpIp + ".");
        } catch (Exception e) {

        }
        return sftp;
    }

    /**
     * 上传文件
     * 
     * @param directory  上传的目录
     * @param uploadFile 要上传的文件 上传的是文件路径
     * @throws SftpException
     * @throws FileNotFoundException
     */
    public void upload(String directory, String uploadFile, ChannelSftp sftp)
            throws SftpException, FileNotFoundException {
        try {
            sftp.cd(directory);
        } catch (Exception e) {
            sftp.mkdir(directory);
            sftp.cd(directory);
        }
        File file = new File(uploadFile);
        sftp.put(new FileInputStream(file), file.getName());
    }
    
    public void downloadFile(String sftpIp, int sftpPort, String sftpUsername, String sftpPassword, String targetPath) throws Exception {
        ChannelSftp sftp = this.connect(sftpIp, sftpPort, sftpUsername, sftpPassword);
        OutputStream outputStream = null;
        try {
            File file = new File(targetPath.substring(targetPath.lastIndexOf("/") + 1));
            System.err.println(file.getAbsolutePath());
            outputStream = new FileOutputStream(file);
            sftp.get(targetPath, outputStream);
        } catch (Exception e) {
             e.printStackTrace();
        } finally {
            CloseStreamUtil.closeOutputStream(outputStream);
            this.disconnect(sftp);
        }
    }

    /**
     * 关闭连接
     * @param sftp
     */
    private void disconnect(ChannelSftp sftp) {
        try {
            if (sftp != null) {
                if (sftp.isConnected()) {
                    sftp.disconnect();
                } else if (sftp.isClosed()) {
                    System.out.println("sftp is closed already");
                }
                if (null != sftp.getSession()) {
                    sftp.getSession().disconnect();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

}
