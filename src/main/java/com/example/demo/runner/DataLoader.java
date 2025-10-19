package com.example.demo.runner;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.CitizenPlan;
import com.example.demo.repo.CitizenRepo;
@Component
public class DataLoader implements ApplicationRunner {

	@Autowired
	private CitizenRepo repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		  
		
		repo.deleteAll();
		
		CitizenPlan c1 = new CitizenPlan();
        c1.setCitizenName("John");
        c1.setGender("Male");
        c1.setPlanName("Cash");
        c1.setPlanStatus("Approved");
        c1.setPlanStartDate(LocalDate.now());
        c1.setPlanEndDate(LocalDate.now().plusMonths(6));
        c1.setBenefitAmt(5000.0);

        CitizenPlan c2 = new CitizenPlan();
        c2.setCitizenName("Ranga");
        c2.setGender("Male");
        c2.setPlanName("Cash");
        c2.setPlanStatus("Denied");
        c2.setPlanStartDate(LocalDate.now().minusMonths(4));
        c2.setPlanEndDate(LocalDate.now().plusMonths(6));
        c2.setBenefitAmt(7000.0);

        CitizenPlan c3 = new CitizenPlan();
        c3.setCitizenName("Chitti");
        c3.setGender("Female");
        c3.setPlanName("Cash");
        c3.setPlanStatus("Terminated");
        c3.setPlanStartDate(LocalDate.now().minusMonths(5));
        c3.setPlanEndDate(LocalDate.now().plusMonths(7));
        c3.setBenefitAmt(6000.0);

        CitizenPlan c4 = new CitizenPlan();
        c4.setCitizenName("Ajay");
        c4.setGender("Male");
        c4.setPlanName("Cash");
        c4.setPlanStatus("Approved");
        c4.setPlanStartDate(LocalDate.now());
        c4.setPlanEndDate(LocalDate.now().plusMonths(5));
        c4.setBenefitAmt(4500.0);

        CitizenPlan c5 = new CitizenPlan();
        c5.setCitizenName("Meena");
        c5.setGender("Female");
        c5.setPlanName("Cash");
        c5.setPlanStatus("Denied");
        c5.setPlanStartDate(LocalDate.now().minusMonths(3));
        c5.setPlanEndDate(LocalDate.now().plusMonths(6));
        c5.setBenefitAmt(5500.0);

        // ---- FOOD plan data ----
        CitizenPlan c6 = new CitizenPlan();
        c6.setCitizenName("Anu");
        c6.setGender("Female");
        c6.setPlanName("Food");
        c6.setPlanStatus("Approved");
        c6.setPlanStartDate(LocalDate.now());
        c6.setPlanEndDate(LocalDate.now().plusMonths(3));
        c6.setBenefitAmt(2000.0);

        CitizenPlan c7 = new CitizenPlan();
        c7.setCitizenName("Ravi");
        c7.setGender("Male");
        c7.setPlanName("Food");
        c7.setPlanStatus("Denied");
        c7.setPlanStartDate(LocalDate.now().minusMonths(2));
        c7.setPlanEndDate(LocalDate.now().plusMonths(4));
        c7.setBenefitAmt(2500.0);

        CitizenPlan c8 = new CitizenPlan();
        c8.setCitizenName("Radha");
        c8.setGender("Female");
        c8.setPlanName("Food");
        c8.setPlanStatus("Terminated");
        c8.setPlanStartDate(LocalDate.now().minusMonths(5));
        c8.setPlanEndDate(LocalDate.now().plusMonths(6));
        c8.setBenefitAmt(1800.0);

        CitizenPlan c9 = new CitizenPlan();
        c9.setCitizenName("Sita");
        c9.setGender("Female");
        c9.setPlanName("Food");
        c9.setPlanStatus("Approved");
        c9.setPlanStartDate(LocalDate.now());
        c9.setPlanEndDate(LocalDate.now().plusMonths(6));
        c9.setBenefitAmt(3000.0);

        CitizenPlan c10 = new CitizenPlan();
        c10.setCitizenName("Manoj");
        c10.setGender("Male");
        c10.setPlanName("Food");
        c10.setPlanStatus("Denied");
        c10.setPlanStartDate(LocalDate.now().minusMonths(1));
        c10.setPlanEndDate(LocalDate.now().plusMonths(3));
        c10.setBenefitAmt(2200.0);

