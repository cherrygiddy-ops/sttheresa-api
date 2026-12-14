-- V4: Create member financial records

CREATE TABLE member_financial_records (
    id UUID PRIMARY KEY,

    member_id UUID NOT NULL,

    contribution_type VARCHAR(30) NOT NULL,
    amount NUMERIC(14, 2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_method VARCHAR(30) NOT NULL,

    reference VARCHAR(100),
    description VARCHAR(500),

    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),

    CONSTRAINT fk_member_financial_record_member
        FOREIGN KEY (member_id) REFERENCES members(id),

    CONSTRAINT chk_member_financial_record_type
        CHECK (contribution_type IN ('TEN_PERCENT', 'SELF_RELIANCE')),

    CONSTRAINT chk_member_financial_record_amount
        CHECK (amount > 0)
);

CREATE INDEX idx_member_financial_record_member
    ON member_financial_records(member_id);

CREATE INDEX idx_member_financial_record_type_date
    ON member_financial_records(contribution_type, payment_date);