import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
        String u=req.getParameter("username"),p=req.getParameter("password");
        res.setContentType("text/html");
        try(PrintWriter out=res.getWriter()) {
            out.println("student".equals(u)&&"java123".equals(p)?"Login Successful":"Login Failed");
        }
    }
}
