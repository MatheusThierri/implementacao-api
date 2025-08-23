CREATE TABLE citation (
    id BIGINT NOT NULL AUTO_INCREMENT,
    vehicle_id BIGINT NOT NULL,
    description TEXT NOT NULL,
    fine_amount DECIMAL(10, 2) NOT NULL,
    violation_date DATETIME NOT NULL,

    PRIMARY KEY (id)
);

ALTER TABLE citation ADD CONSTRAINT fk_citation_vehicle
FOREIGN KEY (vehicle_id) REFERENCES vehicle(id);