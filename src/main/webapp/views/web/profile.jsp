<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Profile</title>
</head>
<body>
<h3>Update Profile</h3>
<form method="post" action="${pageContext.request.contextPath}/web/profile"
      enctype="multipart/form-data">
    Full name: <input type="text" name="fullname" value="${user.fullname}"/><br/>
    Phone: <input type="text" name="phone" value="${user.phone}"/><br/>
    Image: <input type="file" name="imageFile"/><br/>
    <c:if test="${not empty user.image}">
        <img src="${pageContext.request.contextPath}/${user.image}" width="100"/>
    </c:if>
    <button type="submit">Update</button>
</form>
</body>
</html>
