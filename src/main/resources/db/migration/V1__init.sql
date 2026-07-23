CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       role VARCHAR(30) NOT NULL,
                       is_active BOOLEAN DEFAULT TRUE NOT NULL,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE companies (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(150) NOT NULL,
                           inn VARCHAR(20) UNIQUE,
                           website VARCHAR(255),
                           industry VARCHAR(100),
                           created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                           updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                           deleted_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE contacts (
                          id BIGSERIAL PRIMARY KEY,
                          company_id BIGINT REFERENCES companies (id) ON DELETE SET NULL,
                          first_name VARCHAR(100) NOT NULL,
                          last_name VARCHAR(100) NOT NULL,
                          email VARCHAR(100) UNIQUE NOT NULL,
                          phone VARCHAR(30),
                          position VARCHAR(100),
                          created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                          updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                          deleted_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE deals (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(150) NOT NULL,
                       budget NUMERIC (15, 2) DEFAULT 0.00 NOT NULL,
                       stage VARCHAR(50) NOT NULL,
                       manager_id BIGINT REFERENCES users (id) ON DELETE RESTRICT,
                       contact_id BIGINT REFERENCES contacts(id) ON DELETE CASCADE,
                       loss_reason TEXT,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       deleted_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE tasks (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(200) NOT NULL,
                       description TEXT,
                       deadline TIMESTAMP WITH TIME ZONE NOT NULL,
                       status VARCHAR(50) DEFAULT 'NEW' NOT NULL,
                       deal_id BIGINT REFERENCES deals (id) ON DELETE CASCADE,
                       assigned_to BIGINT REFERENCES users(id) ON DELETE SET NULL,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE deal_stage_history (
                                    id BIGSERIAL PRIMARY KEY,
                                    deal_id BIGINT REFERENCES deals (id) ON DELETE CASCADE NOT NULL,
                                    old_stage VARCHAR(50),
                                    new_stage VARCHAR(50) NOT NULL,
                                    changed_by BIGINT REFERENCES users (id) NOT NULL,
                                    changed_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL
);

CREATE INDEX idx_deals_stage ON deals (stage) WHERE deleted_at IS NULL;
CREATE INDEX idx_deals_manager ON deals (manager_id) WHERE deleted_at IS NULL;
CREATE INDEX idx_contacts_email ON contacts (email) WHERE deleted_at IS NULL;
CREATE INDEX idx_tasks_deadline_status ON tasks (deadline, status);