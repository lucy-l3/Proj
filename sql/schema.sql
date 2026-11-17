CREATE TABLE IF NOT EXISTS movies (
	movie_id SERIAL PRIMARY KEY,
	title VARCHAR(100) NOT NULL,
	genre VARCHAR(50),
	duration INTEGER, --minutes
	age_rating VARCHAR(10)
);

CREATE TABLE IF NOT EXISTS screenings(
    screening_id SERIAL PRIMARY KEY,
    movie_id INTEGER NOT NULL REFERENCES movies(movie_id),
    screen_number INTEGER NOT NULL,
    Start_time TIMESTAMP NOT NULL,
    price NUMERIC(5,2)
);

CREATE TABLE IF NOT EXISTS seats(
    seat_id SERIAL PRIMARY KEY,
    seat_number INTEGER NOT NULL,
    seat_row INTEGER NOT NULL,
    screen_number INTEGER NOT NULL

    UNIQUE (screen_number, seat_row, seat_number)
);

CREATE TABLE IF NOT EXISTS bookings (
    booking_id SERIAL PRIMARY KEY,
    screening_id INTEGER NOT NULL REFERENCES screenings(screening_id),
    seat_id INTEGER NOT NULL REFERENCES seats(seat_id),
    customer_name VARCHAR(100) NOT NULL,
    booking_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (screening_id, seat_id) --prevents 2 customers having the same seat for same screening
);