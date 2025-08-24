package com.avi.fieldOperation.dbConnection;

public interface DBinfo
{
//	public static final String dburl ="jdbc:oracle:thin:@localhost:1521:XE";
//	public static final String user = "system";
//	public static final String pword="tiger";
	
	
	public static final String dburl ="jdbc:mysql://localhost:3306/my_db";
	public static final String user = "root";
	public static final String pword="root";
	
 //	// For MySQL database connection	
//		spring.datasource.url=jdbc:mysql://localhost:3306/studentmanagement
//		spring.datasource.username=root
//		spring.datasource.password=root
//		spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
}
