package com.avi.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class InsertDataDAO {
	
	public int k = 0;

	public int insertData(String f1, String f2, String f3, String f4) {
		try {
			Connection con = com.avi.fieldOperation.dbConnection.DBConnection.getCon();
			System.out.println("Connection: " + con);

			PreparedStatement p = con.prepareStatement(
					"INSERT INTO fieldtable (field1, field2, field3, field4) VALUES (?, ?, ?, ?)"
			);

			p.setString(1, f1);
			p.setString(2, f2);
			p.setString(3, f3);
			p.setString(4, f4);

			k = p.executeUpdate();
			
		} 
		catch (SQLIntegrityConstraintViolationException e) {
			
			System.out.println("Data already exists!");
			return -1;  
		} 
		catch (SQLException e) {
			e.printStackTrace();
		} 
		catch (Exception e) {
			e.printStackTrace();
		}

		return k;
	}
}
