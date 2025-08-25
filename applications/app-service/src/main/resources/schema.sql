CREATE TABLE IF NOT EXISTS request_states (
    id SERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    description VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS loan_types (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    minimum_amount NUMERIC(10,2) NOT NULL,
    maximum_amount NUMERIC(10,2) NOT NULL,
    interest_rate NUMERIC(5,2) NOT NULL,
    automatic_validation BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS requests (
    id SERIAL PRIMARY KEY,
    amount NUMERIC(10,2) NOT NULL,
    term INTEGER NOT NULL,
    email VARCHAR(100) NOT NULL,
    id_request_state INT NOT NULL,
    id_loan_type INT NOT NULL,
    CONSTRAINT fk_request_state FOREIGN KEY (id_request_state) REFERENCES request_states(id),
    CONSTRAINT fk_loan_type FOREIGN KEY (id_loan_type) REFERENCES loan_types(id)
);