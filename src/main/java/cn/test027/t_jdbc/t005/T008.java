package cn.test027.t_jdbc.t005;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Savepoint;
import java.util.Properties;

import cn.utils.CloseStreamUtil;

/*
 * 数据库事务编程
 */
public class T008 {
    /*
     * create table t6( id int primary key auto_increment, name varchar(40), money
     * float )character set utf8 collate utf8_general_ci;
     * 
     * insert into t6(name,money) values('aaa',1000); insert into t6(name,money)
     * values('bbb',1000); insert into t6(name,money) values('ccc',1000);
     */
    public static void main(String[] args) throws Exception {
        // method1();
        method2();
    }

    public static void method1() throws Exception {
        PreparedStatement stmt = null;
        Connection conn = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Properties info = new Properties();
            info.setProperty("user", "root");
            info.setProperty("password", "sorry");
            // 事务默认是开启的，在每条语句中
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
            // 手工开启事务：
            conn.setAutoCommit(false);// 事务的开始：相当于atart transaction
            stmt = conn.prepareStatement("update t6 set money=money-100 where name='bbb';");
            stmt.executeUpdate();
            stmt = conn.prepareStatement("update t6 set money=money+100 where name='aaa';");
            stmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            conn.rollback();// 当出现异常后，回滚事务
            e.printStackTrace();
        }

        // 最后使用的资源最先关闭
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }

    public static void method2() throws Exception {
        // 文本数据读出
        /*
         * jdbc中与事务有关的方法： conn.setAutoCommit(false) 设置手动开启事务 conn.rollback() 事务回滚
         * ，一般放到catch中，遇到异常时执行 conn.rollback(Savepoint sp)设置事务的回滚点，遇到异常转到回滚点
         * conn.commit();提交事务。一般放在finally中，发生异常后，执行提交事务语句
         */

        PreparedStatement stmt = null;
        Connection conn = null;
        Savepoint sp = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Properties info = new Properties();
            info.setProperty("user", "root");
            info.setProperty("password", "sorry");
            // 事务默认是开启的，在每条语句中
            // 注意，如果让程序在一个事务中，前提是conn必须是同一个
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d0516", info);
            // 手工开启事务：
            conn.setAutoCommit(false);// 事务的开始：相当于atart transaction
            stmt = conn.prepareStatement("update t6 set money=money-100 where name='aaa';");
            stmt.executeUpdate();
            stmt = conn.prepareStatement("update t6 set money=money+100 where name='bbb';");
            stmt.executeUpdate();
            sp = conn.setSavepoint();// 设置回滚点
            stmt = conn.prepareStatement("update t6 set money=money-100 where name='bbb';");
            stmt.executeUpdate(); // 如果在此处发生异常，不应该影响到上面语句的执行
            stmt = conn.prepareStatement("update t6 set money=money+100 where name='ccc';");
            stmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            conn.rollback();// 当出现异常后，回滚事务
            conn.rollback(sp);
            e.printStackTrace();
        } finally {
            conn.commit();
        }
        
        // 最后使用的资源最先关闭
        CloseStreamUtil.statementClose(stmt);
        CloseStreamUtil.connectionClose(conn);
    }
}