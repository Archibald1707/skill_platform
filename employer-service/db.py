import os
import psycopg
from psycopg.rows import dict_row

DSN = os.getenv("DATABASE_URL", "postgresql://postgres:postgres@localhost:5432/digital_skills")


def get_conn():
    return psycopg.connect(DSN, row_factory=dict_row)


def init_db():
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("""
        CREATE TABLE IF NOT EXISTS employer_role (
            code VARCHAR(16) PRIMARY KEY,
            name TEXT NOT NULL,
            description TEXT,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        CREATE TABLE IF NOT EXISTS role_skill (
            id BIGSERIAL PRIMARY KEY,
            role_code VARCHAR(16) REFERENCES employer_role(code) ON DELETE CASCADE,
            skill_code VARCHAR(16) NOT NULL,
            skill_level INT NOT NULL CHECK (skill_level BETWEEN 1 AND 7)
        );
        CREATE TABLE IF NOT EXISTS employer_metaskill (
            code VARCHAR(16) PRIMARY KEY,
            name TEXT NOT NULL,
            description TEXT,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        CREATE TABLE IF NOT EXISTS employer_metaskill_role (
            id BIGSERIAL PRIMARY KEY,
            metaskill_code VARCHAR(16) REFERENCES employer_metaskill(code) ON DELETE CASCADE,
            role_code VARCHAR(16) REFERENCES employer_role(code) ON DELETE CASCADE
        );
        """)
