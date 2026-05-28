-- Tender Management System - MySQL Database Schema
-- Create database
CREATE DATABASE IF NOT EXISTS tender_management_system;
USE tender_management_system;

-- 1. User Table
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(15),
    address TEXT,
    company_name VARCHAR(150),
    role ENUM('ADMIN', 'CLIENT', 'BIDDER') NOT NULL DEFAULT 'BIDDER',
    status ENUM('ACTIVE', 'INACTIVE', 'BLOCKED') NOT NULL DEFAULT 'ACTIVE',
    profile_image_url VARCHAR(500),
    bio TEXT,
    verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role),
    INDEX idx_status (status)
);

-- 2. Category Table
CREATE TABLE categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    icon_url VARCHAR(500),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name)
);

-- 3. Tender Table
CREATE TABLE tenders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    category_id BIGINT NOT NULL,
    budget DECIMAL(15, 2) NOT NULL,
    deadline DATETIME NOT NULL,
    location VARCHAR(200),
    status ENUM('OPEN', 'CLOSED', 'ASSIGNED', 'COMPLETED', 'CANCELLED') NOT NULL DEFAULT 'OPEN',
    created_by BIGINT NOT NULL,
    assigned_to BIGINT,
    document_url VARCHAR(500),
    views_count INT DEFAULT 0,
    is_featured BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (created_by) REFERENCES users(id),
    FOREIGN KEY (assigned_to) REFERENCES users(id),
    INDEX idx_status (status),
    INDEX idx_created_by (created_by),
    INDEX idx_category (category_id),
    INDEX idx_deadline (deadline)
);

-- 4. Bid Table
CREATE TABLE bids (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    tender_id BIGINT NOT NULL,
    bidder_id BIGINT NOT NULL,
    bid_amount DECIMAL(15, 2) NOT NULL,
    proposal TEXT,
    attachment_url VARCHAR(500),
    status ENUM('PENDING', 'ACCEPTED', 'REJECTED', 'WITHDRAWN') NOT NULL DEFAULT 'PENDING',
    is_shortlisted BOOLEAN DEFAULT FALSE,
    feedback TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (tender_id) REFERENCES tenders(id) ON DELETE CASCADE,
    FOREIGN KEY (bidder_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_bid (tender_id, bidder_id),
    INDEX idx_status (status),
    INDEX idx_tender (tender_id),
    INDEX idx_bidder (bidder_id),
    INDEX idx_created_at (created_at)
);

-- 5. Notification Table
CREATE TABLE notifications (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    title VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    type ENUM('BID_PLACED', 'BID_ACCEPTED', 'BID_REJECTED', 'TENDER_EXPIRING', 'SYSTEM', 'MESSAGE') NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    related_tender_id BIGINT,
    related_bid_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    read_at TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (related_tender_id) REFERENCES tenders(id) ON DELETE SET NULL,
    FOREIGN KEY (related_bid_id) REFERENCES bids(id) ON DELETE SET NULL,
    INDEX idx_user (user_id),
    INDEX idx_read (is_read),
    INDEX idx_created_at (created_at)
);

-- 6. Message Table (Chat)
CREATE TABLE messages (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    tender_id BIGINT,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    attachment_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (tender_id) REFERENCES tenders(id) ON DELETE SET NULL,
    INDEX idx_sender (sender_id),
    INDEX idx_receiver (receiver_id),
    INDEX idx_tender (tender_id),
    INDEX idx_created_at (created_at)
);

-- 7. Audit Log Table
CREATE TABLE audit_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    action VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50) NOT NULL,
    entity_id BIGINT,
    old_values JSON,
    new_values JSON,
    ip_address VARCHAR(45),
    user_agent VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user (user_id),
    INDEX idx_action (action),
    INDEX idx_entity (entity_type, entity_id),
    INDEX idx_created_at (created_at)
);

-- 8. Favorite Tender Table
CREATE TABLE favorite_tenders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    tender_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (tender_id) REFERENCES tenders(id) ON DELETE CASCADE,
    UNIQUE KEY unique_favorite (user_id, tender_id),
    INDEX idx_user (user_id),
    INDEX idx_tender (tender_id)
);

-- 9. Client Verification Table
CREATE TABLE client_verifications (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    client_id BIGINT NOT NULL UNIQUE,
    company_registration_number VARCHAR(50),
    tax_id VARCHAR(50),
    business_document_url VARCHAR(500),
    status ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    rejected_reason TEXT,
    verified_by BIGINT,
    verified_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (client_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (verified_by) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_status (status),
    INDEX idx_client (client_id)
);

-- 10. File Upload Table
CREATE TABLE file_uploads (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    file_path VARCHAR(500) NOT NULL,
    file_size BIGINT,
    file_type VARCHAR(50),
    upload_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user (user_id),
    INDEX idx_upload_date (upload_date)
);

-- 11. Token Blacklist Table (for logout)
CREATE TABLE token_blacklist (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    token VARCHAR(500) UNIQUE NOT NULL,
    user_id BIGINT NOT NULL,
    expiry_time TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_token (token),
    INDEX idx_expiry_time (expiry_time)
);

-- Create indexes for better query performance
CREATE INDEX idx_tender_bidder ON bids(tender_id, bidder_id);
CREATE INDEX idx_user_created_at ON users(created_at);
CREATE INDEX idx_tender_created_at ON tenders(created_at);

-- Create view for tender statistics
CREATE VIEW tender_statistics AS
SELECT 
    t.id,
    t.title,
    COUNT(DISTINCT b.id) as total_bids,
    COUNT(DISTINCT CASE WHEN b.status = 'ACCEPTED' THEN b.id END) as accepted_bids,
    COUNT(DISTINCT CASE WHEN b.status = 'PENDING' THEN b.id END) as pending_bids,
    t.budget,
    t.status,
    t.created_at
FROM tenders t
LEFT JOIN bids b ON t.id = b.tender_id
GROUP BY t.id;

-- Create view for user statistics
CREATE VIEW user_statistics AS
SELECT 
    u.id,
    u.name,
    u.email,
    u.role,
    COUNT(DISTINCT t.id) as tenders_posted,
    COUNT(DISTINCT b.id) as bids_placed,
    COUNT(DISTINCT CASE WHEN b.status = 'ACCEPTED' THEN b.id END) as accepted_bids,
    u.created_at
FROM users u
LEFT JOIN tenders t ON u.id = t.created_by
LEFT JOIN bids b ON u.id = b.bidder_id
WHERE u.role IN ('CLIENT', 'BIDDER')
GROUP BY u.id;

-- Commit changes
COMMIT;
