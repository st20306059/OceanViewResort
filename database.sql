CREATE DATABASE ocean_view_resort CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ocean_view_resort;


CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(128) NOT NULL,
    role ENUM('ADMIN','STAFF') NOT NULL DEFAULT 'STAFF',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE room_types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL,
    rate_per_night DECIMAL(10,2) NOT NULL
);


CREATE TABLE reservations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    reservation_number VARCHAR(20) NOT NULL UNIQUE,
    guest_name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    contact_number VARCHAR(15) NOT NULL,
    room_type_id INT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status ENUM('CONFIRMED','CHECKED_OUT','CANCELLED') DEFAULT 'CONFIRMED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (room_type_id) REFERENCES room_types(id)
);


DELIMITER //
CREATE TRIGGER trg_validate_dates
BEFORE INSERT ON reservations
FOR EACH ROW
BEGIN
    IF NEW.check_out_date <= NEW.check_in_date THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Check-out date must be after check-in date.';
    END IF;
END //
DELIMITER ;


DELIMITER //
CREATE PROCEDURE sp_calculate_bill(
    IN p_reservation_number VARCHAR(20),
    OUT p_subtotal DECIMAL(10,2),
    OUT p_tax DECIMAL(10,2),
    OUT p_total DECIMAL(10,2)
)
BEGIN
    SELECT total_amount INTO p_subtotal
    FROM reservations WHERE reservation_number = p_reservation_number;

    SET p_tax = p_subtotal * 0.10;
    SET p_total = p_subtotal + p_tax;
END //
DELIMITER ;

CREATE VIEW v_daily_activity AS
SELECT r.reservation_number, r.guest_name, rt.type_name AS room_type,
       r.check_in_date, r.check_out_date, r.status
FROM reservations r
JOIN room_types rt ON r.room_type_id = rt.id
WHERE r.check_in_date = CURDATE() OR r.check_out_date = CURDATE();


INSERT INTO room_types (type_name, rate_per_night) VALUES
('Standard Room',  8500.00),
('Deluxe Room',   12500.00),
('Ocean Suite',   22000.00),
('Presidential Suite', 45000.00);

INSERT INTO users (username, password_hash, role) VALUES
('admin', SHA2('admin123', 256), 'ADMIN'),
('staff', SHA2('staff123', 256), 'STAFF');


INSERT INTO reservations (reservation_number, guest_name, address, contact_number, room_type_id, check_in_date, check_out_date, total_amount, status) VALUES
('RES-2025-0001', 'Amara Silva',  '45 Beach Road, Galle',     '0771234567', 2, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 3 DAY), 37500.00, 'CONFIRMED'),
('RES-2025-0002', 'Nimal Perera', '12 Hill Street, Colombo',  '0712345678', 3, DATE_ADD(CURDATE(), INTERVAL 1 DAY), DATE_ADD(CURDATE(), INTERVAL 5 DAY), 88000.00, 'CONFIRMED');

SELECT 'Database setup complete.' AS Status;
