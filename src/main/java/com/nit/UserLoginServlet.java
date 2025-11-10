package com.nit;

import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class UserLoginServlet extends HttpServlet {
/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
	UserLogInDao doaobj=new UserLogInDao();
	UserBean ub=doaobj.checkLogin(req.getParameter("uname"),req.getParameter("upwd"));
	
	if(ub==null) {
		req.setAttribute("msg","Invalid login credential");
		req.getRequestDispatcher("Register.jsp").forward(req, res);
	}
	else {
		ServletContext context=req.getServletContext();
		context.setAttribute("UserBean", ub);
		Cookie c = new Cookie("ck1", ub.getU_fname());
		res.addCookie(c);
		req.getRequestDispatcher("Home.jsp").forward(req, res);
		
	}
	
		
	}
}
