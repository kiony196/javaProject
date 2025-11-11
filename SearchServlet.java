package servlet;
import dao.VehicleDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Vehicle;
import java.io.*;

public class SearchServlet extends HttpServlet {

    /**
     *
     * @param req
     * @param res
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String plate = req.getParameter("plate");
        Vehicle v = new VehicleDAO().searchVehicle(plate);

        if (v != null) {
            out.println("<h2>Vehicle Found:</h2>");
            out.println("Plate: " + v.getPlate() + "<br>");
            out.println("Brand: " + v.getBrand() + "<br>");
            out.println("Color: " + v.getColor() + "<br>");
            out.println("<form action='RemoveServlet' method='post'>");
            out.println("<input type='hidden' name='plate' value='" + v.getPlate() + "'>");
            out.println("<input type='submit' value='Remove Vehicle'>");
            out.println("</form>");
        } else {
            out.println("<h2>Vehicle not found!</h2>");
        }
        out.println("<a href='index.html'>Back to menu</a>");
    }
}
