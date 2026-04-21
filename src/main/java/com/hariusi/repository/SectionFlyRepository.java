package com.hariusi.repository;

import com.hariusi.model.SectionFly;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SectionFlyRepository extends JpaRepository<SectionFly, Long> {
    List<SectionFly> findBySectionId(Long sectionId);
}