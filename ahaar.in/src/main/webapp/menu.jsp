<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ahaar.in.DAOimpl.MenuImpl, java.util.*, ahaar.in.Models.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AHAAR</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f8f9fa;
        margin: 0;
        padding: 20px;
    }
    .menu-card {
        display: flex;
        background-color: #fff;
        border-radius: 12px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
        margin-bottom: 20px;
        overflow: hidden;
        transition: transform 0.2s;
    }
    .menu-card:hover {
        transform: scale(1.01);
    }
    .menu-img {
        width: 200px;
        height: 150px;
        object-fit: cover;
    }
    .menu-details {
        padding: 15px;
        display: flex;
        flex-direction: column;
        justify-content: space-between;
    }
    .menu-name {
        font-size: 20px;
        font-weight: bold;
        margin-bottom: 8px;
    }
    .menu-rating {
        color: #ff9800;
        font-weight: 600;
        margin-bottom: 5px;
    }
    .menu-price {
        color: #333;
        font-size: 18px;
        font-weight: bold;
    }
</style>
</head>
<body>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    MenuImpl menu = new MenuImpl();
    List<MenuPojo> list = menu.getAllMenuByResturent(id);

    for(MenuPojo x : list) {
%>
    <div class="menu-card">
        <img src="<%= x.getImagePath() %>" class="menu-img" alt="Food Image">
        <div class="menu-details">
            <div class="menu-name"><%= x.getItemName() %></div>
            <div class="menu-rating">⭐ <%= x.getRating() %>/5</div>
            <div class="menu-price">₹<%= x.getPrice() %></div>
        </div>
    </div>
<%
    }
%>

</body>
</html>
