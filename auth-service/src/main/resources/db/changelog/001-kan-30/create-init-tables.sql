-- liquibase formatted sql

-- changeset author:init_refresh_tokens_table
CREATE TABLE refresh_tokens (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,
    token_hash TEXT UNIQUE NOT NULL,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    revoked BOOLEAN DEFAULT FALSE
);

CREATE INDEX ix_refresh_token_active ON refresh_tokens (token_hash) WHERE revoked = false;
CREATE INDEX idx_refresh_tokens_user_id ON refresh_tokens(user_id);
