CREATE TABLE customers (
                           customer_id BIGINT AUTO_INCREMENT PRIMARY KEY,

                           full_name VARCHAR(100) NOT NULL,

                           email VARCHAR(120) UNIQUE NOT NULL,

                           phone VARCHAR(15) NOT NULL,

                           password_hash VARCHAR(255) NOT NULL,

                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE rooms (
                       room_id BIGINT AUTO_INCREMENT PRIMARY KEY,

                       room_number VARCHAR(20) UNIQUE NOT NULL,

                       room_type ENUM('STANDARD','DELUXE','SUITE') NOT NULL,

                       price_per_night DECIMAL(10,2) NOT NULL,

                       room_status ENUM('AVAILABLE','OCCUPIED','MAINTENANCE')
    DEFAULT 'AVAILABLE'
);

CREATE TABLE bookings (
                          booking_id BIGINT AUTO_INCREMENT PRIMARY KEY,

                          customer_id BIGINT NOT NULL,

                          room_id BIGINT NOT NULL,

                          check_in_date DATE NOT NULL,

                          check_out_date DATE NOT NULL,

                          booking_status ENUM(
        'PENDING',
        'CONFIRMED',
        'CANCELLED',
        'CHECKED_OUT'
    ) DEFAULT 'PENDING',

                          CONSTRAINT fk_customer
                              FOREIGN KEY(customer_id)
                                  REFERENCES customers(customer_id),

                          CONSTRAINT fk_room
                              FOREIGN KEY(room_id)
                                  REFERENCES rooms(room_id)
);

CREATE TABLE payments (
                          payment_id BIGINT AUTO_INCREMENT PRIMARY KEY,

                          booking_id BIGINT NOT NULL,

                          amount DECIMAL(10,2) NOT NULL,

                          payment_status ENUM(
        'PENDING',
        'COMPLETED',
        'FAILED',
        'REFUNDED'
    ) DEFAULT 'PENDING',

                          payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT fk_booking
                              FOREIGN KEY(booking_id)
                                  REFERENCES bookings(booking_id)
);

