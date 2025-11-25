package com.aub.campusconnect.service;

import com.aub.campusconnect.entity.Event;
import com.aub.campusconnect.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final JavaMailSender mailSender;

    // default from address if not set in properties
    @Value("${app.mail.from:no-reply@campusconnect.com}")
    private String fromAddress;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // 1) Student registered successfully
    public void sendEventRegistrationConfirmation(User student, Event event) {
        if (student.getEmail() == null || student.getEmail().isBlank()) return;

        String subject = "Event Registration Confirmed – " + event.getTitle();
        String text =
                "Hi " + student.getUsername() + ",\n\n" +
                "You have successfully registered for \"" + event.getTitle() + "\".\n\n" +
                "Date & Time: " + event.getDateTime() + "\n" +
                "Location: " + event.getLocation() + "\n\n" +
                "If you can’t attend, please cancel your registration before the event date.";

        sendEmail(student.getEmail(), subject, text);
    }

    // 2) Student cancelled registration
    public void sendEventCancellationConfirmation(User student, Event event) {
        if (student.getEmail() == null || student.getEmail().isBlank()) return;

        String subject = "Event Registration Cancelled – " + event.getTitle();
        String text =
                "Hi " + student.getUsername() + ",\n\n" +
                "Your registration for \"" + event.getTitle() + "\" has been cancelled.\n\n" +
                "If this was a mistake, you can register again if there are still available spots.";

        sendEmail(student.getEmail(), subject, text);
    }

    // 3) Club manager notified when new student joins event
    public void notifyManagerNewRegistration(User manager, User student, Event event) {
        if (manager == null || manager.getEmail() == null || manager.getEmail().isBlank()) return;

        String subject = "New Registration for Your Event – " + event.getTitle();
        String text =
                "Hi " + manager.getUsername() + ",\n\n" +
                "A new student has registered for your event \"" + event.getTitle() + "\".\n\n" +
                "Student: " + student.getUsername() + " (" + student.getEmail() + ")\n\n" +
                "You can view the full participant list in CampusConnect.";

        sendEmail(manager.getEmail(), subject, text);
    }

    // low-level helper
    private void sendEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
        } catch (Exception e) {
            // For demo: don't crash app if mail fails; just log
            System.out.println("[EMAIL FAILED] to=" + to + " subject=" + subject +
                               " reason=" + e.getMessage());
        }
    }
}
