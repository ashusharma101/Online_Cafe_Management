package Controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.CustomerDaoImpl;
import Impl.FoodDaoImpl;
import POJO.Customer;


@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    FoodDaoImpl fdimpl = new FoodDaoImpl();
    CustomerDaoImpl cimpl=new CustomerDaoImpl(); 
    public RegistrationServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession();
		String process=request.getParameter("process");
		if(process!=null && process.equals("addCustomer"))
		{
			String custName=request.getParameter("custName");
			String emailId=request.getParameter("emailId");
			String custPassword=request.getParameter("custPassword");
		    String custAddress=request.getParameter("custAddress");
		    String contactNo=request.getParameter("contactNo");
		    String custLocation=request.getParameter("custLocation");
		    Customer c=new Customer(custName,emailId,custPassword,custAddress,contactNo,custLocation);
		   boolean flag=cimpl.addCustomer(c);
		   System.out.println(flag);
		
			   if(flag) {
				  String msg="<b>Registration Successfull</b>";
				   session.setAttribute("msg", msg);
				   RequestDispatcher rd=request.getRequestDispatcher("MyIndex.jsp");
				   rd.forward(request, response);  
				} else {
					String errmsg="<b>Registration Failed</b>";
					   session.setAttribute("errmsg", errmsg);
					   RequestDispatcher rd=request.getRequestDispatcher("Registration.jsp");
					   rd.forward(request, response); 
				}

		
	}

	}}
