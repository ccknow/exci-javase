package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Properties;

import cn.utils.CloseStreamUtil;

public class T005 {
    // 批处理演示：
    /*
     * create table t4( id int, name varchar(100) );
     */
    public static void main(String[] args) throws Exception {
        // method1();
        method2();
    }

    public static void method1() throws Exception {
        // 文本数据读出
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        String sql1 = "insert into t4(id,name) values(1,'111')";
        String sql2 = "insert into t4(id,name) values(2,'222')";
        String sql3 = "insert into t4(id,name) values(3,'333')";
        String sql4 = "delete from t4 where id=1";// 注意：单词要小心拼写错误
        // 批处理的语句不同，使用Statement进行批处理
        // 如果语句相同，只是参数不同，那么使用PreparedStatement
        Statement stmt = conn.createStatement();
        stmt.addBatch(sql1);// 内部维护了一个List，加到List中
        stmt.addBatch(sql2);
        stmt.addBatch(sql3);
        stmt.addBatch(sql4);
        int ii[] = stmt.executeBatch();// 元素是每条语句影响到的行数
        for (int i : ii) {
            System.out.println(i);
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
        String sql = "insert into t4(id,name) values(?,?)";// 注意：?不能用中文，并且不加单引号！！
        // 批处理的语句不同，使用Statement进行批处理
        // 如果语句相同，只是参数不同，那么使用PreparedStatement
        PreparedStatement stmt = conn.prepareStatement(sql);
        for (int i = 1; i <= 100; i++) {
            stmt.setInt(1, i);
            stmt.setString(2, "aaaa" + i);
            stmt.addBatch();
        }
        stmt.executeBatch();
        
        // 最后使用的资源最先关闭
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }
}