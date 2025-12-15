package com.example.demo.entity;

import java.time.LocalDateTime;

public class NotificationLog {
    private long id;
    private Broadcast broadcast;
    private String recipientEmail;
    private LocalDateTime sentOn;
    private String status;
    public NotificationLog() {
    }

}
