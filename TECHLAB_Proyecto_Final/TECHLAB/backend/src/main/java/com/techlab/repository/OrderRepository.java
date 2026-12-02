package com.techlab.repository;

import com.techlab.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface OrderRepository extends JpaRepository<CustomerOrder, Integer> {
    List<CustomerOrder> findByUsuarioIdOrderByFechaDesc(Integer usuarioId);
}