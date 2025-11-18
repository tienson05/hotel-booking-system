<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!-- Include CSS riêng cho trang Contact -->
<link rel="stylesheet" type="text/css" href="css/contact.css">

<!-- Banner -->
<div class="contact-banner">
    <h2>Contact <span class="pink-text">Us</span></h2>
    <p>We'd love to hear from you!</p>
</div>

<!-- Contact Content -->
<div class="contact-container">

    <!-- Contact Form -->
    <div class="contact-form">
        <h3>Send us a Message</h3>
        <form action="sendContact" method="post">
            <input type="text" name="name" placeholder="Your Name" required>
            <input type="email" name="email" placeholder="Your Email" required>
            <input type="text" name="subject" placeholder="Subject" required>
            <textarea name="message" rows="5" placeholder="Your Message" required></textarea>
            <button type="submit" class="submit-btn">Send Message</button>
        </form>
    </div>

    <!-- Contact Info -->
    <div class="contact-info">
        <h3>Our Contact Info</h3>
        <p><strong>Address:</strong> 123 Pink Aura Street, City, Country</p>
        <p><strong>Phone:</strong> +1 234 567 890</p>
        <p><strong>Email:</strong> info@pinkaura.com</p>
        <p><strong>Working Hours:</strong> Mon - Sun: 08:00 - 20:00</p>
    </div>

</div>
