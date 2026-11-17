INSERT INTO seats (screen_number, seat_row, seat_number)
SELECT 1, r, n
FROM generate_series(1, 5) AS r, generate_series(1, 8) AS n;
-- this isnt safe being run again as the UNIQUE constrain rejects duplicates

INSERT INTO bookings (screening_id, seat_id, customer_name)
VALUES (1, 1, 'Test Customer');

