-- V1: Create parish organization and membership tables

CREATE TABLE parishes (
    id UUID PRIMARY KEY,
    name VARCHAR(150) NOT NULL UNIQUE,
    code VARCHAR(30) UNIQUE,
    address VARCHAR(255),
    phone_number VARCHAR(30),
    email VARCHAR(100),
    diocese VARCHAR(100),
    patron_saint VARCHAR(100),
    description VARCHAR(1000),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100),
    updated_by VARCHAR(100)
);

CREATE TABLE sub_parishes (
    id UUID PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    code VARCHAR(30) NOT NULL,
    parish_id UUID NOT NULL,
    location VARCHAR(255),
    phone_number VARCHAR(30),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),

    CONSTRAINT uk_sub_parish_code UNIQUE (parish_id, code),
    CONSTRAINT fk_sub_parish_parish
        FOREIGN KEY (parish_id) REFERENCES parishes(id)
);

CREATE TABLE small_christian_communities (
    id UUID PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    code VARCHAR(30) NOT NULL,
    sub_parish_id UUID NOT NULL,
    meeting_location VARCHAR(255),
    phone_number VARCHAR(30),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),

    CONSTRAINT uk_scc_code UNIQUE (sub_parish_id, code),
    CONSTRAINT fk_scc_sub_parish
        FOREIGN KEY (sub_parish_id) REFERENCES sub_parishes(id)
);

CREATE TABLE members (
    id UUID PRIMARY KEY,
    national_id VARCHAR(50) NOT NULL,
    full_name VARCHAR(200) NOT NULL,
    phone_number VARCHAR(30) NOT NULL,
    sub_parish_id UUID NOT NULL,
    small_christian_community_id UUID NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),

    CONSTRAINT uk_member_national_id UNIQUE (national_id),
    CONSTRAINT fk_member_sub_parish
        FOREIGN KEY (sub_parish_id) REFERENCES sub_parishes(id),
    CONSTRAINT fk_member_scc
        FOREIGN KEY (small_christian_community_id)
        REFERENCES small_christian_communities(id)
);

CREATE INDEX idx_sub_parishes_parish_id
    ON sub_parishes(parish_id);

CREATE INDEX idx_scc_sub_parish_id
    ON small_christian_communities(sub_parish_id);

CREATE INDEX idx_members_sub_parish_id
    ON members(sub_parish_id);

CREATE INDEX idx_members_scc_id
    ON members(small_christian_community_id);
