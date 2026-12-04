package com.vitalcare.repository;

import com.vitalcare.entity.CustomerOrder;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
    List<CustomerOrder> findByPatientIdOrderByCreatedAtDesc(Long patientId);
    long countByPatientId(Long patientId);
}
