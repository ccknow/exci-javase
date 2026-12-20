package cn.test027.t_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import cn.utils.CloseStreamUtil;;

public class Test001 {
    // 第一个jdbc程序
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        /*
         * 把jdbd的jar包创建到对应路径中，并build 1、加载驱动程序并注册驱动driverManger 2、获取与数据库的连接Connection
         * 3、得到代表SQL语句的对象，并发送SQL给数据库Statement 4、如果有查询结果，得到封装了查询结果的对象Result 5、遍历结果
         * 6、释放占用的资源
         */
        // 1、加载驱动程序并注册驱动driverManger
        // 注册驱动，得到数据库的连接
        DriverManager.registerDriver(new com.mysql.jdbc.Driver());
        // 上面的方法不可取，1、严重依赖数据库驱动 导致驱动注册两遍
        // 替代方案：
        // 2、获取与数据库的连接Connection
        // Connection conn =
        // DriverManager.getConnection("jdbc:mysql://localhost:3306/db3","root","sorry");
        // Properties info = new Properties();
        // info.setProperty("User", "root");
        // info.setProperty("password","sorry");
        // Connection conn =
        // DriverManager.getConnection("jdbc:mysql://localhost:3306/db3",info);
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/d01?user=root&password=sorry");
        // 如果此时数据库用的是UTF=8，现在希望用GBK，那么可以在连接的时候使用Connection来修改
        // 不同的数据库不同的，具体看数据库的文档
        Statement statement = conn.createStatement();
        ResultSet ts = statement.executeQuery("select id,name,age,birthday from tb_user");
        /*
         * statement.executeQuery("SQL查询语句DQL");
         * statement.executeUpdate("操作语句DML，或者没有返回值类型的DDL语句也可以"); int 返回语句所影响到的行数
         * statement.execute("任意类型的");boolean 有结果返回true，否则false
         */
        /*
         * ResultSet 结果集 和迭代器差不多
         */

        while (ts.next()) {
            System.out.println("------------------");
            // 如果写到javabean中，要把其转换为所属类型，不能为Object
            System.out.println(ts.getObject("id"));
            System.out.println(ts.getObject("name"));
            System.out.println(ts.getObject("age"));
            System.out.println(ts.getObject("birthday"));
            System.out.println(ts.getObject(1));// 编写框架时候有用
            System.out.println(ts.getObject(2));// 数据库标识从1开始
            System.out.println(ts.getObject(3));
            System.out.println(ts.getObject(4));
        }
        // 最后使用的资源最先关闭
        CloseStreamUtil.resultSetClose(ts);
        CloseStreamUtil.statementClose(statement);
        CloseStreamUtil.connectionClose(conn);
    }
}
