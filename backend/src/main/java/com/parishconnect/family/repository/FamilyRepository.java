
package com.parishconnect.family.repository;

import com.parishconnect.family.entity.Family;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FamilyRepository extends JpaRepository<Family, Long> {

    List<Family> findByFamilyUnitId(Long familyUnitId);
    boolean existsByFamilyUnitIdAndActiveTrue(Long familyUnitId);
}
