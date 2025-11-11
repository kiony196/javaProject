package servlet;
import dao.VehicleDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Vehicle;
import java.io.*;
import java.util.*;

public class ListServlet extends HttpServlet {

    /**
     *
     * @param req
     * @param res
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        List<Vehicle> list = new VehicleDAO().listVehicles();
        out.println("<h2>Vehicle List</h2>");
        out.println("<table border='1'><tr><th>Plate</th><th>Brand</th><th>Color</th></tr>");
        for (Vehicle v : list)
            out.println("<tr><td>" + v.getPlate() + "</td><td>" + v.getBrand() + "</td><td>" + v.getColor() + "</td></tr>");
        out.println("</table><a href='index.html'>Back to menu</a>");
    }
}
