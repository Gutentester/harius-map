package com.hariusi.repository;

import com.hariusi.model.RiverSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiverSectionRepository extends JpaRepository<RiverSection, Long> {
}