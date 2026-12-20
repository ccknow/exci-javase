package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import com.mysql.jdbc.Statement;
import cn.utils.CloseStreamUtil;

public class T006 {
    // 获取主键的例子：主键的值最好由自己的程序来维护
    /*
     * create table t5( id int primary key auto_increment, name varchar(100) );
     */
    public static void main(String[] args) throws Exception {
        method1();
    }

    public static void method1() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        String sql = "insert into t5(name) values(?)";
        PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        // 获取数据库插入的主键的值
        stmt.setString(1, "111");
        stmt.executeUpdate();
        // 获取数据库生成的主键的值
        ResultSet rs = stmt.getGeneratedKeys();// 一行一列
        if (rs.next()) {
            System.out.println(rs.getInt(1));// 打印第一列
        }
        // 最后使用的资源最先关闭
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }
}
