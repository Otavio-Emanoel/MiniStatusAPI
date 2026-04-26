package com.otavio.ministatus.repository;

import com.otavio.ministatus.entity.ServiceCheck;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceCheckRepository extends JpaRepository<ServiceCheck, Long> {
    List<ServiceCheck> findByServiceIdOrderByCheckedAtDesc(Long serviceId);
}