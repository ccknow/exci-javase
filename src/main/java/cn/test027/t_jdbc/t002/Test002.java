package cn.test027.t_jdbc.t002;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import org.junit.Assert;
import org.junit.Test;

public class Test002 {
    
    public static void main(String[] args) {
        Test002 t = new Test002();
        t.add();
    }
    
    //@Test
    public void add() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            stmt = conn.createStatement();
            int i = stmt.executeUpdate(
                    "insert into tb_user(name,age,birthday) values('jiba',35,'2031-02-05')");
            Assert.assertEquals(1, i);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            JdbcUtil.release(rs, stmt, conn);
        }
    }
    
    @Test
    public void update() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = JdbcUtil.getConnection();
            stmt = conn.createStatement();
            int i = stmt.executeUpdate("update tb_user set name='张国荣' where id=1");
            Assert.assertEquals(1, i);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            JdbcUtil.release(rs, stmt, conn);
        }
    }

    @Test
    public void queryOne() {

    }

    @Test
    public void queryAll() {

    }

    @Test
    public void delete() {

    }
}
