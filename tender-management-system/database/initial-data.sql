-- Tender Management System - Initial Data and Sample Records
USE tender_management_system;

-- Insert default categories
INSERT INTO categories (name, description, icon_url, is_active) VALUES
('Construction', 'Construction and civil engineering projects', 'construction-icon', TRUE),
('IT & Software', 'Software development and IT services', 'it-icon', TRUE),
('Marketing', 'Marketing and advertising services', 'marketing-icon', TRUE),
('Consulting', 'Business consulting services', 'consulting-icon', TRUE),
('Design', 'Graphic and product design services', 'design-icon', TRUE),
('Writing', 'Content writing and copywriting', 'writing-icon', TRUE),
('Finance', 'Financial services and accounting', 'finance-icon', TRUE),
('HR Services', 'Human resources and recruitment', 'hr-icon', TRUE);

-- Note: Admin user with default credentials will be created automatically by CommandLineRunner
-- The following is for documentation purposes only
-- Admin credentials:
-- Email: admin@tender.com
-- Password: Admin@123 (BCrypt encrypted)

-- Insert sample clients (if needed for testing)
INSERT INTO users (name, email, password, phone, company_name, role, status, verified) VALUES
('TechCorp Solutions', 'client@techcorp.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9876543210', 'TechCorp Solutions Ltd.', 'CLIENT', 'ACTIVE', TRUE),
('BuildRight Industries', 'client@buildright.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9876543211', 'BuildRight Industries', 'CLIENT', 'ACTIVE', TRUE),
('Creative Minds Agency', 'client@creativeminds.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9876543212', 'Creative Minds Agency', 'CLIENT', 'ACTIVE', TRUE);

-- Insert sample bidders (if needed for testing)
INSERT INTO users (name, email, password, phone, role, status, verified) VALUES
('John Developer', 'john.dev@example.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9123456789', 'BIDDER', 'ACTIVE', TRUE),
('Sarah Designer', 'sarah.design@example.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9123456790', 'BIDDER', 'ACTIVE', TRUE),
('Mike Consultant', 'mike.consult@example.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9123456791', 'BIDDER', 'ACTIVE', TRUE),
('Emma Writer', 'emma.write@example.com', '$2a$10$xX.e5h2Z5Y1N3K8Q9L2M1examplehashforpassword', '9123456792', 'BIDDER', 'ACTIVE', TRUE);

-- Insert sample tenders (optional - for demo purposes)
INSERT INTO tenders (title, description, category_id, budget, deadline, location, status, created_by, views_count) VALUES
('E-Commerce Platform Development', 'We need a modern e-commerce platform with payment integration', 2, 50000.00, DATE_ADD(NOW(), INTERVAL 30 DAY), 'New York', 'OPEN', 2, 45),
('Website Redesign Project', 'Complete redesign of our corporate website with modern UI/UX', 5, 15000.00, DATE_ADD(NOW(), INTERVAL 20 DAY), 'Los Angeles', 'OPEN', 2, 32),
('Marketing Campaign Strategy', 'Develop and execute a comprehensive marketing campaign', 3, 25000.00, DATE_ADD(NOW(), INTERVAL 25 DAY), 'Chicago', 'OPEN', 3, 28),
('Mobile App Development', 'iOS and Android mobile app for our service', 2, 60000.00, DATE_ADD(NOW(), INTERVAL 35 DAY), 'San Francisco', 'OPEN', 2, 52);

-- Insert sample bids (optional - for demo purposes)
INSERT INTO bids (tender_id, bidder_id, bid_amount, proposal, status, is_shortlisted) VALUES
(1, 5, 48000.00, 'We have experience with similar e-commerce projects', 'PENDING', TRUE),
(1, 6, 45000.00, 'Team of 5 developers, 3-month timeline', 'PENDING', FALSE),
(2, 6, 14000.00, 'Modern responsive design using latest frameworks', 'PENDING', TRUE),
(3, 7, 24000.00, 'Digital marketing experts with proven track record', 'PENDING', FALSE);

-- Insert sample notifications (optional)
-- These would typically be generated during runtime

-- Commit all changes
COMMIT;
