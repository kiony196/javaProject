package servlet;

import dao.VehicleDAO;
import model.Vehicle;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
System.out.println("Register servlet is runngig");
        // Get form data
        String plate = request.getParameter("plate");
        String brand = request.getParameter("brand");
        String color = request.getParameter("color");

        System.out.println("📝 Received: plate=" + plate + ", brand=" + brand + ", color=" + color);

        Vehicle vehicle = new Vehicle(plate, brand, color);
        VehicleDAO dao = new VehicleDAO();

        // Try to insert the vehicle
        boolean success = dao.insertVehicle(vehicle);

        // HTML Response
        out.println("<html><body style='font-family:sans-serif;'>");

        if (success) {
            out.println("<h2 style='color:green;'>✅ Vehicle registered successfully!</h2>");
            System.out.println("✅ Vehicle inserted successfully!");
        } else {
            out.println("<h2 style='color:red;'>🚫 Could not register vehicle!</h2>");
            out.println("<p>Either the parking lot is full or a database error occurred.</p>");
            System.out.println("⚠️ DAO returned false — possible SQL error or parking is full.");
        }

        out.println("<br><a href='index.html'>Back to menu</a>");
        out.println("</body></html>");
    }
}
