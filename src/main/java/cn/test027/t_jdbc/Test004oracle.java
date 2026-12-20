package cn.test027.t_jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import oracle.jdbc.OracleTypes;

public class Test004oracle {
    
    public static void main(String args[]) {
        t1();
    }
    
    public static void t1() {
        Test004oracle tOracle = new Test004oracle();
        tOracle.testProcedure();
        tOracle.testFunction();
    }
    
    // 调用存储过程
    /*
     * create or replace procedure queryEmpInfo( eno in number, pename out varchar2,
     * psal out number, pjob out varchar2)
     */
    public void testProcedure() {
        // 调用存储过程的格式：{call <procedure-name>[(<arg1>,<arg2>, ...)]}
        String sql = "{call queryEmpInfo(?,?,?,?)}";
        Connection conn = null;
        CallableStatement cast = null;
        try {
            conn = Test004JDBCUtils.getConnection();
            cast = conn.prepareCall(sql);
            // 对于in参数，赋值
            cast.setInt(1, 7839);
            // 对于out参数，声明,需要告诉他参数类型
            cast.registerOutParameter(2, OracleTypes.VARCHAR);
            cast.registerOutParameter(3, OracleTypes.NUMBER);
            cast.registerOutParameter(4, OracleTypes.VARCHAR);

            // 执行
            cast.execute();

            // 取出结果
            String name = cast.getString(2);
            double sal = cast.getDouble(3);
            String job = cast.getString(4);

            System.out.println("name=" + name);
            System.out.println("sal=" + sal);
            System.out.println("job=" + job);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Test004JDBCUtils.release(conn, cast, null);
        }
    }

    // 调用存储函数
    /*
     * create or replace function queryEmpIncome(eno in number) return number
     */
    public void testFunction() {
        // 调用存储函数的格式：{?= call <procedure-name>[(<arg1>,<arg2>, ...)]}
        String sql = "{?=call queryEmp(?)}";
        // sql语句第一个？是返回值，对于存储函数的返回值，把它看成输出参数。第二个？是输入参数。
        Connection conn = null;
        CallableStatement cast = null;
        try {
            conn = Test004JDBCUtils.getConnection();
            cast = conn.prepareCall(sql);
            // 对于out参数，声明,需要告诉他参数类型
            cast.registerOutParameter(1, OracleTypes.NUMBER);
            // 对于in参数，赋值
            cast.setInt(2, 7839);
            // 执行
            cast.execute();
            // 取出结果
            double income = cast.getDouble(1);
            System.out.println("income=" + income);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Test004JDBCUtils.release(conn, cast, null);
        }
    }

    // 思考，如果out参数太多，那么如何去做？
    // 返回值是一个集合，那么就在out参数中使用光标，光标不是基本类型
    // 在out参数中使用集合，要用到包和包体，他们是两个数据库对象
    public void test() {

    }
}
