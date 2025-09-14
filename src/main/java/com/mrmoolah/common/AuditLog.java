package com.mrmoolah.audit;

public class AuditLog{
    private String id;
    private String userId;
    private String action;
    private String timestamp;
    private String metadata;

    // Constructors


    public AuditLog( String userId, String action, String details) {
        this.userId = userId;
        this.action = action;
        this.metadata = details;

    }



    // Getters
    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getAction() {
        return action;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getMetadata() {
        return metadata;
    }
