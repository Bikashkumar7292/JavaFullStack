package com.nit;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserRegisterDAO {
	public int insert_NewUserRecord(UserBean user) {
		int rowCount=0;
		try {
			Connection con=DBConnect.connect();
			PreparedStatement psmt = con.prepareStatement("insert into reg values(?,?,?,?,?,?)");
			psmt.setString(1, user.getU_name());
			psmt.setString(2, user.getU_pass());
			psmt.setString(3, user.getU_fname());
			psmt.setString(4, user.getU_lname());
			psmt.setString(5, user.getU_mail());
			psmt.setString(6, user.getU_phone());
			
			 rowCount = psmt.executeUpdate();
			
		} catch (Exception e) {
e.printStackTrace();
		}
		return rowCount;
	}

}
