package com.telecom.mobileplan.email;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

	private final JavaMailSender mailSender;

	public EmailServiceImpl(JavaMailSender mailSender) {
		this.mailSender = mailSender;
	}

	@Override
	public void sendOtpEmail(String toEmail, String otp, String purpose) {

		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(toEmail);
		message.setSubject("OTP for " + purpose);
		message.setText("Dear User,\n\n" + "Your OTP for " + purpose + " is: " + otp + "\n\n"
				+ "Valid for 5 minutes.\n\n" + "Regards,\nTelecom App");

		mailSender.send(message);
	}

	@Override
	public void sendOrderConfirmation(String toEmail, String userName, String planName, String amount, String orderId) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(toEmail);
			message.setSubject("Recharge Successful - Order #" + orderId);
			message.setText("Dear " + userName + ",\n\n" + "Your recharge was successful!\n\n"
					+ "--------------------------------\n" + "Plan: " + planName + "\n" + "Amount Paid: ₹" + amount
					+ "\n" + "Order ID: " + orderId + "\n" + "--------------------------------\n\n"
					+ "Your benefits are now active. You can view your invoice in the app.\n\n" + "Thank you,\n"
					+ "MyPlan Telecom Team");

			mailSender.send(message);
			System.out.println("✅ Order confirmation email sent to " + toEmail);
		} catch (Exception e) {
			// Log error but don't fail the transaction
			System.err.println("⚠ Failed to send email: " + e.getMessage());
		}

	}
}
