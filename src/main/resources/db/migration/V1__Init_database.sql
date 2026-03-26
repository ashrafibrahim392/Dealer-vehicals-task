CREATE TABLE dealers (
    id UUID PRIMARY KEY,
    tenant_id VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    subscription_type VARCHAR(20) NOT NULL
);

CREATE TABLE vehicles (
    id UUID PRIMARY KEY,
    tenant_id VARCHAR(50) NOT NULL,
    dealer_id UUID NOT NULL,
    model VARCHAR(255) NOT NULL,
    price DECIMAL(15,2) NOT NULL,
    status VARCHAR(20) NOT NULL ,
    CONSTRAINT fk_vehicle_dealer FOREIGN KEY (dealer_id) REFERENCES dealers(id) ON DELETE CASCADE
);
