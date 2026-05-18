package com.cfs.bms.repository;

import com.cfs.bms.model.Payment;
import com.cfs.bms.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ScreenRepository extends JpaRepository<Screen,Long> {
   Optional<Screen> findByTheaterId(Long theaterId);




}
