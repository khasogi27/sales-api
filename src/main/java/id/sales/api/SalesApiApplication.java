package id.sales.api;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import id.sales.api.model.Customer;
import id.sales.api.model.DistChannel;
import id.sales.api.model.Division;
import id.sales.api.model.Product;
import id.sales.api.model.SalesOrderType;
import id.sales.api.model.SalesOrg;
import id.sales.api.repo.CustomerRepo;
import id.sales.api.repo.DistChannelRepo;
import id.sales.api.repo.DivisionRepo;
import id.sales.api.repo.ProductRepo;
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
		DivisionRepo divisionRepo,
		ProductRepo productRepo
	) {
		return args -> {
			if (!salesOrgRepo.existsById("US01")) {
				salesOrgRepo.save(new SalesOrg("US01", "North American Sales"));
				salesOrgRepo.save(new SalesOrg("ID01", "Indonesia Sales Org"));
				System.out.println(">>> [MASTER] Sales Organizations initialized.");
			}

			if (!distChannelRepo.existsById("10")) {
				distChannelRepo.save(new DistChannel("10", "Direct Sales"));
				distChannelRepo.save(new DistChannel("20", "Reseller"));
				System.out.println(">>> [MASTER] Distribution Channels initialized.");
			}

			if (!divisionRepo.existsById("10")) {
				divisionRepo.save(new Division("10", "Electronics"));
				System.out.println(">>> [MASTER] Division 10 created.");
			}
			
			if (!salesOrderTypeRepo.existsById("OR")) {
				salesOrderTypeRepo.save(new SalesOrderType("OR", "Standard Order"));
				System.out.println(">>> [MASTER] Order Type OR created.");
			}

			if (productRepo.count() == 0) {
				productRepo.save(new Product("M3-001", "MacBook Pro M3", 25000000.0));
				productRepo.save(new Product("IP15-001", "iPhone 15 Pro", 20000000.0));
				productRepo.save(new Product("IW-001", "iWatch Series 9", 8000000.0));
				productRepo.save(new Product("AS-001", "AirPods Pro", 4000000.0));
				productRepo.save(new Product("SMG-001", "Samsung Galaxy S23", 18000000.0));
				productRepo.save(new Product("DL-001", "Dell XPS 13", 22000000.0));
				productRepo.save(new Product("HP-001", "HP Spectre x360", 21000000.0));
				System.out.println(">>> [MASTER] Products initialized.");
			}

			if (customerRepo.count() == 0) {
				List<Customer> customers = List.of(
					new Customer("CUST-001", "Alice Johnson", 5000000.0, "123 Main St, Cityville", "alice@company.com", "Net 30"),
					new Customer("CUST-002", "Bob Smith", 10000000.0, "456 Oak Ave, Townsville", "bob@company.com", "Net 60"),
					new Customer("CUST-003", "Charlie Brown", 7500000.0, "789 Pine St, Villagetown", "charlie@company.com", "Net 45"),
					new Customer("CUST-004", "Diana Prince", 12000000.0, "321 Maple Rd, Hamletcity", "diana@company.com", "Net 90"),
					new Customer("CUST-005", "Ethan Hunt", 9000000.0, "654 Cedar Blvd, Metropolis", "ethan@company.com", "Net 60"),
					new Customer("CUST-006", "Fiona Glenanne", 11000000.0, "987 Birch Ln, Urbanville", "fiona@company.com", "Net 45"),
					new Customer("CUST-007", "George Bailey", 6000000.0, "159 Spruce St, Smalltown", "george@company.com", "Net 30"),
					new Customer("CUST-008", "Hannah Montana", 8000000.0, "753 Willow Ave, Bigcity", "hannah@company.com", "Net 60")
				);
				customerRepo.saveAll(customers);
				System.out.println(">>> [MASTER] All Customers initialized.");
			}

		};
	}
}