        // ---- MEDICAL plan data ----
        CitizenPlan c11 = new CitizenPlan();
        c11.setCitizenName("Suresh");
        c11.setGender("Male");
        c11.setPlanName("Medical");
        c11.setPlanStatus("Approved");
        c11.setPlanStartDate(LocalDate.now());
        c11.setPlanEndDate(LocalDate.now().plusMonths(12));
        c11.setBenefitAmt(12000.0);

        CitizenPlan c12 = new CitizenPlan();
        c12.setCitizenName("Priya");
        c12.setGender("Female");
        c12.setPlanName("Medical");
        c12.setPlanStatus("Denied");
        c12.setPlanStartDate(LocalDate.now().minusMonths(3));
        c12.setPlanEndDate(LocalDate.now().plusMonths(9));
        c12.setBenefitAmt(15000.0);

        CitizenPlan c13 = new CitizenPlan();
        c13.setCitizenName("Arjun");
        c13.setGender("Male");
        c13.setPlanName("Medical");
        c13.setPlanStatus("Terminated");
        c13.setPlanStartDate(LocalDate.now().minusMonths(10));
        c13.setPlanEndDate(LocalDate.now().plusMonths(6));
        c13.setBenefitAmt(11000.0);

        CitizenPlan c14 = new CitizenPlan();
        c14.setCitizenName("Rohit");
        c14.setGender("Male");
        c14.setPlanName("Medical");
        c14.setPlanStatus("Approved");
        c14.setPlanStartDate(LocalDate.now());
        c14.setPlanEndDate(LocalDate.now().plusMonths(12));
        c14.setBenefitAmt(10000.0);

        CitizenPlan c15 = new CitizenPlan();
        c15.setCitizenName("Latha");
        c15.setGender("Female");
        c15.setPlanName("Medical");
        c15.setPlanStatus("Denied");
        c15.setPlanStartDate(LocalDate.now().minusMonths(2));
        c15.setPlanEndDate(LocalDate.now().plusMonths(7));
        c15.setBenefitAmt(9500.0);

        // ---- EMPLOYMENT plan data ----
        CitizenPlan c16 = new CitizenPlan();
        c16.setCitizenName("Kavya");
        c16.setGender("Female");
        c16.setPlanName("Employment");
        c16.setPlanStatus("Approved");
        c16.setPlanStartDate(LocalDate.now());
        c16.setPlanEndDate(LocalDate.now().plusMonths(8));
        c16.setBenefitAmt(25000.0);

        CitizenPlan c17 = new CitizenPlan();
        c17.setCitizenName("Rakesh");
        c17.setGender("Male");
        c17.setPlanName("Employment");
        c17.setPlanStatus("Denied");
        c17.setPlanStartDate(LocalDate.now().minusMonths(2));
        c17.setPlanEndDate(LocalDate.now().plusMonths(12));
        c17.setBenefitAmt(22000.0);
        
        CitizenPlan c18 = new CitizenPlan();
        c18.setCitizenName("Deepa");
        c18.setGender("Female");
        c18.setPlanName("Employment");
        c18.setPlanStatus("Terminated");
        c18.setPlanStartDate(LocalDate.now().minusMonths(6));
        c18.setPlanEndDate(LocalDate.now().plusMonths(12));
        c18.setBenefitAmt(24000.0);
       
        CitizenPlan c19 = new CitizenPlan();
        c19.setCitizenName("Mohan");
        c19.setGender("Male");
        c19.setPlanName("Employment");
        c19.setPlanStatus("Denied");
        c19.setPlanStartDate(LocalDate.now().minusMonths(3));
        c19.setPlanEndDate(LocalDate.now().plusMonths(8));
        c19.setBenefitAmt(23000.0);
        

        CitizenPlan c20 = new CitizenPlan();
        c20.setCitizenName("Geeta");
        c20.setGender("Female");
        c20.setPlanName("Employment");
        c20.setPlanStatus("Terminated");
        c20.setPlanStartDate(LocalDate.now().minusMonths(8));
        c20.setPlanEndDate(LocalDate.now().plusMonths(12));
        c20.setBenefitAmt(21000.0);
       

        // save all records
        repo.saveAll(
                java.util.Arrays.asList(c1, c2, c3, c4, c5,
                        c6, c7, c8, c9, c10,
                        c11, c12, c13, c14, c15,
                        c16, c17, c18, c19, c20));

        System.out.println("✅ Inserted 20 CitizenPlan records into DB");
		
		
	}

	
	
}
