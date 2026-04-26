package com.re.ss15b3;

import jakarta.persistence.criteria.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findAllByUserIdAndStatus(Long userId, String status, Pageable pageable);

    // Trường hợp không lọc status
    Page<Order> findAllByUserId(Long userId, Pageable pageable);
}
