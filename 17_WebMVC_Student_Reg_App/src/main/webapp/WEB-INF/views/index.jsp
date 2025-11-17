<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Welcome Page</title>
</head>
<body>

<h3>Student Registration Form</h3>

<form:form action="save" modelAttribute="student" method="post">
    <table>

        <tr>
            <td>Name:</td>
            <td><form:input path="name" /></td>
        </tr>

        <tr>
            <td>Email:</td>
            <td><form:input path="email" /></td>
        </tr>

        <tr>
            <td>Gender:</td>
            <td>
                <form:radiobutton path="gender" value="Male" /> Male
                <form:radiobutton path="gender" value="Female" /> Female
            </td>
        </tr>

        <tr>
            <td>Course:</td>
            <td>
                <form:select path="course">
                    <form:option value="">-select-</form:option>
                    <form:options items="${courses}"/>
                </form:select>
            </td>
        </tr>

        <tr>
            <td>Timings:</td>
            <td>
                <form:checkboxes items="${timings}" path="timings"/>
            </td>
        </tr>

        <!-- Submit Button -->
        <tr>
            <td></td>
            <td><input type="submit" value="Register"></td>
        </tr>

    </table>
</form:form>
 <a href="viewStudents">viewStudents</a>
</body>
</html>
