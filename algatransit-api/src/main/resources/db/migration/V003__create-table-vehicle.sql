CREATE TABLE vehicle (
    id BIGINT NOT NULL AUTO_INCREMENT,
    owner_id BIGINT NOT NULL,
    mark VARCHAR(20) NOT NULL,
    model VARCHAR(20) NOT NULL,
    plate VARCHAR(07) NOT NULL,
    status VARCHAR(20) NOT NULL,
    registration_date DATETIME NOT NULL,
    seizure_date DATETIME,

    PRIMARY KEY (id)
);

ALTER TABLE vehicle ADD CONSTRAINT fk_vehicle_owner
FOREIGN KEY (owner_id) REFERENCES owner (id);

ALTER TABLE vehicle ADD CONSTRAINT uk_vehicle UNIQUE (plate);