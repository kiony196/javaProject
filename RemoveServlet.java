package servlet;
import dao.VehicleDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;

public class RemoveServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String plate = req.getParameter("plate");
        boolean removed = new VehicleDAO().removeVehicle(plate);

        if (removed)
            out.println("<h2>Vehicle removed successfully!</h2>");
        else
            out.println("<h2>Vehicle not found!</h2>");

        out.println("<a href='index.html'>Back to menu</a>");
    }
}
