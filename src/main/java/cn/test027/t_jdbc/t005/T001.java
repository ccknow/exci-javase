package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import cn.utils.CloseStreamUtil;

public class T001 {
    /*
     * insert into o(id,product,price) values(1,'dianshi',900); insert into
     * o(id,product,price) values(2,'xiyiji',100); insert into o(id,product,price)
     * values(3,'xiyifen',90); insert into o(id,product,price) values(4,'juzi',9);
     * insert into o(id,product,price) values(5,'xiyifen',90);
     */
    // 查询所有的记录打印到控制台上
    public static void main(String[] args) throws Exception {
        method1();
        method2();
    }

    public static void method1() throws Exception {
//      JDBC编码的步骤 
//      准备：把数据库的驱动加入到构建路径中
//      1、加载驱动程序并注册驱动 DriverManager
        DriverManager.registerDriver(new com.mysql.jdbc.Driver());
//      2、获取与数据库的连接 Connection
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0515", "root", "sorry");
//      Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/d0515?user=root&password=sorry&useUnicode=true&characterEncoding=utf-8"); 
//      3、得到代表SQL语句的对象，并发送SQL给数据库 Statement
        Statement stmt = conn.createStatement();
//      4、如果有查询结果，得到封装了查询结果的对象 ResultSet
        // 其实是得到了一个指针，默认指向了第一条结果的前面。不是第一条
        ResultSet rs = stmt.executeQuery("select * from o");
//      5、遍历结果,每一列对应的类型都是Object类型的
        while (rs.next()) {
            System.out.println("---------------------------");
            System.out.println(rs.getObject("id"));
            System.out.println(rs.getObject("product"));
            System.out.println(rs.getObject("price"));
        }
//      6、释放占用的资源 原则：最后使用的资源先关闭
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }

    public static void method2() throws Exception {
//      JDBC编码的步骤 
//      准备：把数据库的驱动加入到构建路径中
//      1、加载驱动程序并注册驱动 DriverManager
        Class.forName("com.mysql.jdbc.Driver");
//      2、获取与数据库的连接 Connection
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0515", info);
//      Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/d0515?user=root&password=sorry&useUnicode=true&characterEncoding=utf-8"); 
//      3、得到代表SQL语句的对象，并发送SQL语句给数据库 Statement
        Statement stmt = conn.createStatement();
//      4、如果有查询结果，得到封装了查询结果的对象 ResultSet
        // 其实是得到了一个指针，默认指向了第一条结果的前面。不是第一条
        ResultSet rs = stmt.executeQuery("select * from o");
//      5、遍历结果,每一列对应的类型都是Object类型的
        while (rs.next()) {
            System.out.println("---------------------------");
            System.out.println(rs.getObject("id"));
            System.out.println(rs.getObject("product"));
            System.out.println(rs.getObject("price"));
        }
//      6、释放占用的资源 原则：最后使用的资源先关闭
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }
}
