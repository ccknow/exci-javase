package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.LinkedList;
import java.util.List;

public class T009 {
    // 数据库连接池原理：

    public static void main(String[] args) {

    }

    static {
        final List<Connection> pool = new LinkedList<Connection>();// 存储连接的池
        try {
            Class.forName("com.mysql.jdbc.Driver");
            for (int i = 0; i < 10; i++) {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", "root", "sorry");
                pool.add(conn);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
