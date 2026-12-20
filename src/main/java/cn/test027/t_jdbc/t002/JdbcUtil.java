package cn.test027.t_jdbc.t002;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;
import cn.utils.CloseStreamUtil;

public class JdbcUtil {
    private static String className;
    private static String url;
    private static String user;
    private static String password;
    static {
        try {
            InputStream in = JdbcUtil.class.getClassLoader().getResourceAsStream("t027.properties");
            Properties props = new Properties();
            props.load(in);
            System.out.println(props);
            className = props.getProperty("className");
            url = props.getProperty("url");
            user = props.getProperty("user");
            password = props.getProperty("password");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        Class.forName(className);
        return DriverManager.getConnection(url, user, password);
    }

    public static void release(ResultSet rs, Statement st, Connection conn) {
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(st);
        CloseStreamUtil.connectionClose(conn);
    }
}