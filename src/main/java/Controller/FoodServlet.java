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
import POJO.Food;

/**
 * Servlet implementation class FoodServlet
 */
@WebServlet("/FoodServlet")
public class FoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	FoodDaoImpl fdimpl=new FoodDaoImpl();
	
	String msg,errmsg;
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FoodServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession();
		String process=request.getParameter("process");
		if(process!=null && process.equals("allFood"))
		{
			List list=fdimpl.getAllFood();
			System.out.println(list);
			session.setAttribute("list", list);
			response.sendRedirect("Foodlist.jsp");
}
		else if(process!=null && process.equals("updateFood")) 
		{
			int foodId=Integer.parseInt(request.getParameter("foodId"));
				Food f=fdimpl.searchFood(foodId);
				session.setAttribute("fobj",f);
				response.sendRedirect("UpdateFood.jsp");
		}
		else if(process!=null && process.equals("deleteFood")) {
			int foodId=Integer.parseInt( request.getParameter("foodId"));
			boolean flag=fdimpl.deleteFood(foodId);
			if(flag) {
				String msg="Successfully deleted";
				session.setAttribute("msg", msg);
				RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
				rd.forward(request, response);
			}else {
				String errmsg="Failed to delete";	
				session.setAttribute("errmsg", errmsg);
				RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
				rd.forward(request,response);
				
			}
		}
	
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession();
		String process=request.getParameter("process");
		if(process!=null && process.equals("addFood"))
		{
			String foodName=request.getParameter("foodName");
			String foodType=request.getParameter("foodType");
		    String foodCategory=request.getParameter("foodCategory");
		    String foodDesc=request.getParameter("foodDesc");
		    //Conversion method is use for i.e wrapper class
		    double foodPrice=Double.parseDouble(request.getParameter("foodPrice"));
		    String image=request.getParameter("image");
		    
		    Food f=new Food(foodName,foodType,foodCategory,foodDesc,foodPrice,image);
		   boolean flag=fdimpl.addFood(f);
		   if(flag) {
		
			   msg="<b>Food Added Successfully</b>";
			   session.setAttribute("msg", msg);
			   RequestDispatcher rd=request.getRequestDispatcher("MyIndex.jsp");
			   rd.forward(request, response);
		}else {
			
			 errmsg="<b>Failed to add</b>";
			   session.setAttribute("errmsg", errmsg);
			   RequestDispatcher rd=request.getRequestDispatcher("AddFood.jsp");
			   rd.forward(request, response);
		}
	}else if(process!=null && process.equals("editFood"))
	{
		String foodName=request.getParameter("foodName");
		String foodType=request.getParameter("foodType");
	    String foodCategory=request.getParameter("foodCategory");
	    String foodDesc=request.getParameter("foodDesc");
	    //Conversion method is use for i.e wrapper class
	    double foodPrice=Double.parseDouble(request.getParameter("foodPrice"));
	    String image=request.getParameter("image");
	    int foodId=Integer.parseInt(request.getParameter("foodId"));
	    Food f=new Food();
	    f.setFoodName(foodName);
	    f.setFoodType(foodType);
	    f.setFoodCategory(foodCategory);
	    f.setFoodDesc(foodDesc);
	    f.setFoodPrice(foodPrice);
	   f.setImage(image);
	   f.setFoodId(foodId);
	   boolean flag=fdimpl.updateFood(f);
	   if(flag) {
		  String msg="<b>Food Updated Successfully</b>";
		  session.setAttribute("msg", msg);
		 Food f1=fdimpl.searchFood(foodId);
		 session.setAttribute("fobj", f1);
		  
		  RequestDispatcher rd=request.getRequestDispatcher("Foodlist.jsp");
		  rd.forward(request, response);
		  
	   }else {
		   String errmsg="<b> Failed to update</b>";
		   session.setAttribute("errmsg", errmsg);
			  RequestDispatcher rd=request.getRequestDispatcher("Myindex.jsp");
			  rd.forward(request, response);
	   }
	}

	}}
