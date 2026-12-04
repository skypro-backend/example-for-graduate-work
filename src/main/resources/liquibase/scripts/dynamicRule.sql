--liquibase formatted sql

--changeset ds:1
CREATE TABLE users
(
    id         BIGSERIAL PRIMARY KEY,
    email      VARCHAR(255) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    last_name  VARCHAR(255) NOT NULL,
    phone      VARCHAR(255) NOT NULL,
    role       VARCHAR(50)  NOT NULL,
    image      VARCHAR(255)
);

--changeset ds:2
CREATE TABLE ads
(
    pk          BIGSERIAL PRIMARY KEY,
    author_id   BIGINT       NOT NULL,
    title       VARCHAR(255) NOT NULL,
    price       INTEGER      NOT NULL,
    description TEXT,
    image       VARCHAR(255),
    CONSTRAINT fk_ads_author FOREIGN KEY (author_id) REFERENCES users (id) ON DELETE CASCADE
);

--changeset ds:3
CREATE TABLE comments
(
    pk         BIGSERIAL PRIMARY KEY,
    ad_id      BIGINT NOT NULL,
    author_id  BIGINT NOT NULL,
    text       TEXT   NOT NULL,
    created_at BIGINT NOT NULL,
    CONSTRAINT fk_comments_ad FOREIGN KEY (ad_id) REFERENCES ads (pk) ON DELETE CASCADE,
    CONSTRAINT fk_comments_author FOREIGN KEY (author_id) REFERENCES users (id) ON DELETE CASCADE
);