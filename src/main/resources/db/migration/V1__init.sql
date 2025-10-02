-- V1__init.sql
-- Инициализация схемы для: users, organizers, topics, topic_members, events, event_media
-- База: PostgreSQL

-- UUID генерация (для DEFAULT gen_random_uuid())
CREATE EXTENSION IF NOT EXISTS pgcrypto;

-- =========================
-- users
-- =========================
CREATE TABLE IF NOT EXISTS users (
                                     id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email           VARCHAR(190) NOT NULL UNIQUE,
    password_hash   TEXT NOT NULL,
    role            VARCHAR(32) NOT NULL,
    is_verified     BOOLEAN NOT NULL DEFAULT FALSE,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    last_login      TIMESTAMPTZ
    );

-- =========================
-- organizers
-- =========================
CREATE TABLE IF NOT EXISTS organizers (
                                          id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id      UUID NOT NULL,
    company_name VARCHAR(255),
    contact_name VARCHAR(255),
    phone        VARCHAR(64),
    kyc_status   VARCHAR(64) NOT NULL,
    CONSTRAINT fk_organizers_user
    FOREIGN KEY (user_id) REFERENCES users(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Индекс для быстрых поисков организатора по пользователю
CREATE INDEX IF NOT EXISTS idx_organizers_user_id ON organizers(user_id);

-- =========================
-- topics
-- =========================
CREATE TABLE IF NOT EXISTS topics (
                                      id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    slug        VARCHAR(80)  NOT NULL UNIQUE,
    title       VARCHAR(160) NOT NULL,
    description TEXT,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ
    );

-- =========================
-- topic_members (composite PK)
-- =========================
CREATE TABLE IF NOT EXISTS topic_members (
                                             topic_id  UUID NOT NULL,
                                             user_id   UUID NOT NULL,
                                             role      VARCHAR(16) NOT NULL DEFAULT 'VIEWER',
    added_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT pk_topic_members PRIMARY KEY (topic_id, user_id),
    CONSTRAINT fk_topic_members_topic
    FOREIGN KEY (topic_id) REFERENCES topics(id)
    ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_topic_members_user
    FOREIGN KEY (user_id) REFERENCES users(id)
    ON UPDATE CASCADE ON DELETE CASCADE
    );

-- =========================
-- events
-- =========================
CREATE TABLE IF NOT EXISTS events (
                                      id                 UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    organizer_id       UUID NOT NULL,
    topic_id           UUID NOT NULL,

    title              VARCHAR(255) NOT NULL,
    description        TEXT,
    cover_url          TEXT,

    date_start         TIMESTAMPTZ NOT NULL,
    date_end           TIMESTAMPTZ NOT NULL,
    timezone           TEXT,

    country_code       CHAR(2)     NOT NULL,
    city_code          VARCHAR(32) NOT NULL,
    language_code      VARCHAR(5)  NOT NULL,

    venue_name         VARCHAR(255),
    map_lat            DOUBLE PRECISION,
    map_lng            DOUBLE PRECISION,
    address_line       VARCHAR(255),
    dress_code         VARCHAR(80),

    perk_drinks        BOOLEAN NOT NULL DEFAULT FALSE,
    perk_shisha        BOOLEAN NOT NULL DEFAULT FALSE,
    perk_free_entry    BOOLEAN NOT NULL DEFAULT FALSE,

    visibility         VARCHAR(32),
    status             VARCHAR(32),
    rejection_reason   TEXT,

    views              BIGINT NOT NULL DEFAULT 0,
    favorites          BIGINT NOT NULL DEFAULT 0,

    last_checked_at    TIMESTAMPTZ,
    created_at         TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at         TIMESTAMPTZ,
    published_at       TIMESTAMPTZ,

    CONSTRAINT fk_events_organizer
    FOREIGN KEY (organizer_id) REFERENCES organizers(id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_events_topic
    FOREIGN KEY (topic_id) REFERENCES topics(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
    -- Примечание: country_code / city_code / language_code сейчас как справочники не заведены;
    -- FK можно добавить позже, когда появятся таблицы countries / cities / languages.
    );

-- Индексы под типичные запросы (лента/фильтрация)
CREATE INDEX IF NOT EXISTS idx_events_country_status_date
    ON events(country_code, status, date_start);

-- Частичный индекс для публичных событий (если status='PUBLISHED' используется часто)
CREATE INDEX IF NOT EXISTS idx_events_pub_country_date
    ON events(country_code, date_start)
    WHERE status = 'PUBLISHED';

CREATE INDEX IF NOT EXISTS idx_events_topic ON events(topic_id);
CREATE INDEX IF NOT EXISTS idx_events_organizer ON events(organizer_id);

-- =========================
-- event_media
-- =========================
CREATE TABLE IF NOT EXISTS event_media (
                                           id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_id     UUID NOT NULL,
    kind         VARCHAR(32) NOT NULL,
    url          TEXT NOT NULL,
    width        INTEGER,
    height       INTEGER,
    content_type VARCHAR(255),
    size_bytes   BIGINT,
    sort_order   INTEGER NOT NULL DEFAULT 0,
    CONSTRAINT fk_event_media_event
    FOREIGN KEY (event_id) REFERENCES events(id)
    ON UPDATE CASCADE ON DELETE CASCADE
    );

-- Быстрая выборка медиа по событию и сортировке
CREATE INDEX IF NOT EXISTS idx_event_media_event_sort ON event_media(event_id, sort_order);

-- =========================
-- Дополнительно (опционально): проверки консистентности
-- =========================
-- Чтобы избежать неверных интервалов дат
ALTER TABLE events
    ADD CONSTRAINT chk_events_date_range CHECK (date_end >= date_start);

-- Чтобы просмотры/избранное не уходили в минус (на всякий случай)
ALTER TABLE events
    ADD CONSTRAINT chk_events_views_nonneg CHECK (views >= 0);
ALTER TABLE events
    ADD CONSTRAINT chk_events_favorites_nonneg CHECK (favorites >= 0);

