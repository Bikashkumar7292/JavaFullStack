package com.nit;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/reg")
public class UserRegistrationServlet extends HttpServlet {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		UserBean bean=new UserBean();
		bean.setU_name(req.getParameter("uname"));
		bean.setU_pass(req.getParameter("upwd"));
		bean.setU_fname(req.getParameter("ufname"));
		bean.setU_lname(req.getParameter("ulname"));
		bean.setU_mail(req.getParameter("umail"));
		bean.setU_phone(req.getParameter("uphone"));
		
		UserRegisterDAO dao_obj=new UserRegisterDAO();
		int rowCount=dao_obj.insert_NewUserRecord(bean);
		
		  if (rowCount > 0) {
	            res.getWriter().println("Registration Successful!");
	        } else {
	            res.getWriter().println("Registration Failed!");
	        }
		
		
		
	}

}
