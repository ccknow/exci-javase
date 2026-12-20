package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import cn.utils.CloseStreamUtil;

public class T002 {
    static {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        // JdbcAdd();
        // JdbcUpdate();
        delete();
    }

    public static void JdbcAdd() throws Exception {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = getConn();
            stmt = conn.createStatement();
            int i = stmt.executeUpdate("insert into o(id,product,price) values(6,'06','600')");
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            close(rs, stmt, conn);
        }
        close(rs, stmt, conn);
    }

    public static void JdbcUpdate() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = getConn();
            stmt = conn.createStatement();
            int i = stmt.executeUpdate("update o set price=700 where price=600");
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            close(rs, stmt, conn);
        }
        close(rs, stmt, conn);
    }

    public static void queryOne() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = getConn();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("select * from o where id =3");
            while (rs.next()) {
                System.out.println(rs.getString("id"));
                System.out.println(rs.getString("product"));
                System.out.println(rs.getString("price"));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            close(rs, stmt, conn);
        }
        close(rs, stmt, conn);
    }

    public static void delete() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = getConn();
            stmt = conn.createStatement();
            int i = stmt.executeUpdate("delete from o where price=700");
            System.out.println(i);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            close(rs, stmt, conn);
        }
        close(rs, stmt, conn);
    }

    public static Connection getConn() throws SQLException {
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0515", info);
        return conn;
    }

    public static void close(ResultSet rs, Statement stmt, Connection conn) {
        // 最后使用的资源最先关闭
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }
}