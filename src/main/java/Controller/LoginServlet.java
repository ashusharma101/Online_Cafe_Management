package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.FoodDaoImpl;
import Impl.LoginDaoImpl;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       LoginDaoImpl ldimpl=new LoginDaoImpl();
       FoodDaoImpl fdimpl=new FoodDaoImpl();
    String msg;
    String errmsg;
       
     
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	HttpSession session=request.getSession();
	
	session.invalidate();
	
	String msg="You have logged out successfully";
	request.setAttribute("msg", msg);
	RequestDispatcher rd=request.getRequestDispatcher("MyIndex.jsp");
	rd.forward(request, response);
	
	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		    PrintWriter out = response.getWriter();
		    HttpSession session = request.getSession();

		    String emailId = request.getParameter("email");
		    String password = request.getParameter("password");

		    boolean flag = ldimpl.userLogin(emailId, password);

		    if(flag) {
		        session.setAttribute("login", "customer");
		        request.setAttribute("msg", "Successfully logged in as customer");
		        session.setAttribute("emailId", emailId);

		        RequestDispatcher rd = request.getRequestDispatcher("MyIndex.jsp");
		        rd.forward(request, response);
		    } 
		    else if(ldimpl.adminLogin(emailId, password)) {

		        session.setAttribute("login", "admin");
		        request.setAttribute("msg", "Successfully logged in as admin");
		        session.setAttribute("emailId", emailId);

		        RequestDispatcher rd = request.getRequestDispatcher("MyIndex.jsp");
		        rd.forward(request, response);
		    } 
		    else {

		        request.setAttribute("errmsg", "Invalid Email or Password");
		        RequestDispatcher rd = request.getRequestDispatcher("Login.jsp");
		        rd.forward(request, response);
		    }
		}
}
