package com.ashen_dissanayake.companyms.company.services.impl;

import com.ashen_dissanayake.companyms.company.clients.ReviewClient;
import com.ashen_dissanayake.companyms.company.domain.dtos.ReviewMessageDto;
import com.ashen_dissanayake.companyms.company.domain.entities.Company;
import com.ashen_dissanayake.companyms.company.repositories.CompanyRepository;
import com.ashen_dissanayake.companyms.company.services.CompanyService;
import jakarta.ws.rs.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {
   CompanyRepository companyRepository;
   ReviewClient reviewClient;

   public CompanyServiceImpl(CompanyRepository companyRepository, ReviewClient reviewClient) {
      this.companyRepository = companyRepository;
      this.reviewClient = reviewClient;
   }

   @Override
   public List<Company> getAllCompanies() {
      return companyRepository.findAll();
   }

   @Override
   public Company getACompanyById(Long companyId) {
      return companyRepository.findById(companyId).orElse(null);
   }

   @Override
   public void createACompany(Company company) {
      companyRepository.save(company);
   }

   @Override
   public boolean updateACompany(Long companyId, Company updatedCompany) {
      Optional<Company> updateCompany = companyRepository.findById(companyId);

      if (updateCompany.isPresent()) {
         Company company = updateCompany.get();
         company.setName(updatedCompany.getName());
         company.setDescription(updatedCompany.getDescription());
//         company.setJobs(updatedCompany.getJobs());
         companyRepository.save(company);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean deleteACompany(Long companyId) {
      return companyRepository.existsById(companyId);

   }

   @Override
   public void updateACompanyRating(ReviewMessageDto reviewMessageDto) {
      System.out.println("Updating company rating for company ID: " + reviewMessageDto.getCompanyId());
      Company company = companyRepository.findById(reviewMessageDto.getCompanyId())
              .orElseThrow(() -> new NotFoundException("Company not found"));

      double averageRating = reviewClient.getAverageRating(reviewMessageDto.getCompanyId());
      company.setAverageRating(averageRating);
      companyRepository.save(company);
   }
}
