-- Categories
INSERT INTO category (name) VALUES ('Action');
INSERT INTO category (name) VALUES ('Comedy');
INSERT INTO category (name) VALUES ('Drama');
INSERT INTO category (name) VALUES ('Horror');
INSERT INTO category (name) VALUES ('Sci-Fi');

-- Films
INSERT INTO film (titre, description, release_year, duration, release_date, category_id) VALUES ('Inception', 'A thief who steals corporate secrets', 2010, 148, '2010-07-16', 5);
INSERT INTO film (titre, description, release_year, duration, release_date, category_id) VALUES ('The Dark Knight', 'Batman fights the Joker', 2008, 152, '2008-07-18', 1);
INSERT INTO film (titre, description, release_year, duration, release_date, category_id) VALUES ('The Godfather', 'A mafia family story', 1972, 175, '1972-03-24', 3);
INSERT INTO film (titre, description, release_year, duration, release_date, category_id) VALUES ('The Hangover', 'A wild bachelor party in Vegas', 2009, 100, '2009-06-05', 2);
INSERT INTO film (titre, description, release_year, duration, release_date, category_id) VALUES ('The Shining', 'A family haunted in a hotel', 1980, 146, '1980-05-23', 4);

-- Actors
INSERT INTO actor (name, bio) VALUES ('Leonardo DiCaprio', 'American actor born 1974');
INSERT INTO actor (name, bio) VALUES ('Christian Bale', 'British actor born 1974');
INSERT INTO actor (name, bio) VALUES ('Marlon Brando', 'American actor born 1924');
INSERT INTO actor (name, bio) VALUES ('Bradley Cooper', 'American actor born 1975');
INSERT INTO actor (name, bio) VALUES ('Jack Nicholson', 'American actor born 1937');

-- Film_Actor (ManyToMany)
INSERT INTO film_actor (film_id, actor_id) VALUES (1, 1);
INSERT INTO film_actor (film_id, actor_id) VALUES (2, 2);
INSERT INTO film_actor (film_id, actor_id) VALUES (3, 3);
INSERT INTO film_actor (film_id, actor_id) VALUES (4, 4);
INSERT INTO film_actor (film_id, actor_id) VALUES (5, 5);
INSERT INTO film_actor (film_id, actor_id) VALUES (1, 2);
INSERT INTO film_actor (film_id, actor_id) VALUES (3, 5);