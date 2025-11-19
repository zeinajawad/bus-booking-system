create or replace function digest(text, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function digest(text, text) owner to bususer;

create or replace function digest(bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function digest(bytea, text) owner to bususer;

create or replace function hmac(text, text, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function hmac(text, text, text) owner to bususer;

create or replace function hmac(bytea, bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function hmac(bytea, bytea, text) owner to bususer;

create or replace function crypt(text, text) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function crypt(text, text) owner to bususer;

create or replace function gen_salt(text) returns text
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function gen_salt(text) owner to bususer;

create or replace function gen_salt(text, integer) returns text
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function gen_salt(text, integer) owner to bususer;

create or replace function encrypt(bytea, bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function encrypt(bytea, bytea, text) owner to bususer;

create or replace function decrypt(bytea, bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function decrypt(bytea, bytea, text) owner to bususer;

create or replace function encrypt_iv(bytea, bytea, bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function encrypt_iv(bytea, bytea, bytea, text) owner to bususer;

create or replace function decrypt_iv(bytea, bytea, bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function decrypt_iv(bytea, bytea, bytea, text) owner to bususer;

create or replace function gen_random_bytes(integer) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function gen_random_bytes(integer) owner to bususer;

create or replace function gen_random_uuid() returns uuid
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function gen_random_uuid() owner to bususer;

create or replace function pgp_sym_encrypt(text, text) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_encrypt(text, text) owner to bususer;

create or replace function pgp_sym_encrypt_bytea(bytea, text) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_encrypt_bytea(bytea, text) owner to bususer;

create or replace function pgp_sym_encrypt(text, text, text) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_encrypt(text, text, text) owner to bususer;

create or replace function pgp_sym_encrypt_bytea(bytea, text, text) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_encrypt_bytea(bytea, text, text) owner to bususer;

create or replace function pgp_sym_decrypt(bytea, text) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_decrypt(bytea, text) owner to bususer;

create or replace function pgp_sym_decrypt_bytea(bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_decrypt_bytea(bytea, text) owner to bususer;

create or replace function pgp_sym_decrypt(bytea, text, text) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_decrypt(bytea, text, text) owner to bususer;

create or replace function pgp_sym_decrypt_bytea(bytea, text, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_sym_decrypt_bytea(bytea, text, text) owner to bususer;

create or replace function pgp_pub_encrypt(text, bytea) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_encrypt(text, bytea) owner to bususer;

create or replace function pgp_pub_encrypt_bytea(bytea, bytea) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_encrypt_bytea(bytea, bytea) owner to bususer;

create or replace function pgp_pub_encrypt(text, bytea, text) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_encrypt(text, bytea, text) owner to bususer;

create or replace function pgp_pub_encrypt_bytea(bytea, bytea, text) returns bytea
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_encrypt_bytea(bytea, bytea, text) owner to bususer;

create or replace function pgp_pub_decrypt(bytea, bytea) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_decrypt(bytea, bytea) owner to bususer;

create or replace function pgp_pub_decrypt_bytea(bytea, bytea) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_decrypt_bytea(bytea, bytea) owner to bususer;

create or replace function pgp_pub_decrypt(bytea, bytea, text) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_decrypt(bytea, bytea, text) owner to bususer;

create or replace function pgp_pub_decrypt_bytea(bytea, bytea, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_decrypt_bytea(bytea, bytea, text) owner to bususer;

create or replace function pgp_pub_decrypt(bytea, bytea, text, text) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_decrypt(bytea, bytea, text, text) owner to bususer;

create or replace function pgp_pub_decrypt_bytea(bytea, bytea, text, text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_pub_decrypt_bytea(bytea, bytea, text, text) owner to bususer;

create or replace function pgp_key_id(bytea) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_key_id(bytea) owner to bususer;

create or replace function armor(bytea) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function armor(bytea) owner to bususer;

create or replace function armor(bytea, text[], text[]) returns text
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function armor(bytea, text[], text[]) owner to bususer;

create or replace function dearmor(text) returns bytea
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function dearmor(text) owner to bususer;

create or replace function pgp_armor_headers(text, out key text, out value text) returns setof record
    immutable
    strict
    parallel safe
    language c
as
$$
begin
-- missing source code
end;
$$;

alter function pgp_armor_headers(text, out text, out text) owner to bususer;

create or replace function get_all_faculty_campuses() returns json
    language plpgsql
as
$$
DECLARE
result JSON;
BEGIN
SELECT json_agg(name) INTO result
FROM faculty_campuses;
RETURN result;
END;
$$;

alter function get_all_faculty_campuses() owner to bususer;

create or replace function get_all_cities() returns json
    language plpgsql
as
$$
DECLARE
result JSON;
BEGIN
SELECT json_agg(name) INTO result
FROM cities;
RETURN result;
END;
$$;

alter function get_all_cities() owner to bususer;

create or replace function get_regions_by_city(p_city_id integer) returns json
    language plpgsql
as
$$
DECLARE
result JSON;
BEGIN
SELECT json_agg(
               json_build_object(
                       'region_id', r.id,
                       'region_name', r.name
               )
       )
INTO result
FROM regions r
WHERE r.city_id = p_city_id;

RETURN result;
END;
$$;

alter function get_regions_by_city(integer) owner to bususer;

create or replace function add_temp_locations(p_student_id integer, p_city_id integer, p_region_id integer, p_region_details text, p_shift_id integer) returns json
    language plpgsql
as
$$
DECLARE
inserted_id INT;
    booking_ref VARCHAR(50);
BEGIN
    -- Generate a unique reference
    booking_ref := 'TMP-' || p_student_id || '-' || to_char(NOW(), 'YYYYMMDDHH24MISS');

    -- Insert into temp_user_locations
INSERT INTO temp_user_locations(student_id, city_id, region_id, region_details, shift_id)
VALUES (p_student_id, p_city_id, p_region_id, p_region_details, p_shift_id)
    RETURNING id INTO inserted_id;

-- Return the inserted record info as JSON
RETURN json_build_object(
        'temp_id', inserted_id,
        'student_id', p_student_id,
        'city_id', p_city_id,
        'region_id', p_region_id,
        'region_details', p_region_details,  -- now included
        'shift_id', p_shift_id,
        'booking_ref', booking_ref
       );
END;
$$;

alter function add_temp_locations(integer, integer, integer, text, integer) owner to bususer;

create or replace function get_dynamic_prices_for_schedule(p_schedule_id integer) returns json
    language plpgsql
as
$$
DECLARE
result JSON;
BEGIN
SELECT json_agg(
               json_build_object(
                       'dynamic_pricing_id', dp.id,
                       'schedule_id', dp.schedule_id,
                       'date', dp.date,
                       'price', dp.price
               )
       ) INTO result
FROM dynamic_pricing dp
WHERE dp.schedule_id = p_schedule_id;

RETURN result;
END;
$$;

alter function get_dynamic_prices_for_schedule(integer) owner to bususer;

create or replace function get_daily_bookings_report() returns json
    language plpgsql
as
$$
DECLARE
result JSON;
BEGIN
WITH booking_counts AS (
    SELECT
        s.id AS schedule_id,
        s.schedule_name,
        sh.id AS shift_id,
        sh.shift_date,
        COUNT(b.id) AS total_bookings
    FROM bookings b
             JOIN shifts sh ON b.shift_id = sh.id
             JOIN schedules s ON sh.schedule_id = s.id
    GROUP BY s.id, s.schedule_name, sh.id, sh.shift_date
)
SELECT json_agg(
               json_build_object(
                       'schedule_id', schedule_id,
                       'schedule_name', schedule_name,
                       'shift_id', shift_id,
                       'shift_date', shift_date,
                       'total_bookings', total_bookings
               )
       )
INTO result
FROM booking_counts;

RETURN COALESCE(result, '[]'::json);
END;
$$;

alter function get_daily_bookings_report() owner to bususer;

create or replace function get_schedule_revenue_report() returns json
    language plpgsql
as
$$
DECLARE
result JSON;
BEGIN
WITH schedule_revenue AS (
    SELECT
        s.id AS schedule_id,
        s.schedule_name,
        sh.id AS shift_id,
        sh.shift_date,
        COALESCE(SUM(b.price), 0) AS total_revenue,
        COUNT(b.id) AS total_bookings
    FROM schedules s
             JOIN shifts sh ON sh.schedule_id = s.id
             LEFT JOIN bookings b
                       ON b.shift_id = sh.id
                           AND b.booking_status = 'confirmed'
    GROUP BY s.id, s.schedule_name, sh.id, sh.shift_date
)
SELECT json_agg(
               json_build_object(
                       'schedule_id', schedule_id,
                       'schedule_name', schedule_name,
                       'shift_id', shift_id,
                       'shift_date', shift_date,
                       'total_revenue', total_revenue,
                       'total_bookings', total_bookings
               )
       )
INTO result
FROM schedule_revenue;

RETURN COALESCE(result, '[]'::json);
END;
$$;

alter function get_schedule_revenue_report() owner to bususer;

create or replace function select_faculty_campus2(selected_name character varying) returns json
    language plpgsql
as
$$
DECLARE
v_id INT;
    v_name TEXT;
BEGIN
SELECT id, name INTO v_id, v_name
FROM faculty_campuses
WHERE name = selected_name;

IF v_id IS NULL THEN
        RAISE EXCEPTION 'Invalid faculty campus selection: %', selected_name;
END IF;

RETURN json_build_object(
        'faculty_campus_id', v_id,
        'faculty_campus_name', v_name
       );
END;
$$;

alter function select_faculty_campus2(varchar) owner to bususer;

create or replace function get_schedules_by_city_campus2(p_city_name character varying, p_faculty_campus_name character varying, p_schedule_id integer DEFAULT NULL::integer) returns json
    language plpgsql
as
$$
DECLARE
v_result JSON;
BEGIN
    IF p_schedule_id IS NOT NULL THEN
        -- Return only the specific schedule with its shifts
SELECT json_build_object(
               'schedule_name', s.schedule_name,
               'type', s.type,
               'days_of_week', s.days_of_week,
               'faculty_campus', fc.name,
               'city', c.name,
               'start_date', s.start_date,
               'end_date', s.end_date,
               'shifts', (
                   SELECT json_agg(
                                  json_build_object(
                                          'id', sh.id,
                                          'shift_date', sh.shift_date,
                                          'actual_departure_time', sh.actual_departure_time,
                                          'actual_arrival_time', sh.actual_arrival_time,
                                          'dayshift', sh.dayshift,
                                          'estimated_duration_minutes', sh.estimated_duration_minutes,
                                          'available_seats', sh.available_seats,
                                          'status', sh.status
                                  )
                                      ORDER BY sh.shift_date
                          )
                   FROM shifts sh
                   WHERE sh.schedule_id = s.id
               )
       )
INTO v_result
FROM schedules s
         JOIN faculty_campuses fc ON s.faculty_campus_id = fc.id
         JOIN cities c ON s.city_id = c.id
WHERE s.id = p_schedule_id
  AND s.is_active = TRUE;

ELSE
        -- Return all schedules filtered by city and campus, including their shifts
SELECT json_agg(
               json_build_object(
                       'schedule_name', s.schedule_name,
                       'type', s.type,
                       'days_of_week', s.days_of_week,
                       'faculty_campus', fc.name,
                       'city', c.name,
                       'start_date', s.start_date,
                       'end_date', s.end_date,
                       'shifts', (
                           SELECT json_agg(
                                          json_build_object(
                                                  'id', sh.id,
                                                  'shift_date', sh.shift_date,
                                                  'actual_departure_time', sh.actual_departure_time,
                                                  'actual_arrival_time', sh.actual_arrival_time,
                                                  'dayshift', sh.dayshift,
                                                  'estimated_duration_minutes', sh.estimated_duration_minutes,
                                                  'available_seats', sh.available_seats,
                                                  'status', sh.status
                                          )
                                              ORDER BY sh.shift_date
                                  )
                           FROM shifts sh
                           WHERE sh.schedule_id = s.id
                       )
               )
       )
INTO v_result
FROM schedules s
         JOIN faculty_campuses fc ON s.faculty_campus_id = fc.id
         JOIN cities c ON s.city_id = c.id
WHERE fc.name = p_faculty_campus_name
  AND c.name = p_city_name
  AND s.is_active = TRUE;
END IF;

RETURN v_result;
END;
$$;

alter function get_schedules_by_city_campus2(varchar, varchar, integer) owner to bususer;

create or replace function select_city2(selected_city character varying) returns json
    language plpgsql
as
$$
DECLARE
v_city_id INTEGER;
BEGIN
SELECT id INTO v_city_id
FROM cities
WHERE name = selected_city;

IF v_city_id IS NULL THEN
        RAISE EXCEPTION 'Invalid city selection: %', selected_city;
END IF;

RETURN json_build_object(
        'city_id', v_city_id
       );
END;
$$;

alter function select_city2(varchar) owner to bususer;

create or replace function get_schedule_ids_by_city_campus(p_city_name character varying, p_faculty_campus_name character varying) returns json
    language plpgsql
as
$$
DECLARE
v_result JSON;
BEGIN
SELECT json_agg(s.id)
INTO v_result
FROM schedules s
         JOIN cities c ON s.city_id = c.id
         JOIN faculty_campuses fc ON s.faculty_campus_id = fc.id
WHERE c.name = p_city_name
  AND fc.name = p_faculty_campus_name
  AND s.is_active = TRUE;

RETURN v_result;
END;
$$;

alter function get_schedule_ids_by_city_campus(varchar, varchar) owner to bususer;

create or replace function get_available_seats_by_shift(p_shift_id integer) returns json
    language plpgsql
as
$$
DECLARE
v_result JSON;
BEGIN
SELECT json_build_object(
               'shift_id', sh.id,
               'available_seats', sh.available_seats
       )
INTO v_result
FROM shifts sh
WHERE sh.id = p_shift_id;

IF v_result IS NULL THEN
        RAISE EXCEPTION 'Shift with ID % does not exist', p_shift_id;
END IF;

RETURN v_result;
END;
$$;

alter function get_available_seats_by_shift(integer) owner to bususer;

create or replace function update_schedule(p_schedule_id integer, p_schedule_name character varying DEFAULT NULL::character varying, p_type character varying DEFAULT NULL::character varying, p_days_of_week character varying DEFAULT NULL::character varying, p_start_date date DEFAULT NULL::date, p_end_date date DEFAULT NULL::date, p_is_active boolean DEFAULT NULL::boolean) returns json
    language plpgsql
as
$$
DECLARE
v_result JSON;
BEGIN
    -- Check if schedule exists
    IF NOT EXISTS (SELECT 1 FROM schedules WHERE id = p_schedule_id) THEN
        RAISE EXCEPTION 'Schedule with ID % does not exist', p_schedule_id;
END IF;

    -- Update only the fields provided (not null)
UPDATE schedules
SET
    schedule_name = COALESCE(p_schedule_name, schedule_name),
    type = COALESCE(p_type, type),
    days_of_week = COALESCE(p_days_of_week, days_of_week),
    start_date = COALESCE(p_start_date, start_date),
    end_date = COALESCE(p_end_date, end_date),
    is_active = COALESCE(p_is_active, is_active),
    created_at = created_at -- keep created_at unchanged
WHERE id = p_schedule_id;

-- Return updated schedule as JSON
SELECT json_build_object(
               'schedule_id', s.id,
               'schedule_name', s.schedule_name,
               'type', s.type,
               'days_of_week', s.days_of_week,
               'start_date', s.start_date,
               'end_date', s.end_date,
               'is_active', s.is_active
       )
INTO v_result
FROM schedules s
WHERE s.id = p_schedule_id;

RETURN v_result;
END;
$$;

alter function update_schedule(integer, varchar, varchar, varchar, date, date, boolean) owner to bususer;

create or replace function add_inactive_schedule(p_schedule_name character varying, p_type character varying, p_faculty_campus_id integer, p_city_id integer, p_days_of_week character varying, p_created_by integer, p_start_date date, p_end_date date) returns json
    language plpgsql
as
$$
DECLARE
v_schedule_id INTEGER;
    v_result JSON;
BEGIN
    -- Validate faculty campus
    IF NOT EXISTS (SELECT 1 FROM faculty_campuses WHERE id = p_faculty_campus_id) THEN
        RAISE EXCEPTION 'Faculty campus ID % does not exist', p_faculty_campus_id;
END IF;

    -- Validate city
    IF NOT EXISTS (SELECT 1 FROM cities WHERE id = p_city_id) THEN
        RAISE EXCEPTION 'City ID % does not exist', p_city_id;
END IF;

    -- Insert schedule as inactive
INSERT INTO schedules (
    schedule_name,
    type,
    faculty_campus_id,
    city_id,
    days_of_week,
    is_active,
    created_by,
    created_at,
    start_date,
    end_date
)
VALUES (
           p_schedule_name,
           p_type,
           p_faculty_campus_id,
           p_city_id,
           p_days_of_week,
           FALSE,             -- inactive
           p_created_by,
           CURRENT_TIMESTAMP,
           p_start_date,
           p_end_date
       )
    RETURNING id INTO v_schedule_id;

-- Return JSON with the new schedule ID
v_result := json_build_object(
        'status', 'success',
        'schedule_id', v_schedule_id,
        'message', 'Inactive schedule added'
    );

RETURN v_result;
END;
$$;

alter function add_inactive_schedule(varchar, varchar, integer, integer, varchar, integer, date, date) owner to bususer;

create or replace function generate_shifts_round_robin(p_schedule_id integer, p_bus_ids text, p_driver_ids text, p_departure_times text, p_available_seats text, p_estimated_duration_minutes integer) returns json
    language plpgsql
as
$$
DECLARE
v_schedule RECORD;
    v_days TEXT[];
    v_day TEXT;
    v_bus_ids_array INTEGER[];
    v_driver_ids_array INTEGER[];
    v_departure_times_array TIME[];
    v_available_seats_array INTEGER[];
    v_current_date DATE;
    v_start_ts TIMESTAMP;
    v_end_ts TIMESTAMP;
    v_idx INT;
    v_total_days INT;
    v_result JSON;
BEGIN
    -- Fetch schedule
SELECT * INTO v_schedule
FROM schedules
WHERE id = p_schedule_id;

IF NOT FOUND THEN
        RAISE EXCEPTION 'Schedule ID % does not exist', p_schedule_id;
END IF;

    -- Activate schedule
UPDATE schedules SET is_active = TRUE WHERE id = p_schedule_id;

-- Parse CSV arrays
v_days := string_to_array(v_schedule.days_of_week, ',');
    v_bus_ids_array := ARRAY(SELECT x::INTEGER FROM unnest(string_to_array(p_bus_ids, ',')) AS x);
    v_driver_ids_array := ARRAY(SELECT x::INTEGER FROM unnest(string_to_array(p_driver_ids, ',')) AS x);
    v_departure_times_array := ARRAY(SELECT x::TIME FROM unnest(string_to_array(p_departure_times, ',')) AS x);
    v_available_seats_array := ARRAY(SELECT x::INTEGER FROM unnest(string_to_array(p_available_seats, ',')) AS x);

    -- Total number of days to loop
    v_total_days := (v_schedule.end_date - v_schedule.start_date) + 1;
    v_idx := 1;

FOR i IN 0 .. v_total_days - 1 LOOP
        v_current_date := v_schedule.start_date + i;

        -- Select corresponding day-of-week label in round-robin
        v_day := v_days[v_idx];

        -- Assign bus/driver/departure/seats using same index
INSERT INTO shifts(
    schedule_id, driver_id, bus_id, shift_date,
    available_seats, status, actual_departure_time, actual_arrival_time,
    created_at, dayshift, estimated_duration_minutes
)
VALUES (
           p_schedule_id,
           v_driver_ids_array[v_idx],
           v_bus_ids_array[v_idx],
           v_current_date,
           v_available_seats_array[v_idx],
           'active',
           v_current_date + v_departure_times_array[v_idx]::interval,
           v_current_date + v_departure_times_array[v_idx]::interval + (p_estimated_duration_minutes || ' minutes')::interval,
           CURRENT_TIMESTAMP,
           v_day,
           p_estimated_duration_minutes
       );

-- Move to next day in days-of-week (round-robin)
v_idx := v_idx + 1;
        IF v_idx > array_length(v_days,1) THEN
            v_idx := 1;
END IF;
END LOOP;

    v_result := json_build_object(
        'status','success',
        'schedule_id', p_schedule_id,
        'message','Shifts created using round-robin days-of-week assignment'
    );

RETURN v_result;
END;
$$;

alter function generate_shifts_round_robin(integer, text, text, text, text, integer) owner to bususer;

create or replace function edit_booking_region(p_booking_id integer, p_student_id integer, p_region_id integer, p_region_details text) returns json
    language plpgsql
as
$$
DECLARE
v_temp_id INT;
BEGIN
    -- 1️⃣ Verify booking exists
    IF NOT EXISTS (
        SELECT 1 FROM bookings
        WHERE id = p_booking_id AND student_id = p_student_id
    ) THEN
        RETURN json_build_object('status','error','message','Booking not found');
END IF;

    -- 2️⃣ Update bookings table
UPDATE bookings
SET region_id = p_region_id,
    region_details = p_region_details
WHERE id = p_booking_id;

-- 3️⃣ Find corresponding temp_user_locations row
SELECT id INTO v_temp_id
FROM temp_user_locations
WHERE student_id = p_student_id
  AND shift_id = (SELECT shift_id FROM bookings WHERE id = p_booking_id)
    LIMIT 1;

-- 4️⃣ Update temp_user_locations if exists
IF v_temp_id IS NOT NULL THEN
UPDATE temp_user_locations
SET region_id = p_region_id,
    region_details = p_region_details,
    created_at = NOW()
WHERE id = v_temp_id;
END IF;

RETURN json_build_object('status','success','message','Region updated in both bookings and temp locations');
END;
$$;

alter function edit_booking_region(integer, integer, integer, text) owner to bususer;

create or replace function edit_booking_schedule_shift(p_booking_id integer, p_student_id integer, p_new_schedule_id integer, p_new_shift_id integer) returns json
    language plpgsql
as
$$
DECLARE
v_current_shift_id INT;
    v_old_schedule_id INT;
    v_new_shift_schedule_id INT;
    v_available_seats INT;
    v_new_price NUMERIC(10,2);
BEGIN
    -- 1️⃣ Verify booking exists
    IF NOT EXISTS (
        SELECT 1 FROM bookings
        WHERE id = p_booking_id AND student_id = p_student_id
    ) THEN
        RETURN json_build_object('status','error','message','Booking not found');
END IF;

    -- 2️⃣ Get current shift_id and schedule_id
SELECT shift_id, s.schedule_id INTO v_current_shift_id, v_old_schedule_id
FROM bookings b
         JOIN shifts s ON b.shift_id = s.id
WHERE b.id = p_booking_id;

-- 3️⃣ Check if new shift exists and belongs to the new schedule
SELECT schedule_id INTO v_new_shift_schedule_id
FROM shifts
WHERE id = p_new_shift_id;

IF v_new_shift_schedule_id IS NULL THEN
        RETURN json_build_object('status','error','message','New shift not found');
    ELSIF v_new_shift_schedule_id <> p_new_schedule_id THEN
        RETURN json_build_object('status','error','message','Shift does not belong to the provided schedule');
END IF;

    -- 4️⃣ Check available seats
SELECT available_seats INTO v_available_seats
FROM shifts
WHERE id = p_new_shift_id;

IF v_available_seats <= 0 THEN
        RETURN json_build_object('status','error','message','No available seats in the selected shift');
END IF;

    -- 5️⃣ Update booking status to pending
UPDATE bookings
SET booking_status = 'pending',
    shift_id = p_new_shift_id,
    price = COALESCE(
            (SELECT price
             FROM dynamic_pricing
             WHERE schedule_id = p_new_schedule_id
               AND date = (SELECT shift_date FROM shifts WHERE id = p_new_shift_id)
             LIMIT 1), price)
WHERE id = p_booking_id;

-- 6️⃣ Update temp_user_locations
UPDATE temp_user_locations
SET shift_id = p_new_shift_id,
    created_at = NOW()
WHERE student_id = p_student_id
  AND shift_id = v_current_shift_id;

-- 7️⃣ Adjust seats
-- Old shift +1
UPDATE shifts
SET available_seats = available_seats + 1
WHERE id = v_current_shift_id;

-- New shift -1
UPDATE shifts
SET available_seats = available_seats - 1
WHERE id = p_new_shift_id;

-- 8️⃣ Get new dynamic price
SELECT price INTO v_new_price
FROM dynamic_pricing
WHERE schedule_id = p_new_schedule_id
  AND date = (SELECT shift_date FROM shifts WHERE id = p_new_shift_id)
    LIMIT 1;

RETURN json_build_object(
        'status','success',
        'message','Booking schedule and shift updated, booking now pending',
        'new_price', v_new_price,
        'old_shift_id', v_current_shift_id,
        'new_shift_id', p_new_shift_id
       );
END;
$$;

alter function edit_booking_schedule_shift(integer, integer, integer, integer) owner to bususer;

create or replace function cancel_booking(p_student_id integer, p_booking_id integer, p_cancellation_reason text DEFAULT NULL::text) returns json
    language plpgsql
as
$$
DECLARE
v_shift_id INT;
    v_price NUMERIC(10,2);
    v_lu_card_id INT;
    v_balance NUMERIC(10,2);
BEGIN
    -- 1️⃣ Verify booking exists and belongs to student
SELECT shift_id, price INTO v_shift_id, v_price
FROM bookings
WHERE id = p_booking_id AND student_id = p_student_id
  AND booking_status <> 'cancelled';

IF NOT FOUND THEN
        RETURN json_build_object('status','error','message','Booking not found or already cancelled');
END IF;

    -- 2️⃣ Update booking status, cancelled_at and reason
UPDATE bookings
SET booking_status = 'cancelled',
    cancelled_at = NOW(),
    cancellation_reason = p_cancellation_reason
WHERE id = p_booking_id;

-- 3️⃣ Add 1 seat back to the shift
UPDATE shifts
SET available_seats = available_seats + 1
WHERE id = v_shift_id;

-- 4️⃣ Refund money to student LU card
SELECT id, balance INTO v_lu_card_id, v_balance
FROM lu_cards
WHERE student_id = p_student_id AND status = 'active';

IF v_lu_card_id IS NULL THEN
        RETURN json_build_object('status','error','message','No active LU card found for refund');
END IF;

UPDATE lu_cards
SET balance = balance + v_price
WHERE id = v_lu_card_id;

-- 5️⃣ Return success info
RETURN json_build_object(
        'status','success',
        'message','Booking cancelled and refunded',
        'refunded_amount', v_price,
        'new_balance', v_balance + v_price,
        'booking_id', p_booking_id
       );
END;
$$;

alter function cancel_booking(integer, integer, text) owner to bususer;

create or replace function update_booking_price_by_schedule2(p_student_id integer, p_city_id integer, p_region_id integer, p_region_details text, p_shift_id integer) returns json
    language plpgsql
as
$$
DECLARE
inserted_temp_id INT;
    inserted_booking_id INT;
    booking_ref VARCHAR(50);
    v_price NUMERIC(10,2);
    v_dynamic_pricing_id INT;
    v_schedule_id INT;
BEGIN
    -- Generate a unique booking reference
    booking_ref := 'BK-' || p_student_id || '-' || to_char(NOW(), 'YYYYMMDDHH24MISS');

    -- Insert into temp_user_locations
INSERT INTO temp_user_locations(student_id, city_id, region_id, region_details, shift_id)
VALUES (p_student_id, p_city_id, p_region_id, p_region_details, p_shift_id)
    RETURNING id INTO inserted_temp_id;

-- Get the schedule_id from the shift
SELECT schedule_id INTO v_schedule_id
FROM shifts
WHERE id = p_shift_id;

-- Get the dynamic pricing for this schedule
SELECT id, price INTO v_dynamic_pricing_id, v_price
FROM dynamic_pricing
WHERE schedule_id = v_schedule_id
    LIMIT 1;

-- Insert into bookings with pending status
INSERT INTO bookings(
    student_id,
    shift_id,
    region_details,
    booking_reference,
    booking_status,
    booking_time,
    region_id,
    dynamic_pricing_id,
    price
)
VALUES (
           p_student_id,
           p_shift_id,
           p_region_details,
           booking_ref,
           'pending',
           NOW(),
           p_region_id,
           v_dynamic_pricing_id,
           v_price
       )
    RETURNING id INTO inserted_booking_id;

-- Return JSON with both temp location and booking info
RETURN json_build_object(
        'temp_id', inserted_temp_id,
        'booking_id', inserted_booking_id,
        'student_id', p_student_id,
        'city_id', p_city_id,
        'region_id', p_region_id,
        'region_details', p_region_details,
        'shift_id', p_shift_id,
        'booking_ref', booking_ref,
        'booking_status', 'pending',
        'price', v_price,
        'dynamic_pricing_id', v_dynamic_pricing_id,
        'schedule_id', v_schedule_id
       );
END;
$$;

alter function update_booking_price_by_schedule2(integer, integer, integer, text, integer) owner to bususer;

create or replace function process_payment1(p_student_id integer, p_booking_id integer) returns json
    language plpgsql
as
$$
DECLARE
v_lu_card_id INT;
    v_balance NUMERIC(10,2);
    v_price NUMERIC(10,2);
    v_new_balance NUMERIC(10,2);
    v_booking_status VARCHAR(20);
    v_shift_id INT;
    v_schedule_id INT;
    v_available_seats INT;
BEGIN
    -- 1️⃣ Get active LU card
SELECT id, balance INTO v_lu_card_id, v_balance
FROM lu_cards
WHERE student_id = p_student_id AND status = 'active';

IF v_lu_card_id IS NULL THEN
        RETURN json_build_object('status', 'error', 'message', 'No active LU card found');
END IF;

    -- 2️⃣ Get booking info
SELECT booking_status, shift_id, s.schedule_id
INTO v_booking_status, v_shift_id, v_schedule_id
FROM bookings b
         JOIN shifts s ON b.shift_id = s.id
WHERE b.id = p_booking_id AND b.student_id = p_student_id;

IF NOT FOUND THEN
        RETURN json_build_object('status', 'error', 'message', 'Booking not found');
END IF;

    IF v_booking_status <> 'pending' THEN
        RETURN json_build_object('status', 'error', 'message', 'Booking already processed');
END IF;

    -- 3️⃣ Get price from dynamic pricing for the schedule
SELECT price INTO v_price
FROM dynamic_pricing
WHERE schedule_id = v_schedule_id
    LIMIT 1;

IF v_price IS NULL THEN
        RETURN json_build_object('status', 'error', 'message', 'Price not found for this schedule');
END IF;

    -- 4️⃣ Check available seats
SELECT available_seats INTO v_available_seats
FROM shifts
WHERE id = v_shift_id;

IF v_available_seats <= 0 THEN
        RETURN json_build_object('status', 'error', 'message', 'No available seats');
END IF;

    -- 5️⃣ Check balance
    IF v_balance IS NULL OR v_balance < v_price THEN
        RETURN json_build_object('status', 'error', 'message', 'Insufficient balance');
END IF;

    -- 6️⃣ Deduct from LU card
    v_new_balance := v_balance - v_price;
UPDATE lu_cards SET balance = v_new_balance WHERE id = v_lu_card_id;

-- 7️⃣ Update booking status to confirmed and set price
UPDATE bookings
SET booking_status = 'confirmed',
    price = v_price
WHERE id = p_booking_id;

-- 8️⃣ Reduce seats
UPDATE shifts
SET available_seats = available_seats - 1
WHERE id = v_shift_id;

-- 9️⃣ Return success
RETURN json_build_object(
        'status', 'success',
        'message', 'Payment completed',
        'deducted_amount', v_price,
        'new_balance', v_new_balance,
        'remaining_seats', v_available_seats - 1
       );
END;
$$;

alter function process_payment1(integer, integer) owner to bususer;

