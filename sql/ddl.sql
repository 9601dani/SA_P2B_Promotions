CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE SCHEMA promotion;

CREATE TYPE promotion.promotion_target_type AS ENUM ('ROOM', 'MOVIE', 'CLIENT');

CREATE TABLE promotion.promotion (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cinema_id UUID NOT NULL,
    target_type promotion.promotion_target_type NOT NULL,
    target_id UUID NOT NULL,
    discount_percentage NUMERIC(5,2) NOT NULL CHECK (discount_percentage >= 0 AND discount_percentage <= 100),
    is_active BOOLEAN NOT NULL DEFAULT true,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

ALTER TABLE promotion.promotion ADD COLUMN title VARCHAR(20) NOT NULL;
ALTER TABLE promotion.promotion ADD COLUMN description VARCHAR(250) NOT NULL;
