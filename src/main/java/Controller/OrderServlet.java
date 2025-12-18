package Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.OrderDaoImpl;
import POJO.OrderFood;

/**
 * Servlet implementation class OrderServlet
 */
@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	OrderDaoImpl oimpl=new OrderDaoImpl();
    public OrderServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String process = request.getParameter("process");
        HttpSession session = request.getSession();
        RequestDispatcher rd;

        if (process != null && process.equals("myOrders")) {

            String emailId = (String) session.getAttribute("emailId");

            // Call service method to get order history
            List<OrderFood> olist = oimpl.showMyOrderHistory(emailId);

            if (olist == null || olist.isEmpty()) {
                request.setAttribute("errorMsg", "You have not ordered anything till now!");
                rd = request.getRequestDispatcher("MyIndex.jsp");
                rd.forward(request, response);
                
            }
        
        else {
           session.setAttribute("msg", "Your order done...");
        	session.setAttribute("olist", olist);
            rd = request.getRequestDispatcher("Orderlist.jsp");
            rd.forward(request, response);
        }}
    }


	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String process=request.getParameter("process");
		HttpSession session=request.getSession();
		if(process!=null && process.equals("PlaceOrder"))
		{
			String emailId=(String) session.getAttribute("emailId");
			String orderStatus="Order Confirmed";
			
			OrderFood o = new OrderFood();
			o.setEmailId(emailId);
			o.setOrderStatus(orderStatus);
			
			boolean flag=oimpl.placeOrder(o);
			if(flag) {
				String msg="Your order has been placed successfully";
				session.setAttribute("msg", msg);
				RequestDispatcher rd=request.getRequestDispatcher("MyIndex.jsp");
			    rd.forward(request, response);
			    
			    }else {
			    	String errmsg="Error while placing order";
			    	session.setAttribute("errmsg", errmsg);
			    	RequestDispatcher rd=request.getRequestDispatcher("MyIndex.jsp");
			    	rd.forward(request, response);
			    	
			}
		}
	
	
	
	}}


