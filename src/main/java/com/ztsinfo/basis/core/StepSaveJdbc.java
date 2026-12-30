package com.ztsinfo.basis.core;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import oracle.sql.CLOB;

public class StepSaveJdbc{

	public int updateDzya(String step,String guid,Connection Conn){

		ResultSet rs = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2=null;
		try {
			Conn.setAutoCommit(false);
			String selectSql = "select t_step  from  sz_dzya  where guid = '"+guid+"' for update";		
			pstmt=Conn.prepareStatement(selectSql);		

			String emptyClobSql="update sz_dzya  set t_step=empty_clob() where guid='"+guid+"'";	
			pstmt2=Conn.prepareStatement(emptyClobSql);		
			pstmt2.executeUpdate();		
			pstmt2.close();	
			rs = pstmt.executeQuery();
			if(rs.next()){	
				CLOB clob = (CLOB)rs.getClob(1);	
				//为CLOB写信息	
				String sql1="update sz_dzya set t_step=? where guid='"+guid+"'";	
				clob.putChars(1, step.toCharArray());		
				pstmt=Conn.prepareStatement(sql1);	
				pstmt.setClob(1,clob);	
				pstmt.executeUpdate();
			}
			Conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				Conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}	
		} finally {
			try {
				Conn.setAutoCommit(true);
				close(rs,pstmt,pstmt2,Conn);	
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return 0;

	}

	public int updateSjya(String step,String guid,Connection Conn){
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2=null;
		try {
			Conn.setAutoCommit(false);
			String selectSql = "select t_sj_step  from  SZ_sj  where guid = '"+guid+"' for update";		
			pstmt=Conn.prepareStatement(selectSql);		

			String emptyClobSql="update SZ_sj  set t_sj_step=empty_clob() where guid='"+guid+"'";	
			pstmt2=Conn.prepareStatement(emptyClobSql);		
			pstmt2.executeUpdate();		
			pstmt2.close();	
			rs = pstmt.executeQuery();
			if(rs.next()){	
				CLOB clob = (CLOB)rs.getClob(1);	
				//为CLOB写信息	
				String sql1="update SZ_sj set t_sj_step=? where guid='"+guid+"'";	
				clob.putChars(1, step.toCharArray());		
				pstmt=Conn.prepareStatement(sql1);	
				pstmt.setClob(1,clob);	
				pstmt.executeUpdate();
			}
			Conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				Conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}	
		} finally {
			try {
				Conn.setAutoCommit(true);
				close(rs,pstmt,pstmt2,Conn);	
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return 0;

	}

	public int updateSjyaMsg(String step,String guid,Connection Conn){
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2=null;
		try {
			Conn.setAutoCommit(false);
			String selectSql = "select t_sj_step  from  Zd_yl_sjmsg  where guid = '"+guid+"' for update";		
			pstmt=Conn.prepareStatement(selectSql);		

			String emptyClobSql="update Zd_yl_sjmsg  set t_sj_step=empty_clob() where guid='"+guid+"'";	
			pstmt2=Conn.prepareStatement(emptyClobSql);		
			pstmt2.executeUpdate();		
			pstmt2.close();	
			rs = pstmt.executeQuery();
			if(rs.next()){	
				CLOB clob = (CLOB)rs.getClob(1);	
				//为CLOB写信息	
				String sql1="update Zd_yl_sjmsg set t_sj_step=? where guid='"+guid+"'";	
				clob.putChars(1, step.toCharArray());		
				pstmt=Conn.prepareStatement(sql1);	
				pstmt.setClob(1,clob);	
				pstmt.executeUpdate();
			}
			Conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				Conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}	
		} finally {
			try {
				Conn.setAutoCommit(true);
				close(rs,pstmt,pstmt2,Conn);	
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
		return 0;
	}


	public static void close(ResultSet rs, PreparedStatement pst,PreparedStatement pst1, Connection connection) {
		try {
			if(rs!=null){
				rs.close();
				rs=null;
			}
			if(pst!=null){
				pst.close();
				pst=null;
			}
			if(pst1!=null){
				pst1.close();
				pst1=null;
			}
			if(connection!=null){
				connection.close();
			}
		} catch (SQLException e) { 
			e.printStackTrace();
		}
	}  
}
