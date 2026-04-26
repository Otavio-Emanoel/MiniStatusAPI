package com.otavio.ministatus.service;

import com.otavio.ministatus.dto.CreateServiceRequest;
import com.otavio.ministatus.entity.MonitoredService;
import com.otavio.ministatus.repository.MonitoredServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MonitoredServiceService {

    private final MonitoredServiceRepository repository;

    public MonitoredServiceService(MonitoredServiceRepository repository) {
        this.repository = repository;
    }

    public MonitoredService create(CreateServiceRequest request) {
        MonitoredService service = new MonitoredService();
        service.setName(request.getName());
        service.setUrl(request.getUrl());
        return repository.save(service);
    }

    public List<MonitoredService> findAll() {
        return repository.findAll();
    }

    public MonitoredService findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Service not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}