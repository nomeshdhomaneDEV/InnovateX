package com.nomesh.autoassist.ModelClass;

public class AssistanceResponse {
    private Long requestId;
    private String status;
    private Long providerId;
    private String providerName;
    private double providerRating;
    private int eta;
    private double estimatedCost;
    private String problemType;

    public AssistanceResponse() {}

    public Long getRequestId() { return requestId; }
    public void setRequestId(Long requestId) { this.requestId = requestId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getProviderId() { return providerId; }
    public void setProviderId(Long providerId) { this.providerId = providerId; }

    public String getProviderName() { return providerName; }
    public void setProviderName(String providerName) { this.providerName = providerName; }

    public double getProviderRating() { return providerRating; }
    public void setProviderRating(double providerRating) { this.providerRating = providerRating; }

    public int getEta() { return eta; }
    public void setEta(int eta) { this.eta = eta; }

    public double getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(double estimatedCost) { this.estimatedCost = estimatedCost; }

    public String getProblemType() { return problemType; }
    public void setProblemType(String problemType) { this.problemType = problemType; }
}
