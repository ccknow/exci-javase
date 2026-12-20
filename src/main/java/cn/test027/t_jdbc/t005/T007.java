package cn.test027.t_jdbc.t005;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Properties;
import cn.utils.CloseStreamUtil;

public class T007 {
    // 如何调用存储过程
    /*
     * 学习关键：会调用存储过程即可 用字符串welcome----与传入的参数进行连接后返回 需要用到CallableStatement接口 delimiter
     * $$ create procedure demoSp(IN inputParam VARCHAR(255),INOUT inOutParam
     * varchar(255)) BEGIN SELECT CONCAT('welcome----',inputParam) into inOutParam;
     * END $$ delimiter ;
     */
    public static void main(String[] args) throws Exception {
        method();
    }

    public static void method() throws Exception {
        // 文本数据读出
        Class.forName("com.mysql.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("user", "root");
        info.setProperty("password", "sorry");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
        CallableStatement stmt = conn.prepareCall("{call demoSp(?,?)}");
        // 存储过程的输入参数，给值即可，输出参数，要告诉他参数的类型
        stmt.setString(1, "to beijing");
        stmt.registerOutParameter(2, Types.VARCHAR);
        // 获取数据库插入的主键的值
        stmt.execute();// 执行存储过程的调用
        String value = stmt.getString(2);
        System.out.println(value);
        
        // 最后使用的资源最先关闭
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
        // 结果：welcome----to beijing
    }
}