<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!-- Include CSS riêng cho trang Room -->
<link rel="stylesheet" type="text/css" href="css/room.css">

<!-- Small Banner -->
<div class="room-banner">
    <h2>Explore Our <span class="pink-text">Rooms</span></h2>
    <p>Choose your perfect stay at Pink Aura Hotel</p>
</div>

<!-- Room List -->
<div class="room-container">
    <div class="room-card">
        <img src="images/room1.jpg" alt="Deluxe Room">
        <h2>Deluxe Room</h2>
        <p class="price">$120 / night</p>
        <div class="room-buttons">
            <a href="roomDetail.jsp?room=deluxe" class="detail-btn">Detail</a>
            <a href="booking.jsp?room=deluxe" class="book-btn">Book Now</a>
        </div>
    </div>

    <div class="room-card">
        <img src="images/room2.jpg" alt="Suite Room">
        <h2>Suite Room</h2>
        <p class="price">$200 / night</p>
        <div class="room-buttons">
            <a href="roomDetail.jsp?room=deluxe" class="detail-btn">Detail</a>
            <a href="booking.jsp?room=deluxe" class="book-btn">Book Now</a>
        </div>
    </div>

    <div class="room-card">
        <img src="images/room3.jpg" alt="Standard Room">
        <h2>Standard Room</h2>
        <p class="price">$80 / night</p>
        <div class="room-buttons">
            <a href="roomDetail.jsp?room=deluxe" class="detail-btn">Detail</a>
            <a href="booking.jsp?room=deluxe" class="book-btn">Book Now</a>
        </div>
    </div>
</div>
