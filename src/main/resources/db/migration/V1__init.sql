CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(32) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       first_name VARCHAR(16),
                       last_name VARCHAR(16),
                       phone VARCHAR(20),
                       role VARCHAR(20) NOT NULL,
                       image VARCHAR(255)
);

CREATE TABLE ads (
                     id BIGSERIAL PRIMARY KEY,
                     title VARCHAR(32) NOT NULL,
                     price INTEGER NOT NULL CHECK (price >= 0 AND price <= 10000000),
                     description VARCHAR(64),
                     image VARCHAR(255),
                     author_id BIGINT NOT NULL REFERENCES users(id)
);

CREATE TABLE comments (
                          id BIGSERIAL PRIMARY KEY,
                          text VARCHAR(64) NOT NULL,
                          created_at TIMESTAMP NOT NULL,
                          author_id BIGINT NOT NULL REFERENCES users(id),
                          ad_id BIGINT NOT NULL REFERENCES ads(id)
);