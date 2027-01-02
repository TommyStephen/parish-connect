package com.parishconnect.familyunit.repository;

import com.parishconnect.familyunit.entity.FamilyUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FamilyUnitRepository extends JpaRepository<FamilyUnit, Long> {

    List<FamilyUnit> findByParishId(Long parishId);
    boolean existsByParishIdAndName(Long parishId, String name);
    boolean existsByParishIdAndNumber(Long parishId, Integer number);
    boolean existsByParishIdAndNameAndIdNot(
            Long parishId, String name, Long id);

    boolean existsByParishIdAndNumberAndIdNot(
            Long parishId, Integer number, Long id);
    boolean existsByParishIdAndActiveTrue(Long parishId);


}