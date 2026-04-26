package com.otavio.ministatus.service;

import com.otavio.ministatus.dto.UptimeResponse;
import com.otavio.ministatus.entity.CheckStatus;
import com.otavio.ministatus.entity.MonitoredService;
import com.otavio.ministatus.entity.ServiceCheck;
import com.otavio.ministatus.repository.MonitoredServiceRepository;
import com.otavio.ministatus.repository.ServiceCheckRepository;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

@Service
public class ServiceCheckService {

    private final ServiceCheckRepository checkRepository;
    private final MonitoredServiceRepository serviceRepository;

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    public ServiceCheckService(
            ServiceCheckRepository checkRepository,
            MonitoredServiceRepository serviceRepository
    ) {
        this.checkRepository = checkRepository;
        this.serviceRepository = serviceRepository;
    }

    public ServiceCheck checkService(Long serviceId) {
        MonitoredService service = serviceRepository.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        ServiceCheck check = new ServiceCheck();
        check.setService(service);

        long start = System.nanoTime();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(service.getUrl()))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            long end = System.nanoTime();
            long responseTimeMs = (end - start) / 1_000_000;

            int statusCode = response.statusCode();

            check.setStatusCode(statusCode);
            check.setResponseTimeMs(responseTimeMs);

            if (statusCode >= 200 && statusCode < 400) {
                check.setStatus(CheckStatus.UP);
            } else {
                check.setStatus(CheckStatus.DOWN);
                check.setErrorMessage("Unexpected status code: " + statusCode);
            }

        } catch (Exception error) {
            long end = System.nanoTime();
            long responseTimeMs = (end - start) / 1_000_000;

            check.setStatus(CheckStatus.DOWN);
            check.setResponseTimeMs(responseTimeMs);
            check.setErrorMessage(error.getMessage());
        }

        return checkRepository.save(check);
    }

    public List<ServiceCheck> getChecks(Long serviceId) {
        return checkRepository.findByServiceIdOrderByCheckedAtDesc(serviceId);
    }

    public UptimeResponse getUptime(Long serviceId) {
        MonitoredService service = serviceRepository.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        List<ServiceCheck> checks = checkRepository.findByServiceIdOrderByCheckedAtDesc(serviceId);

        long totalChecks = checks.size();

        long upChecks = checks.stream()
                .filter(check -> check.getStatus() == CheckStatus.UP)
                .count();

        long downChecks = totalChecks - upChecks;

        double uptimePercentage = totalChecks > 0
                ? (upChecks * 100.0) / totalChecks
                : 0.0;

        return new UptimeResponse(
                service.getName(),
                totalChecks,
                upChecks,
                downChecks,
                uptimePercentage
        );
    }
}