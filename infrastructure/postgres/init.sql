CREATE EXTENSION IF NOT EXISTS vector;
CREATE EXTENSION IF NOT EXISTS pgcrypto;
CREATE TABLE IF NOT EXISTS knowledge_articles (id UUID PRIMARY KEY DEFAULT gen_random_uuid(), title VARCHAR(250) NOT NULL, content TEXT NOT NULL, category VARCHAR(80), created_at TIMESTAMPTZ NOT NULL DEFAULT NOW());
CREATE INDEX IF NOT EXISTS idx_knowledge_articles_category ON knowledge_articles(category);
