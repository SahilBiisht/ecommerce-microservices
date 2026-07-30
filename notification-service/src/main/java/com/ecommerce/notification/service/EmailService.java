package com.ecommerce.notification.service;
import com.ecommerce.notification.kafka.consumer.StockLowEvent;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import jakarta.mail.internet.MimeMessage;

import com.ecommerce.notification.kafka.consumer.PaymentProcessedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    /**
     * Handles the payment event: builds email content and sends to all recipients
     */
    public void handlePaymentEvent(PaymentProcessedEvent event) {

        String eventName = " Iphone shoppping";   // example
        String payerName = "Shraddha Sharma";        // example
        double amount = 50;                 // example
            sendPaymentNotification("shraddhaluvsharma@gmail.com",event, eventName, payerName, amount);
        System.out.println("Emails sent for transaction: " + event.getTransactionId());
    }

    public void handleStockLow(StockLowEvent event) {

        String productId = event.getProductId();
        Integer remaining = event.getRemaining();
        sendStockLowNotification("shraddhaluvsharma@gmail.com", productId, remaining);
        System.out.println("Stock low email sent for product: " + productId);
    }

    /**
     * Send single HTML email to one recipient
     */
    private void sendPaymentNotification(String to, PaymentProcessedEvent event, String eventName, String payerName, double amount) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            // Build HTML content including payment details
            String content = "<p>Dear Shraddha,</p>"
                    + "<p>Payment has been received for the event: <b>" + eventName + "</b>.</p>"
                    + "<p>Paid by: <b>" + payerName + "</b><br/>"
                    + "Amount: <b>$" + amount + "</b></p>"
                    + "<table border='1' cellpadding='5' cellspacing='0'>"
                    + "<tr><td><b>Order ID</b></td><td>" + event.getOrderId() + "</td></tr>"
                    + "<tr><td><b>Transaction ID</b></td><td>" + event.getTransactionId() + "</td></tr>"
                    + "<tr><td><b>Payment Status</b></td><td>" + event.getStatus() + "</td></tr>"
                    + "</table>"
                    + "<br/><p>Thank you!</p>";

            helper.setTo(to);
            helper.setSubject("Payment Received for " + eventName);
            helper.setText(content, true); // true = HTML

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void sendStockLowNotification(String to, String productId, Integer remaining) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            String content = "<p>Dear Admin,</p>"
                    + "<p>⚠️ Stock is running low for the following product:</p>"
                    + "<table border='1' cellpadding='5' cellspacing='0'>"
                    + "<tr><td><b>Product ID</b></td><td>" + productId + "</td></tr>"
                    + "<tr><td><b>Remaining Quantity</b></td><td>" + remaining + "</td></tr>"
                    + "</table>"
                    + "<br/><p>Please restock soon.</p>";

            helper.setTo(to);
            helper.setSubject("⚠️ Stock Low Alert for Product " + productId);
            helper.setText(content, true);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}