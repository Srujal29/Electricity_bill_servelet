<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Electricity Bill Receipt</title>

<link rel="stylesheet" href="css/style.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">

<script src="https://cdnjs.cloudflare.com/ajax/libs/html2canvas/1.4.1/html2canvas.min.js"></script>

<script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js"></script>

<style>

body{

background:linear-gradient(135deg,#0f2027,#203a43,#2c5364);

font-family:'Poppins',sans-serif;

padding:30px;

}

.bill-card{

width:900px;

max-width:95%;

margin:auto;

background:white;

border-radius:20px;

overflow:hidden;

box-shadow:0 15px 40px rgba(0,0,0,.4);

animation:popup .8s;

}

@keyframes popup{

from{

opacity:0;

transform:translateY(40px);

}

to{

opacity:1;

transform:translateY(0);

}

}

.bill-header{

background:linear-gradient(45deg,#1565c0,#42a5f5);

color:white;

padding:25px;

text-align:center;

}

.bill-header i{

font-size:60px;

color:#FFD700;

margin-bottom:10px;

}

.bill-header h1{

margin:10px 0;

font-size:34px;

}

.bill-header p{

opacity:.9;

}

.bill-content{

padding:30px;

}

.info{

display:grid;

grid-template-columns:repeat(2,1fr);

gap:18px;

margin-bottom:30px;

}

.info div{

background:#f3f7fb;

padding:15px;

border-radius:10px;

}

.info strong{

display:block;

color:#1565c0;

margin-bottom:6px;

}

table{

width:100%;

border-collapse:collapse;

margin-top:20px;

}

table th{

background:#1565c0;

color:white;

padding:14px;

}

table td{

padding:14px;

text-align:center;

border-bottom:1px solid #ddd;

}

.total{

margin-top:30px;

background:linear-gradient(45deg,#00c853,#64dd17);

color:white;

padding:20px;

border-radius:15px;

display:flex;

justify-content:space-between;

font-size:26px;

font-weight:bold;

}

.status{

text-align:center;

margin-top:25px;

}

.badge{

background:#d32f2f;

padding:10px 25px;

border-radius:30px;

color:white;

font-weight:bold;

font-size:18px;

}

.payment-box{

margin-top:35px;

text-align:center;

padding:25px;

background:#f5f5f5;

border-radius:15px;

}

.payment-box img{

width:170px;

margin:15px;

}

.demo{

color:red;

font-weight:bold;

}

.buttons{

display:flex;

gap:20px;

margin-top:35px;

}

.buttons button{

flex:1;

padding:15px;

border:none;

border-radius:10px;

background:#1565c0;

color:white;

font-size:16px;

cursor:pointer;

transition:.3s;

}

.buttons button:hover{

background:#0d47a1;

transform:translateY(-3px);

}

.footer{

margin-top:30px;

text-align:center;

font-size:14px;

color:#666;

}

@media(max-width:700px){

.info{

grid-template-columns:1fr;

}

.total{

flex-direction:column;

gap:10px;

text-align:center;

}

.buttons{

flex-direction:column;

}

}

</style>

</head>

<body>

<div class="bill-card" id="bill">

<div class="bill-header">

<i class="fa-solid fa-bolt"></i>

<h1>Electricity Bill Receipt</h1>

<p>Electricity Billing Management System</p>

</div>

<div class="bill-content">

<div class="info">

<div>

<strong>Bill Number</strong>

${billNo}

</div>

<div>

<strong>Bill Date</strong>

${billDate}

</div>

<div>

<strong>Consumer Name</strong>

${name}

</div>

<div>

<strong>Consumer Number</strong>

${consumerNo}

</div>

<div>

<strong>Meter Number</strong>

${meterNo}

</div>

<div>

<strong>Billing Period</strong>

${month} ${year}

</div>

<div>

<strong>Units Consumed</strong>

${units} Units

</div>

<div>

<strong>Due Date</strong>

${dueDate}

</div>

</div>

<table>

<tr>

<th>Slab</th>

<th>Rate</th>

<th>Amount (₹)</th>

</tr>

<tr>

<td>First 50 Units</td>

<td>₹3.50</td>

<td>${slab1}</td>

</tr>

<tr>

<td>Next 100 Units</td>

<td>₹4.00</td>

<td>${slab2}</td>

</tr>

<tr>

<td>Next 100 Units</td>

<td>₹5.20</td>

<td>${slab3}</td>

</tr>

<tr>

<td>Above 250 Units</td>

<td>₹6.50</td>

<td>${slab4}</td>

</tr>

<tr>

<td><strong>Total</strong></td>

<td>-</td>

<td><strong>₹ ${totalBill}</strong></td>

</tr>

</table>

<div class="total">

<span>
<i class="fa-solid fa-money-bill-wave"></i>
&nbsp; Total Electricity Bill
</span>

<span>
₹ ${totalBill}
</span>

</div>

<div class="status">

<h3>Payment Status</h3>

<br>

<span class="badge">

${status}

</span>

</div>

<div class="payment-box">

<h2>

<i class="fa-solid fa-qrcode"></i>

Online Payment

</h2>

<img src="images/qr.png" alt="QR Code">

<p>

Scan the QR Code to pay your electricity bill.

</p>

<p class="demo">

Demo QR Code (Educational Purpose Only)

</p>

</div>

<div class="buttons">

<button onclick="downloadPDF()">

<i class="fa-solid fa-file-pdf"></i>

Download PDF

</button>



<button onclick="location.href='index.html'">

<i class="fa-solid fa-arrow-left"></i>

New Bill

</button>

</div>

<div class="footer">

<hr style="margin:30px 0;">

<p>

This is a computer generated electricity bill.

No signature is required.

</p>

<br>

<p>

Designed By

<strong>Electricity Billing Management System</strong>

using

HTML • CSS • JSP • Servlet

</p>

</div>

</div>

</div>

<script>

async function downloadPDF(){

const { jsPDF } = window.jspdf;

const pdf = new jsPDF("p","mm","a4");

const bill=document.getElementById("bill");

const canvas=await html2canvas(bill,{

scale:2

});

const img=canvas.toDataURL("image/png");

const imgWidth=190;

const pageHeight=297;

const imgHeight=canvas.height*imgWidth/canvas.width;

let heightLeft=imgHeight;

let position=10;

pdf.addImage(img,"PNG",10,position,imgWidth,imgHeight);

heightLeft-=pageHeight;

while(heightLeft>0){

position=heightLeft-imgHeight+10;

pdf.addPage();

pdf.addImage(img,"PNG",10,position,imgWidth,imgHeight);

heightLeft-=pageHeight;

}

pdf.save("Electricity_Bill.pdf");

}

</script>

</body>

</html>