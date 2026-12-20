package cn.test027.t_jdbc.t005;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import cn.utils.CloseStreamUtil;

public class T004 {
    /*
     * 建立一个表 存储文本文件 create table t1( id int primary key, content longtext )
     */
    /*
     * 建立一个表 ，存储二进制文件 create table t2( id int primary key, content longblob );
     */
    public static void main(String[] args) throws Exception {
        // 大文本的存储
        // method1(); 文本数据存入
        // method2(); 文本数据读出
        // 二进制数据的存取
        // method3();
        method4();
    }

    public static void method1() throws Exception {
        // 文本数据存入
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        PreparedStatement stmt = conn.prepareStatement("insert into t1(id,content) values(?,?)");
        stmt.setInt(1, 1);
        // 注意：大数据要使用流的形式
        File file = new File("d:/demo.txt");
        Reader reader = new FileReader(file);
        stmt.setCharacterStream(2, reader, (int) file.length());
        // 不能使用long的参数，因为mysql没有支持long长度的数据，没有实现这个方法，所以用int强转
        int i = stmt.executeUpdate();
        if (i > 0) {
            System.out.println("插入成功！");
        }
        // 最后使用的资源最先关闭
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }

    public static void method2() throws Exception {
        // 文本数据读出
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        PreparedStatement stmt = conn.prepareStatement("select * from t1 where id=?");
        stmt.setInt(1, 1);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            Reader reader = rs.getCharacterStream("content");
            Writer writer = new FileWriter("e:/demo.txt");
            char c[] = new char[1024];
            int len = -1;
            while ((len = reader.read(c)) != -1) {
                writer.write(c, 0, len);
            }
            CloseStreamUtil.closeReader(reader);
            CloseStreamUtil.closeWriter(writer);
        }
        // 最后使用的资源最先关闭
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }

    public static void method3() throws Exception {
        // 二进制数据存储
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        PreparedStatement stmt = conn.prepareStatement("insert into t2(id,content) values(?,?)");
        stmt.setInt(1, 1);
        // 注意：大数据要使用流的形式
        InputStream in = new FileInputStream("d:/demo.jpg");
        stmt.setBinaryStream(2, in, in.available());
        // 不能使用long的参数，因为mysql没有支持long长度的数据，没有实现这个方法，所以用int强转
        int i = stmt.executeUpdate();
        if (i > 0) {
            System.out.println("插入成功！");
        }
        
        // 最后使用的资源最先关闭
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }

    public static void method4() throws Exception {
        // 文本数据读出
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        PreparedStatement stmt = conn.prepareStatement("select * from t1 where id=?");
        stmt.setInt(1, 1);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            InputStream in = rs.getBinaryStream("content");
            OutputStream out = new FileOutputStream("e:/demo.jpg");
            byte b[] = new byte[1024];
            int len = -1;
            while ((len = in.read(b)) != -1) {
                out.write(b, 0, len);
            }
            CloseStreamUtil.closeInputStream(in);
            CloseStreamUtil.closeOutputStream(out);
        }
        // 最后使用的资源最先关闭
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }
}