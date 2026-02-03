-- Master Data Sales Organization
INSERT INTO sales_org (code, description) VALUES ('US01', 'North American Sales');
INSERT INTO sales_org (code, description) VALUES ('ID01', 'Indonesia Sales Org');

-- Master Data Distribution Channel
INSERT INTO dist_channel (code, description) VALUES ('10', 'Direct Sales');
INSERT INTO dist_channel (code, description) VALUES ('20', 'Reseller');

-- Master Data Customer
INSERT INTO customers (customer_id, name, address, email, credit_limit) 
VALUES ('CUST-8892', 'TechNova Solutions', '123 Innovation Drive, Austin, TX', 'procurement@technova.com', '50000.00');