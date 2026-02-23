package com.telangana.kitchen.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.telangana.kitchen.model.Order;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT COUNT(o) FROM Order o")
    Long getTotalOrders();

    @Query("SELECT SUM(o.totalAmount) FROM Order o")
    Double getTotalSales();

    @Query(value = "SELECT SUM(total_amount) FROM orders WHERE DATE(order_time) = CURDATE()", nativeQuery = true)
    Double getTodaySales();

    // Fixed to match the variable name in Order.java
    List<Order> findByOrderTimeBetween(LocalDateTime start, LocalDateTime end);

    @Query(value = "SELECT DATE(order_time), SUM(total_amount) FROM orders GROUP BY DATE(order_time)", nativeQuery = true)
    List<Object[]> getDailySales();
}