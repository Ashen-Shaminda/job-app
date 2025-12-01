package com.ashen_dissanayake.companyms.company.services;

import com.ashen_dissanayake.companyms.company.domain.dtos.ReviewMessageDto;
import com.ashen_dissanayake.companyms.company.domain.entities.Company;

import java.util.List;

public interface CompanyService {
   List<Company> getAllCompanies();

   Company getACompanyById(Long companyId);

   void createACompany(Company company);

   boolean updateACompany(Long companyId, Company updatedCompany);

   boolean deleteACompany(Long companyId);

   public void updateACompanyRating(ReviewMessageDto reviewMessageDto);
}
