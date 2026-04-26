package com.otavio.ministatus.entity;

import jakarta.validation.constraints.NotBlank;

public class CreateServiceRequest {
    
    @NotBlank
    private String name;

    @NotBlank
    private String url;

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}