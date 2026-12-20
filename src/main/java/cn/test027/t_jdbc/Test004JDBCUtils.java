package cn.test027.t_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import cn.utils.CloseStreamUtil;

public class Test004JDBCUtils {
    private static String driver = "oracle.jdbc.OracleDriver";
    private static String url = "jdbc:oracle:thin:@localhost:1521:orcl";
    private static String user = "exci";
    private static String password = "sorry";

    static {
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void release(Connection conn, Statement st, ResultSet rs) {
        // 不管rs是否被关闭，都希望GC回收
        // 注意，不可以试图通过写代码的方式干预GC回收。
        // 只能通过设置java -Xms100M -Xmx200M的参数来调用GC回收
        // java深入研究就不是jsp或者ssh的编程，而是故障诊断和性能调优
        // 例如在多线程，在几十万行代码中出了故障，判断其位置
        // 例如程序中可能会碰到因为读取大文件而造成效率低下，如何找到是否是正常读文件还是其他原因造成的性能低下。
        // JDK提供了一种工具：ThreadDump，通过这个工具可以找到死锁或者性能瓶颈的地方
        // win:Ctrl+Break键
        // linux:kill -3 pid
        // 通过上面两个命令可以打印出ThreadDump信息
        // 垃圾回收还涉及到堆和栈的问题。课下复习总结
        // 在面试的时候，只要你写上去的东西都明白，就能通过。很多人没通过面试，是由于他做过的东西都没搞明白
        CloseStreamUtil.resultSetClose(rs);
        CloseStreamUtil.statementClose(st);
        CloseStreamUtil.connectionClose(conn);
    }
}
