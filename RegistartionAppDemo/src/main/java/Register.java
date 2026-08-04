

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/Register")
public class Register extends HttpServlet {
	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String uname=request.getParameter("uname");
		String ucity=request.getParameter("ucity");
		String emailId=request.getParameter("uemail");
		String upassword=request.getParameter("password");
		
		try {
			String url="jdbc:mysql://localhost:3306/RegistrationAppDemo";
			String user="root";
			String password="24Nov2002#";
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection(url,user,password);
			
			PreparedStatement psmt=conn.prepareStatement("INSERT INTO registrationDataApp(uname,email,upassword,ucity)VALUES(?,?,?,?)");
			psmt.setString(1,uname);
			psmt.setString(2, emailId);
			psmt.setString(3,upassword);
			psmt.setString(4, ucity);
			int rowsAffected=psmt.executeUpdate();
			
			PrintWriter writer=response.getWriter();
			
			if(rowsAffected>0) {
				writer.println("<h1>Registration Success</h1>");
	
			}
			else {
				writer.println("<h1>Registration failed</h1>");
			}
			conn.close();
			psmt.close();
			
		} 
		catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}


}}
