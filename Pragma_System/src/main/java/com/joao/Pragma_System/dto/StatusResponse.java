package com.joao.Pragma_System.dto;

public class StatusResponse {
    private String status;
    private String version;
    private String timestamp;

    public StatusResponse(String status, String version, String timestamp) {
        this.status = status;
        this.version = version;
        this.timestamp = timestamp;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
