package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import cn.utils.CloseStreamUtil;

public class T003 {
    //注意：try中出现异常的时候，只是try本代码块中以后的代码不会执行，不会影响其他代码块
    //其他代码块中的语句不受影响，仍然会执行
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Properties info = new Properties();
            info.setProperty("user", "root");
            info.setProperty("password", "sorry");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0515", info);
            stmt = conn.prepareStatement("insert into o(id,product,price) values(?,?,?)");
            stmt.setInt(1, 8);
            stmt.setString(2, "80");
            stmt.setFloat(3, 800f);
            stmt.executeUpdate();
            rs = stmt.executeQuery("select * from o");
            while (rs.next()) {
                System.out.println("-------------------------------");
                System.out.println(rs.getObject("id"));
                System.out.println(rs.getObject("product"));
                System.out.println(rs.getObject("price"));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            // 最后使用的资源最先关闭
            CloseStreamUtil.resultSetClose(rs);
            CloseStreamUtil.statementClose(stmt);
            CloseStreamUtil.connectionClose(conn);
        }
    }
}