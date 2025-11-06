package com.app;

import java.io.IOException;
import java.io.PrintWriter;

import javax.swing.JOptionPane;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.app.entity.User;
import com.app.util.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class FirstServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String ename=req.getParameter("name");
		String email=req.getParameter("email");
		long eNum=Long.parseLong(req.getParameter("phone"));
		String eAdd=req.getParameter("add");
		String eCourse=req.getParameter("course");
		String edob=req.getParameter("dob");
		String eGen=req.getParameter("gender");
		
		User us=new User();
		
		us.setName(ename);
		us.setAddress(eAdd);
		us.setCourses(eCourse);
		us.setDob(edob);
		us.setPhone(eNum);
		us.setGender(eGen);
		us.setEmail(email);
		
		Transaction transaction=null;
		
		try(Session session=HibernateUtil.openFactory().openSession())
		{
			transaction=session.beginTransaction();
			session.persist(us);
			
			transaction.commit();
			
			PrintWriter out=resp.getWriter();
			
			
			out.println("Record Inserted !");
			
		} catch (Exception e) {
			// TODO: handle exception
			if (transaction!=null) {
				
				transaction.rollback();
			}
			
		}
		
		
	}

}
