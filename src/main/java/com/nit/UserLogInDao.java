package com.nit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserLogInDao {
	public UserBean checkLogin(String name,String pwd) {
		UserBean user=null;
		try {
			
			
			Connection  con=DBConnect.connect();
			PreparedStatement psmt =con.prepareStatement("Select * from reg where USERNAME=? and PASSWORD=? ");
			psmt.setString(1, name);
			psmt.setString(2, pwd);
			ResultSet rs = psmt.executeQuery();
			while(rs.next()) {
				user=new UserBean();
				user.setU_name(rs.getString(1));
				user.setU_pass(rs.getString(2));
				user.setU_fname(rs.getString(3));
				user.setU_lname(rs.getString(4));
				user.setU_mail(rs.getString(5));
				user.setU_phone(rs.getString(6));
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return user;
	}

}
