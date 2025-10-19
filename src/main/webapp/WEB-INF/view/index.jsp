<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Bootstrap Example</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-Q2kMbjoD5lD4+N0h8C9vQ+2+P0YyT9bz/8Jj6BzK9y9L3pE4fJ/1ZPfX2tHq2gE5" crossorigin="anonymous">

</head>
<body>

  <div class="container">
   
                  <h3 class="pb-3 pt-3">Report Application</h3>
   
          <form:form  action="/searchdata" modelAttribute="search" method="POST">
   
                 <table>
                         <tr>
                              <td>Plan Name</td>
                              <td><form:select path="planName">
                              <form:option value="">-Select-</form:option>
                              <form:options items="${names}"/>
                              </form:select></td>
                              
                               <td>Plan Status</td>
                              <td><form:select path="planStatus">
                              <form:option value="">-Select-</form:option>
                              <form:options items="${status}"/>
                              </form:select></td>
                              
                              <td>Gender:</td>
                              <td>
                                    <form:select path="gender">  
                                    <form:option value="">-Select-</form:option>
                                     <form:option value="Male">Male</form:option>
                                      <form:option value="Fe-Male">Fe-Male</form:option>
                                      </form:select> 
                              </td>
                              
                         </tr>
                         
                         <tr>
                             <td>Start Date</td>
                              <td><form:input path="startDate"  type="date"/></td>
                               <td>End Date:</td>
                                <td><form:input path="endDate" type="date"/></td>
                          </tr>
                         <tr>
                         <td><a href="/">Reset</a></td>
                          <td>
                            <input type="submit" value="Search" class="btn btn-primary"/>
                          </td>
                          </tr>
   
   
   
                 </table>
   
  </form:form>
  
                                              <hr/>
                                              
                                              <table class="table table-striped table-hover">
                                              
                                              <thead>
                                              
                                                   <tr>
                                                   <th>Id</th>
                                                   <th>HolderName </th>
                                                   <th>PlanName </th>
                                                   <th>PlanStatus </th>
                                                   <th>Gender </th>
                                                   <th>Startdate </th>
                                                   <th>EndDate </th>
                                                  
                                                   
                                                   </tr>
                                              
                                              
                                              </thead>
                                              
                                              <tbody>
                                                     
                                                     <c:forEach items="${plans}" var="plan" varStatus="index">
                                                     <tr>
                                                     
                                                         <td>${index.count}</td>
                                                         <td>${plan.citizenName}</td>
                                                         <td>${plan.planName}</td>
                                                         <td>${plan.planStatus}</td>
                                                         <td>${plan.gender}</td>
                                                         <td>${plan.planStartDate}</td>
                                                         <td>${plan.planEndDate}</td>
                                                         
                                                     </tr>
                                                     
                                                     </c:forEach>
                                              
                                              <c:if test="${empty plans}">
                                              <tr>
                                              <td colspan="8" class="text-center text-danger">
                                                    <h1>no report</h1>
                                              </td>
                                              </tr>
                                              </c:if>
                                              
                                              
                                              </tbody>
                                              
                                              </table>
                                              
                                              
                                              
                                              
                                               <hr/>
                         <p class="text-success">${msg} </p>
          Export: <a href="excel">Excel</a>   <a href="pdf">PDF</a>
  
  </div>

  <!-- Bootstrap JS (with Popper) -->
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-ENjdO4Dr2bkBIFxQpeo4Ff6V7F0p2vhA2N4z0FFwR3q5DkQ/6LrJXY+t0t1eLk+M" crossorigin="anonymous"></script>
</body>
</html>