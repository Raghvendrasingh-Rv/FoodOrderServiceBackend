package com.FoodOrderBackend.foodOrderBackend.dto;

import java.time.LocalDateTime;

public class ErrorResponse {
    
    private boolean success;
    private String message;
    private Object data;
    private LocalDateTime timestamp;
    
    public ErrorResponse() {
        this.success = false;
        this.timestamp = LocalDateTime.now();
    }
    
    public ErrorResponse(String message) {
        this();
        this.message = message;
        this.data = null;
    }
    
    public ErrorResponse(String message, Object data) {
        this();
        this.message = message;
        this.data = data;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public Object getData() {
        return data;
    }
    
    public void setData(Object data) {
        this.data = data;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
