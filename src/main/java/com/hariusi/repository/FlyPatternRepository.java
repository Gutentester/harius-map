package com.hariusi.repository;

import com.hariusi.model.FlyPattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlyPatternRepository extends JpaRepository<FlyPattern, Long> {
}