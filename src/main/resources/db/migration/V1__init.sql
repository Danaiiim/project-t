CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(255) NOT NULL,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       role VARCHAR(50) NOT NULL,
                       created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE companies (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,
                           industry VARCHAR(100),
                           created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE contacts (
                          id BIGSERIAL PRIMARY KEY,
                          first_name VARCHAR(100) NOT NULL,
                          last_name VARCHAR(100) NOT NULL,
                          email VARCHAR(255),
                          phone VARCHAR(50),
                          company_id BIGINT REFERENCES companies(id) ON DELETE SET NULL,
                          created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE deals (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       amount DECIMAL(15, 2) NOT NULL,
                       stage VARCHAR(50) NOT NULL,
                       user_id BIGINT REFERENCES users(id) ON DELETE SET NULL,
                       company_id BIGINT REFERENCES companies(id) ON DELETE SET NULL,
                       contact_id BIGINT REFERENCES contacts(id) ON DELETE SET NULL,
                       created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE tasks (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       description TEXT,
                       due_date TIMESTAMP WITHOUT TIME ZONE,
                       status VARCHAR(50) NOT NULL,
                       deal_id BIGINT REFERENCES deals(id) ON DELETE CASCADE,
                       assigned_user_id BIGINT REFERENCES users(id) ON DELETE SET NULL,
                       created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE deal_stage_history (
                                    id BIGSERIAL PRIMARY KEY,
                                    deal_id BIGINT REFERENCES deals(id) ON DELETE CASCADE,
                                    old_stage VARCHAR(50),
                                    new_stage VARCHAR(50) NOT NULL,
                                    changed_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_contacts_company ON contacts(company_id);
CREATE INDEX idx_deals_user ON deals(user_id);
CREATE INDEX idx_deals_company ON deals(company_id);
CREATE INDEX idx_deals_contact ON deals(contact_id);
CREATE INDEX idx_tasks_deal ON tasks(deal_id);
CREATE INDEX idx_tasks_assigned_user ON tasks(assigned_user_id);
CREATE INDEX idx_history_deal ON deal_stage_history(deal_id);