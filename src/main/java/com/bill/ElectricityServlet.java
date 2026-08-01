package com.bill;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ElectricityServlet")
public class ElectricityServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("index.html");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String consumerNo = request.getParameter("consumerNo");
        String meterNo = request.getParameter("meterNo");
        String month = request.getParameter("month");
        String year = request.getParameter("year");

        int units = Integer.parseInt(request.getParameter("units"));

        double slab1 = 0;
        double slab2 = 0;
        double slab3 = 0;
        double slab4 = 0;

        if (units <= 50) {

            slab1 = units * 3.5;

        } else if (units <= 150) {

            slab1 = 50 * 3.5;
            slab2 = (units - 50) * 4.0;

        } else if (units <= 250) {

            slab1 = 50 * 3.5;
            slab2 = 100 * 4.0;
            slab3 = (units - 150) * 5.2;

        } else {

            slab1 = 50 * 3.5;
            slab2 = 100 * 4.0;
            slab3 = 100 * 5.2;
            slab4 = (units - 250) * 6.5;
        }

        double totalBill = slab1 + slab2 + slab3 + slab4;

        Random random = new Random();

        String billNo = "EB2026" + (100000 + random.nextInt(900000));

        LocalDate today = LocalDate.now();

        LocalDate dueDate = today.plusDays(15);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<meta charset='UTF-8'>");
        out.println("<title>Electricity Bill Receipt</title>");

        out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css'>");

        out.println("<script src='https://cdnjs.cloudflare.com/ajax/libs/html2canvas/1.4.1/html2canvas.min.js'></script>");

        out.println("<script src='https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js'></script>");

        out.println("<style>");

        out.println("body{");
        out.println("background:linear-gradient(135deg,#0f2027,#203a43,#2c5364);");
        out.println("font-family:Poppins,sans-serif;");
        out.println("padding:30px;");
        out.println("}");

        out.println(".bill-card{");
        out.println("width:900px;");
        out.println("max-width:95%;");
        out.println("margin:auto;");
        out.println("background:#fff;");
        out.println("border-radius:20px;");
        out.println("overflow:hidden;");
        out.println("box-shadow:0 15px 40px rgba(0,0,0,.4);");
        out.println("}");

        out.println(".bill-header{");
        out.println("background:linear-gradient(45deg,#1565c0,#42a5f5);");
        out.println("color:white;");
        out.println("text-align:center;");
        out.println("padding:25px;");
        out.println("}");

        out.println(".bill-header i{");
        out.println("font-size:60px;");
        out.println("color:gold;");
        out.println("}");

        out.println(".bill-header h1{");
        out.println("margin:10px;");
        out.println("}");

        out.println(".bill-content{");
        out.println("padding:30px;");
        out.println("}");

        out.println(".info{");
        out.println("display:grid;");
        out.println("grid-template-columns:repeat(2,1fr);");
        out.println("gap:15px;");
        out.println("}");

        out.println(".info div{");
        out.println("background:#f3f7fb;");
        out.println("padding:15px;");
        out.println("border-radius:10px;");
        out.println("}");

        out.println(".info strong{");
        out.println("display:block;");
        out.println("color:#1565c0;");
        out.println("margin-bottom:5px;");
        out.println("}");

        out.println("table{");
        out.println("width:100%;");
        out.println("border-collapse:collapse;");
        out.println("margin-top:25px;");
        out.println("}");

        out.println("th{");
        out.println("background:#1565c0;");
        out.println("color:white;");
        out.println("padding:14px;");
        out.println("}");

        out.println("td{");
        out.println("padding:14px;");
        out.println("text-align:center;");
        out.println("border-bottom:1px solid #ddd;");
        out.println("}");

        out.println(".total{");
        out.println("margin-top:25px;");
        out.println("background:linear-gradient(45deg,#00c853,#64dd17);");
        out.println("color:white;");
        out.println("padding:20px;");
        out.println("display:flex;");
        out.println("justify-content:space-between;");
        out.println("font-size:24px;");
        out.println("font-weight:bold;");
        out.println("border-radius:15px;");
        out.println("}");

        out.println(".badge{");
        out.println("background:#d32f2f;");
        out.println("padding:10px 20px;");
        out.println("color:white;");
        out.println("border-radius:30px;");
        out.println("}");

        out.println(".payment-box{");
        out.println("margin-top:30px;");
        out.println("background:#f5f5f5;");
        out.println("padding:20px;");
        out.println("text-align:center;");
        out.println("border-radius:15px;");
        out.println("}");

        out.println(".buttons{");
        out.println("display:flex;");
        out.println("gap:20px;");
        out.println("margin-top:30px;");
        out.println("}");

        out.println(".buttons button{");
        out.println("flex:1;");
        out.println("padding:15px;");
        out.println("background:#1565c0;");
        out.println("color:white;");
        out.println("border:none;");
        out.println("border-radius:10px;");
        out.println("font-size:16px;");
        out.println("cursor:pointer;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='bill-card' id='bill'>");

        out.println("<div class='bill-header'>");
        out.println("<i class='fa-solid fa-bolt'></i>");
        out.println("<h1>Electricity Bill Receipt</h1>");
        out.println("<p>Electricity Billing Management System</p>");
        out.println("</div>");

        out.println("<div class='bill-content'>");

        out.println("<div class='info'>");

        out.println("<div><strong>Bill Number</strong>" + billNo + "</div>");
        out.println("<div><strong>Bill Date</strong>" + today.format(formatter) + "</div>");
        out.println("<div><strong>Consumer Name</strong>" + name + "</div>");
        out.println("<div><strong>Consumer Number</strong>" + consumerNo + "</div>");
        out.println("<div><strong>Meter Number</strong>" + meterNo + "</div>");
        out.println("<div><strong>Billing Period</strong>" + month + " " + year + "</div>");
        out.println("<div><strong>Units Consumed</strong>" + units + " Units</div>");
        out.println("<div><strong>Due Date</strong>" + dueDate.format(formatter) + "</div>");

        out.println("</div>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>Slab</th>");
        out.println("<th>Rate</th>");
        out.println("<th>Amount (₹)</th>");
        out.println("</tr>");
        
        out.println("<tr>");
        out.println("<td>First 50 Units</td>");
        out.println("<td>₹3.50</td>");
        out.println("<td>" + slab1 + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Next 100 Units</td>");
        out.println("<td>₹4.00</td>");
        out.println("<td>" + slab2 + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Next 100 Units</td>");
        out.println("<td>₹5.20</td>");
        out.println("<td>" + slab3 + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Above 250 Units</td>");
        out.println("<td>₹6.50</td>");
        out.println("<td>" + slab4 + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td><strong>Total</strong></td>");
        out.println("<td>-</td>");
        out.println("<td><strong>₹ " + totalBill + "</strong></td>");
        out.println("</tr>");

        out.println("</table>");

        out.println("<div class='total'>");
        out.println("<span>");
        out.println("<i class='fa-solid fa-money-bill-wave'></i>");
        out.println("&nbsp; Total Electricity Bill");
        out.println("</span>");
        out.println("<span>₹ " + totalBill + "</span>");
        out.println("</div>");

        out.println("<div style='text-align:center;margin-top:25px;'>");
        out.println("<h3>Payment Status</h3>");
        out.println("<br>");
        out.println("<span class='badge'>UNPAID</span>");
        out.println("</div>");

        out.println("<div class='payment-box'>");
        out.println("<h2>");
        out.println("<i class='fa-solid fa-qrcode'></i>");
        out.println(" Online Payment");
        out.println("</h2>");

        out.println("<img src='images/qr.png' alt='QR Code' width='170'>");

        out.println("<p>");
        out.println("Scan the QR Code to pay your electricity bill.");
        out.println("</p>");

        out.println("<p style='color:red;font-weight:bold;'>");
        out.println("Demo QR Code (Educational Purpose Only)");
        out.println("</p>");

        out.println("</div>");

        out.println("<div class='buttons'>");

        out.println("<button onclick='downloadPDF()'>");
        out.println("<i class=\"fa-solid fa-file-pdf\"></i>");
        out.println(" Download PDF");
        out.println("</button>");

        out.println("<button onclick=\"location.href='index.html'\">");
        out.println("<i class='fa-solid fa-arrow-left'></i>");
        out.println(" New Bill");
        out.println("</button>");

        out.println("</div>");

        out.println("<div style='margin-top:30px;text-align:center;color:#666;'>");

        out.println("<hr style='margin:30px 0;'>");

        out.println("<p>");
        out.println("This is a computer generated electricity bill.");
        out.println("</p>");

        out.println("<p>");
        out.println("No signature is required.");
        out.println("</p>");

        out.println("<br>");

        out.println("<p>");
        out.println("Designed By <strong>Electricity Billing Management System</strong>");
        out.println("</p>");

        out.println("<p>");
        out.println("using HTML • CSS • Java Servlet");
        out.println("</p>");

        out.println("</div>");
        out.println("</div>");
        out.println("</div>");

        out.println("<script>");

        out.println("async function downloadPDF(){");
        out.println("const { jsPDF } = window.jspdf;");
        out.println("const pdf = new jsPDF('p','mm','a4');");
        out.println("const bill = document.getElementById('bill');");

        out.println("const canvas = await html2canvas(bill,{scale:2});");

        out.println("const img = canvas.toDataURL('image/png');");

        out.println("const imgWidth = 190;");
        out.println("const pageHeight = 297;");
        out.println("const imgHeight = canvas.height * imgWidth / canvas.width;");

        out.println("let heightLeft = imgHeight;");
        out.println("let position = 10;");

        out.println("pdf.addImage(img,'PNG',10,position,imgWidth,imgHeight);");

        out.println("heightLeft -= pageHeight;");

        out.println("while(heightLeft > 0){");

        out.println("position = heightLeft - imgHeight + 10;");

        out.println("pdf.addPage();");

        out.println("pdf.addImage(img,'PNG',10,position,imgWidth,imgHeight);");

        out.println("heightLeft -= pageHeight;");

        out.println("}");

        out.println("pdf.save('Electricity_Bill.pdf');");

        out.println("}");

        out.println("</script>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}