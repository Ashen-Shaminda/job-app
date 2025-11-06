package com.ashen_dissanayake.companyms.company.repositories;

import com.ashen_dissanayake.companyms.company.domain.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
