CREATE TABLE IF NOT EXISTS standard_skill (
    code VARCHAR(16) PRIMARY KEY,
    name TEXT NOT NULL,
    category TEXT,
    subcategory TEXT,
    scope TEXT,
    level1 TEXT,
    level2 TEXT,
    level3 TEXT,
    level4 TEXT,
    level5 TEXT,
    level6 TEXT,
    level7 TEXT
);

CREATE TABLE IF NOT EXISTS custom_skill (
    code VARCHAR(16) NOT NULL,
    level INT NOT NULL CHECK (level BETWEEN 1 AND 7),
    name TEXT NOT NULL,
    scope TEXT,
    level_description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (code, level)
);

CREATE TABLE IF NOT EXISTS meta_skill (
    code VARCHAR(16) PRIMARY KEY,
    name TEXT NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS meta_skill_component (
    id BIGSERIAL PRIMARY KEY,
    meta_code VARCHAR(16) NOT NULL REFERENCES meta_skill(code) ON DELETE CASCADE,
    component_code VARCHAR(16) NOT NULL,
    component_type VARCHAR(16) NOT NULL CHECK (component_type IN ('STANDARD','CUSTOM','META')),
    component_level INT CHECK (component_level BETWEEN 1 AND 7)
);

CREATE TABLE IF NOT EXISTS employer_role (
    code VARCHAR(16) PRIMARY KEY,
    name TEXT NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS role_skill (
    id BIGSERIAL PRIMARY KEY,
    role_code VARCHAR(16) NOT NULL REFERENCES employer_role(code) ON DELETE CASCADE,
    skill_code VARCHAR(16) NOT NULL,
    skill_level INT NOT NULL CHECK (skill_level BETWEEN 1 AND 7)
);
