package com.ztsinfo.basis.core;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnectionDatabase {

	private static Connection con = null;
	private static Properties properties = null;
	
	public ConnectionDatabase() throws IOException{
		if(properties==null){
			properties = new Properties();
		}
		InputStream is = this.getClass().getClassLoader().
				getResourceAsStream("db.properties");
		properties.load(is);
	}
	

	public  Connection getConnection() {
		try {
			
			Properties propertie=new Properties ();
			propertie.put("user", properties.getProperty("oracle_username"));
			propertie.put("password", properties.getProperty("oracle_password"));
			propertie.put("SetBigStringTryClob", "true");

			
			String driver=properties.getProperty("oracle_driver");
			String url = properties.getProperty("oracle_url");
			
			// 加载sqlServer驱动
			Class.forName(driver).newInstance();
			// 获取连接
			con =  DriverManager.getConnection(url, propertie );

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return con;
		}
	}
	
	

}