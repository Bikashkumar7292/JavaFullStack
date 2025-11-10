package com.nit;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProfileDAO {
	public int updateData(UserBean bean) {
		
		int rowCount =0;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement stmt = con.prepareStatement("update reg set FIRSTNAME=? ,LASTNAME=?,MAILID=?,PHONE=? where  USERNAME=?");
			stmt.setString(1, bean.getU_fname());
			stmt.setString(2, bean.getU_lname());
			stmt.setString(3, bean.getU_mail());
			stmt.setString(4, bean.getU_phone());
			stmt.setString(5, bean.getU_name());
//			stmt.setString(1, bean.getU_fname());
			 rowCount = stmt.executeUpdate();
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rowCount;
		
	}

}
