CREATE TABLE IF NOT EXISTS category
(
    id
    BIGINT
    GENERATED
    BY
    DEFAULT AS
    IDENTITY
    PRIMARY
    KEY,
    name
    VARCHAR
(
    255
)
    );

CREATE TABLE IF NOT EXISTS actor
(
    id
    BIGINT
    GENERATED
    BY
    DEFAULT AS
    IDENTITY
    PRIMARY
    KEY,
    name
    VARCHAR
(
    255
),
    bio VARCHAR
(
    255
)
    );

CREATE TABLE IF NOT EXISTS film
(
    id
    BIGINT
    GENERATED
    BY
    DEFAULT AS
    IDENTITY
    PRIMARY
    KEY,
    titre
    VARCHAR
(
    255
) NOT NULL,
    description VARCHAR
(
    255
),
    release_year INT,
    duration INT NOT NULL,
    release_date TIMESTAMP,
    category_id BIGINT NOT NULL,
    CONSTRAINT FK_FILM_ON_CATEGORY FOREIGN KEY
(
    category_id
) REFERENCES category
(
    id
)
    );

CREATE TABLE IF NOT EXISTS film_actor
(
    film_id
    BIGINT
    NOT
    NULL,
    actor_id
    BIGINT
    NOT
    NULL,
    CONSTRAINT
    fk_filact_on_film
    FOREIGN
    KEY
(
    film_id
) REFERENCES film
(
    id
),
    CONSTRAINT fk_filact_on_actor FOREIGN KEY
(
    actor_id
) REFERENCES actor
(
    id
)
    );

CREATE TABLE IF NOT EXISTS category_films
(
    category_id
    BIGINT
    NOT
    NULL,
    films_id
    BIGINT
    NOT
    NULL,
    CONSTRAINT
    fk_catfil_on_category
    FOREIGN
    KEY
(
    category_id
) REFERENCES category
(
    id
),
    CONSTRAINT fk_catfil_on_film FOREIGN KEY
(
    films_id
) REFERENCES film
(
    id
)
    );