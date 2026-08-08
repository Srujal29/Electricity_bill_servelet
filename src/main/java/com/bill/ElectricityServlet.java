package com.bill;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ElectricityServlet")
public class ElectricityServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // ============================
        // GET FORM DATA
        // ============================

        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String consumer = request.getParameter("consumer");
        String meter = request.getParameter("meter");
        String month = request.getParameter("month");
        String address = request.getParameter("address");

        int units;

        try {
            units = Integer.parseInt(request.getParameter("units"));
        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid units value."
            );
            return;
        }

        // ============================
        // BILL CALCULATION
        // ============================

        double slab1 = 0;
        double slab2 = 0;
        double slab3 = 0;
        double slab4 = 0;

        if (units > 0) {
            slab1 = Math.min(units, 50) * 3.50;
        }

        if (units > 50) {
            slab2 = Math.min(units - 50, 100) * 4.00;
        }

        if (units > 150) {
            slab3 = Math.min(units - 150, 100) * 5.20;
        }

        if (units > 250) {
            slab4 = (units - 250) * 6.50;
        }

        double totalAmount =
                slab1 + slab2 + slab3 + slab4;

        // ============================
        // SAVE DATA TO MYSQL
        // ============================

        String sql =
                "INSERT INTO bills "
                + "(customer_name, mobile, consumer_no, meter_no, "
                + "billing_month, units_consumed, address, total_amount) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, mobile);
            stmt.setString(3, consumer);
            stmt.setString(4, meter);
            stmt.setString(5, month);
            stmt.setInt(6, units);
            stmt.setString(7, address);
            stmt.setDouble(8, totalAmount);

            stmt.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println(
                    "<h2>Database Error</h2>"
                    + "<p>Unable to save bill to database.</p>"
                    + "<p>" + e.getMessage() + "</p>"
            );

            return;
        }

        // ============================
        // SEND DATA TO result.jsp
        // ============================

        request.setAttribute("name", name);
        request.setAttribute("mobile", mobile);
        request.setAttribute("consumer", consumer);
        request.setAttribute("meter", meter);
        request.setAttribute("month", month);
        request.setAttribute("units", units);
        request.setAttribute("address", address);

        request.setAttribute("slab1", slab1);
        request.setAttribute("slab2", slab2);
        request.setAttribute("slab3", slab3);
        request.setAttribute("slab4", slab4);

        request.setAttribute("totalAmount", totalAmount);

        // ============================
        // OPEN BILL RECEIPT
        // ============================

        request.getRequestDispatcher("result.jsp")
                .forward(request, response);
    }
}