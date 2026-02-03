package id.sales.api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import id.sales.api.model.Customer;
import id.sales.api.model.DistChannel;
import id.sales.api.model.Division;
import id.sales.api.model.SalesOrderType;
import id.sales.api.model.SalesOrg;
import id.sales.api.repo.CustomerRepo;
import id.sales.api.repo.DistChannelRepo;
import id.sales.api.repo.DivisionRepo;
import id.sales.api.repo.SalesOrderTypeRepo;
import id.sales.api.repo.SalesOrgRepo;

@SpringBootApplication
public class SalesApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesApiApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(
		SalesOrgRepo salesOrgRepo, 
		CustomerRepo customerRepo, 
		DistChannelRepo distChannelRepo,
		SalesOrderTypeRepo salesOrderTypeRepo,
		DivisionRepo divisionRepo
	) {
		return args -> {
			if (!salesOrgRepo.existsById("US01")) {
				SalesOrg so = new SalesOrg();
				so.setCode("US01");
				so.setDescription("North American Sales");
				salesOrgRepo.save(so);
				System.out.println(">>> [MASTER] SalesOrg US01 created.");
			}

			if (!distChannelRepo.existsById("10")) {
				DistChannel dc = new DistChannel();
				dc.setCode("10");
				dc.setDescription("Direct Sales");
				distChannelRepo.save(dc);
				System.out.println(">>> [MASTER] DistChannel 10 created.");
			}

			if (!customerRepo.existsById("CUST-8892")) {
				Customer c = new Customer();
				c.setCustomerId("CUST-8892");
				c.setName("TechNova Solutions");
				c.setCreditLimit(100000000.0); // Naikkan ke 100jt agar aman testing-nya
				c.setAddress("Sudirman Central Business District, Jakarta");
				c.setPaymentTerms("NET30");
				customerRepo.save(c);
				System.out.println(">>> [MASTER] Customer CUST-8892 created.");
			}

			if (!salesOrderTypeRepo.existsById("OR")) {
				SalesOrderType standardOrder = new SalesOrderType();
				standardOrder.setCode("OR");
				standardOrder.setDescription("Standard Order");
				salesOrderTypeRepo.save(standardOrder);
				System.out.println(">>> [MASTER] Order Type OR created.");
			}

			if (!divisionRepo.existsById("10")) {
				Division electronics = new Division();
				electronics.setCode("10");
				electronics.setDescription("Electronics");
				divisionRepo.save(electronics);
				System.out.println(">>> [MASTER] Division 10 created.");
			}
		};
	}

}
