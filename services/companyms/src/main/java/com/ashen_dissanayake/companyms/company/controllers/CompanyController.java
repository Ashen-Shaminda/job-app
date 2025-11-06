package com.ashen_dissanayake.companyms.company.controllers;

import com.ashen_dissanayake.companyms.company.domain.entities.Company;
import com.ashen_dissanayake.companyms.company.services.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/companies")
public class CompanyController {
   CompanyService companyService;

   public CompanyController(CompanyService companyService) {
      this.companyService = companyService;
   }

   @GetMapping
   public ResponseEntity<List<Company>> getAllCompanies() {
      return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);
   }

   @PostMapping
   public ResponseEntity<String> createACompany(@RequestBody Company company) {
      companyService.createACompany(company);

      return new ResponseEntity<>("Record created successfully.", HttpStatus.CREATED);
   }

   @GetMapping(path = "/{companyId}")
   public ResponseEntity<Company> getACompany(@PathVariable Long companyId) {
      Company company = companyService.getACompanyById(companyId);

      if (company == null)
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      else
         return new ResponseEntity<>(company, HttpStatus.OK);
   }

   @PutMapping(path = "/{companyId}")
   public ResponseEntity<String> updateACompany(@PathVariable Long companyId, @RequestBody Company company) {
      companyService.updateACompany(companyId, company);

      return new ResponseEntity<>("Record updated successfully.", HttpStatus.OK);
   }

   @DeleteMapping(path = "/{companyId}")
   public ResponseEntity<String> deleteACompany(@PathVariable Long companyId) {
      if (companyService.deleteACompany(companyId))
         return new ResponseEntity<>("Record not found.", HttpStatus.NOT_FOUND);
      else
         return new ResponseEntity<>("Record deleted successfully.", HttpStatus.OK);
   }
}
