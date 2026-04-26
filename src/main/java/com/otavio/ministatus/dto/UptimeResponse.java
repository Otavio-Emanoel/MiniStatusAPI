package com.otavio.ministatus.dto;

public class UptimeResponse {

    private String serviceName;
    private long totalChecks;
    private long upChecks;
    private long downChecks;
    private double uptimePercentage;

    public UptimeResponse(
            String serviceName,
            long totalChecks,
            long upChecks,
            long downChecks,
            double uptimePercentage
    ) {
        this.serviceName = serviceName;
        this.totalChecks = totalChecks;
        this.upChecks = upChecks;
        this.downChecks = downChecks;
        this.uptimePercentage = uptimePercentage;
    }

    public String getServiceName() {
        return serviceName;
    }

    public long getTotalChecks() {
        return totalChecks;
    }

    public long getUpChecks() {
        return upChecks;
    }

    public long getDownChecks() {
        return downChecks;
    }

    public double getUptimePercentage() {
        return uptimePercentage;
    }
}