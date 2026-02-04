package model;

public class Request {
    private String requestId;
    private String createdBy;
    private String status;

    public Request(String requestId, String createdBy, String status) {
        this.requestId = requestId;
        this.createdBy = createdBy;
        this.status = status;
    }

    public String toCSV() {
        return requestId + "," + createdBy + "," + status;
    }

    public String getRequestId() {
        return requestId;
    }

    public void approve() {
        this.status = "APPROVED";
    }
}
