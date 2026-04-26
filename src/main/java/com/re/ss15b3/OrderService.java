package com.re.ss15b3;

import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrderHistory(Long userId, String status, int page, String sortBy, String direction) {
        // BẪY 1: Tràn viền phân trang
        if (page < 0) page = 0;

        // BẪY 2: Lỗi tham số sắp xếp
        Sort sort;
        try {
            sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
            List<String> validFields = List.of("createdAt", "totalPrice", "id");
            if (!validFields.contains(sortBy)) {
                sort = Sort.by("createdAt").descending();
            }
        } catch (Exception e) {
            sort = Sort.by("createdAt").descending();
        }

        Pageable pageable = PageRequest.of(page, 10, sort);

        Page<Order> orderPage;
        if (status != null && !status.equals("ALL")) {
            orderPage = orderRepository.findAllByUserIdAndStatus(userId, status, pageable);
        } else {
            orderPage = orderRepository.findAllByUserId(userId, pageable);
        }

        // BẪY 1: Nếu trang quá lớn ---
        if (page >= orderPage.getTotalPages() && orderPage.getTotalPages() > 0) {
            page = orderPage.getTotalPages() - 1;
            pageable = PageRequest.of(page, 10, sort);
            return orderRepository.findAllByUserIdAndStatus(userId, status, pageable);
        }

        return orderPage;
    }
}