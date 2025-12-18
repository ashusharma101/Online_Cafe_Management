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

import Impl.CartDaoImpl;
import Impl.FoodDaoImpl;
import POJO.Cart;

/**
 * Servlet implementation class CartServlet
 */
@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    CartDaoImpl cdimpl=new CartDaoImpl();
    String msg,errmsg;
    boolean exist;
    FoodDaoImpl fdimpl=new FoodDaoImpl();
    public CartServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession();
		String process=request.getParameter("process");
	
		
		
	if(process!=null && process.equals("addToCart")) 
	{
		
		String email=(String) session.getAttribute("emailId");
		int foodId=Integer.parseInt(request.getParameter("foodId"));
		int quantity=1;
		
 List<Cart> clist = cdimpl.searchCartByEmailId(email);
		 
		 for(Cart c1:clist) {
			 if(c1.getFoodid()==foodId) {
				 exist=true;
				  msg="AddToCart is already added";
				 request.setAttribute("msg", msg);
				 RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
				 rd.forward(request, response);
				 return;
			 }
		 }
		
		
		Cart c=new Cart();
		c.setFoodid(foodId);
		
		c.setcEmail(email);
		c.setFquantity(quantity);
		
		
		
		
		boolean flag=cdimpl.addToCart(c);
		if(flag) {
			msg="Successfully added to cart";
			request.setAttribute("msg", msg);
			
		}else {
			errmsg="Failed to add in cart";
			request.setAttribute("errmsg", errmsg);
			
			
		}
		List flist=fdimpl.getAllFood();
		session.setAttribute("flist", flist);
		RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
		rd.forward(request, response);
		
	}else if(process !=null && process.equals("ShowCart")) {
	    String email=(String)session.getAttribute("emailId");
	    System.out.println("Email from session => " + email);  // Debug line

	    List<Cart> clist = cdimpl.searchCartByEmailId(email);
	    System.out.println("Cart list size => " + clist.size()); // Debug line

	    if(clist == null || clist.isEmpty()) {
	        request.setAttribute("errmsg", "Your cart is empty...");
	        List flist = new FoodDaoImpl().getAllFood();
	        session.setAttribute("flist", flist);
	        RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
	        rd.forward(request, response);
	    } else {
	        request.setAttribute("clist", clist);
	        RequestDispatcher rd=request.getRequestDispatcher("CartList.jsp");
	        rd.forward(request, response);
	    }
	}
	else if(process!=null && process.equals("deleteCartItems")) {
		int cartid=Integer.parseInt(request.getParameter("cartid"));
		boolean flag=cdimpl.deleteCartById(cartid);
		if(flag) {
			String msg="item deleted from cart successfully";
		}else {
			String errmsg="could not delete this  item";
		}
		String email=(String)session.getAttribute("emailId");
		List<Cart>clist=cdimpl.searchCartByEmailId(email);
		if(clist==null || clist.isEmpty()) {
			request.setAttribute("errmsg", "Your cart is empty");
			List flist=new FoodDaoImpl().getAllFood();
			session.setAttribute("flist", flist);
			RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
			rd.forward(request, response);
		}else {
			session.setAttribute("clist", clist);
			RequestDispatcher rd=request.getRequestDispatcher("CartList.jsp");
			rd.forward(request, response);
		}
	}
	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		String process=request.getParameter("process");
		HttpSession session=request.getSession();
		
		if(process!=null && process.equals("updateCartQuantity"));
		int cartid=Integer.parseInt(request.getParameter("cartid"));
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		boolean flag=cdimpl.updateCart(cartid, quantity);
		if(flag) {
			Cart c=cdimpl.searchCartById(cartid);
			double totalPrice=c.getTotalPrice();
			out.print("totalPrice");
			
		}
		
	}

}
