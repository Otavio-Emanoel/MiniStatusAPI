package com.otavio.ministatus.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ServiceCheck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private CheckStatus status;

    private Integer statusCode;
    private Long responseTimeMs;

    @Column(length = 1000)
    private String errorMessage;

    private LocalDateTime checkedAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "service_id")
    @JsonIgnore
    private MonitoredService service;

    public Long getId() {
        return id;
    }

    public CheckStatus getStatus() {
        return status;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public Long getResponseTimeMs() {
        return responseTimeMs;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public MonitoredService getService() {
        return service;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStatus(CheckStatus status) {
        this.status = status;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public void setResponseTimeMs(Long responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public void setCheckedAt(LocalDateTime checkedAt) {
        this.checkedAt = checkedAt;
    }

    public void setService(MonitoredService service) {
        this.service = service;
    }
}