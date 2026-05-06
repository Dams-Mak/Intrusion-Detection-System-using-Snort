<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib prefix="s" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Intrusion Detection</title>
<link href="/css/modal.css" rel="stylesheet" type="text/css">
<style type="text/css">
	input[type=text], input[type=password] {
    width: 100%;
    padding: 12px 20px;
    margin: 8px 0;
    display: inline-block;
    border: 1px solid #ccc;
    box-sizing: border-box;
	
}

/* Set a style for all buttons */
button {
    background-color: #4CAF50;
    color: white;
    padding: 14px 20px;
    margin: 8px 0;
    border: none;
    cursor: pointer;
    width: 100%;
}

/* Extra styles for the cancel button */
.cancelbtn {
    width: auto;
    padding: 10px 18px;
    background-color: #f44336;
}

/* Center the image and position the close button */
.imgcontainer {
    text-align: center;
    margin: 24px 0 12px 0;
    position: relative;
}

img.avatar {
    width: 40%;
    border-radius: 50%;
}

.container {
    padding: 40px;
}

span.psw {
    float: right;
    padding-top: 16px;
}

/* The Modal (background) */
.modal {
    display: none; /* Hidden by default */
    position: fixed; /* Stay in place */
    z-index: 1; /* Sit on top */
    left: 0;
    top: 0;
    width: 100%; /* Full width */
    height: 100%; /* Full height */
    overflow: auto; /* Enable scroll if needed */
    background-color: rgb(0,0,0); /* Fallback color */
    background-color: rgba(0,0,0,0.4); /* Black w/ opacity */
    padding-top: 60px;
}

/* Modal Content/Box */
.modal-content {
    background-color: #fefefe;
    margin: 5% auto 15% auto; /* 5% from the top, 15% from the bottom and centered */
    border: 1px solid #888;
    width: 80%; /* Could be more or less, depending on screen size */
}

/* The Close Button (x) */
.close {
    position: absolute;
    right: 25px;
    top: 0;
    color: #000;
    font-size: 35px;
    font-weight: bold;
}

.close:hover,
.close:focus {
    color: red;
    cursor: pointer;
}

/* Add Zoom Animation */
.animate {
    -webkit-animation: animatezoom 0.6s;
    animation: animatezoom 0.6s
}

@-webkit-keyframes animatezoom {
    from {-webkit-transform: scale(0)} 
    to {-webkit-transform: scale(1)}
}
    
@keyframes animatezoom {
    from {transform: scale(0)} 
    to {transform: scale(1)}
}

/* Change styles for span and cancel button on extra small screens */
@media screen and (max-width: 300px) {
    span.psw {
       display: block;
       float: none;
    }
    .cancelbtn {
       width: 100%;
    }
     .error {
        color: red; font-weight: bold;
    }
    
}
</style>
</head>
<body onLoad="document.getElementById('id01').style.display='block'">



<div id="id01" class="modal">
  
  <s:form class="modal-content animate" action="saveForm" name="saveForm" method="POST" style="border: 1px solid black; width:30%; border-radius: 10px" >
    <div class="imgcontainer">
    <img alt="Intrusion Detection" src="images/charusat.png" style="border: 5px solid green; height: 100px; width: 400px; margin-top: 1px; margin-left: 10px; border-radius: 10px">
    
      <span onClick="document.getElementById('id01').style.display='none'" class="close" title="Close Modal"></span>
      </div>

    <div class="container">
      <label><b>First Name</b></label>
      <input type="text" placeholder="EX : Daminee" name="FName" pattern="^[A-Za-z]{3,}$" required>
      <s:errors path="fName" cssClass="error"/>
	  
	  
	  <label><b>Last Name</b></label>
      <input type="text" placeholder="EX : Purohit" name="LName" pattern="^[A-Za-z]{3,}$" required>
	  <s:errors path="lName" cssClass="error"/>
	  
	  <label><b>Email id</b></label>
      <input type="text" placeholder="EX : mahesh@gmail.com" name="email" pattern="^[a-zA-Z0-9.!#$%&*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$" required>
	  <s:errors path="email" cssClass="error"/>
	  <label><b>Enter Password</b></label>
      <input type="password" placeholder="EX : Mn987654321" name="password" pattern="^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#?!@$%^&*-]).{8,}$" required>
	  <s:errors path="password" cssClass="error"/>
	  
	  <label><b>Enter Confirm Password</b></label>
      <input type="password" placeholder="EX : Mn987654321" name="confirmPassword" required>
      <s:errors path="confirmpassword" cssClass="error"/>
    
	  <button type="submit">Submit</button>
    </div>
<div class="container" style="background-color:#f1f1f1">
      <button type="button" onClick="document.getElementById('id01').style.display='none'" class="cancelbtn">Cancel</button>
      
    </div>
  </s:form>
</div>

<script>
// Get the modal
var modal = document.getElementById('id01');

// When the user clicks anywhere outside of the modal, close it
window.onclick = function(event) {
    if (event.target == modal) {
        modal.style.display = "none";
    }
}
</script>

</body>

</html>