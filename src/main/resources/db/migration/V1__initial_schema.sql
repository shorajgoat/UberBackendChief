CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone_no VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NULL,
    updated_at TIMESTAMP NULL
);

CREATE TABLE driver_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    status VARCHAR(20),
    license VARCHAR(255) NOT NULL UNIQUE,
    rating DOUBLE NOT NULL DEFAULT 0,
    created_at TIMESTAMP NULL,
    total_rides INT NOT NULL DEFAULT 0,
    CONSTRAINT fk_driver_profile_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE vehicle (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    driver_profile_id BIGINT NOT NULL,
    plate_number VARCHAR(255) NOT NULL UNIQUE,
    model VARCHAR(255),
    colour VARCHAR(255),
    vehicle_type VARCHAR(255),
    CONSTRAINT fk_vehicle_profile FOREIGN KEY (driver_profile_id) REFERENCES driver_profiles(id)
);

CREATE TABLE drivers_location (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    latitude DOUBLE,
    longitude DOUBLE,
    is_available BOOLEAN,
    last_created TIMESTAMP NULL,
    CONSTRAINT fk_location_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE rides (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rider_id BIGINT NOT NULL,
    driver_id BIGINT NOT NULL,
    pickup_latitude DOUBLE NOT NULL,
    pickup_longitude DOUBLE NOT NULL,
    drop_latitude DOUBLE NOT NULL,
    drop_longitude DOUBLE NOT NULL,
    ride_status VARCHAR(20) NOT NULL,
    pick_up_address VARCHAR(255) NOT NULL,
    drop_address VARCHAR(255) NOT NULL,
    fare DECIMAL(19,2),
    distancekm DOUBLE,
    requested_at TIMESTAMP NULL,
    started_at TIMESTAMP NULL,
    completed_at TIMESTAMP NULL,
    CONSTRAINT fk_ride_rider FOREIGN KEY (rider_id) REFERENCES users(id),
    CONSTRAINT fk_ride_driver FOREIGN KEY (driver_id) REFERENCES users(id)
);

CREATE TABLE wallets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    balance DECIMAL(19,2) NOT NULL DEFAULT 0,
    updated_at TIMESTAMP NULL,
    CONSTRAINT fk_wallet_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ride_id BIGINT NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NULL,
    CONSTRAINT fk_payment_ride FOREIGN KEY (ride_id) REFERENCES rides(id),
    CONSTRAINT fk_payment_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE ratings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ride_id BIGINT NOT NULL UNIQUE,
    rider_id BIGINT NOT NULL,
    driver_id BIGINT NOT NULL,
    driver_rating INT NOT NULL,
    rider_rating INT NOT NULL,
    driver_comment VARCHAR(255),
    rider_comment VARCHAR(255),
    created_at TIMESTAMP NULL,
    CONSTRAINT fk_rating_ride FOREIGN KEY (ride_id) REFERENCES rides(id),
    CONSTRAINT fk_rating_rider FOREIGN KEY (rider_id) REFERENCES users(id),
    CONSTRAINT fk_rating_driver FOREIGN KEY (driver_id) REFERENCES users(id)
);
