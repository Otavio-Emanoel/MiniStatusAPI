package com.otavio.ministatus.controller;

import com.otavio.ministatus.dto.CreateServiceRequest;
import com.otavio.ministatus.dto.UptimeResponse;
import com.otavio.ministatus.entity.MonitoredService;
import com.otavio.ministatus.entity.ServiceCheck;
import com.otavio.ministatus.service.MonitoredServiceService;
import com.otavio.ministatus.service.ServiceCheckService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class MonitoredServiceController {

    private final MonitoredServiceService monitoredServiceService;
    private final ServiceCheckService serviceCheckService;

    public MonitoredServiceController(MonitoredServiceService monitoredServiceService, ServiceCheckService serviceCheckService) {
        this.monitoredServiceService = monitoredServiceService;
        this.serviceCheckService = serviceCheckService;
    }

    @PostMapping
    public MonitoredService create(@Valid @RequestBody CreateServiceRequest request) {
        return monitoredServiceService.create(request);
    }

    @GetMapping
    public List<MonitoredService> findAll() {
        return monitoredServiceService.findAll();
    }

    @GetMapping("/{id}")
    public MonitoredService findById(@PathVariable Long id) {
        return monitoredServiceService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        monitoredServiceService.delete(id);
    }

    @PostMapping("/{id}/check")
    public ServiceCheck check(@PathVariable Long id) {
        return serviceCheckService.checkService(id);
    }

    @GetMapping("/{id}/checks")
    public List<ServiceCheck> getChecks(@PathVariable Long id) {
        return serviceCheckService.getChecks(id);
    }

    @GetMapping("/{id}/uptime")
    public UptimeResponse getUptime(@PathVariable Long id) {
        return serviceCheckService.getUptime(id);
    }
}
