# Exercise 1: User Upcoming Events

## Problem Statement
Show a list of all upcoming events a user is registered for in their city, sorted by date.

## Query Logic
1. Join the `Users` table with the `Registrations` and `Events` tables to link users to the events they are attending.
2. Filter the events where `status = 'upcoming'`.
3. Filter the matches where the event's city matches the user's city (`u.city = e.city`).
4. Sort the result set by the event's `start_date` in ascending order.

## SQL Query
```sql
SELECT 
    u.user_id,
    u.full_name AS user_name,
    u.city AS user_city,
    e.event_id,
    e.title AS event_title,
    e.start_date AS event_start_date
FROM Users u
JOIN Registrations r ON u.user_id = r.user_id
JOIN Events e ON r.event_id = e.event_id
WHERE e.status = 'upcoming'
  AND e.city = u.city
ORDER BY e.start_date ASC;
```

## Sample Expected Output
On the sample dataset, Alice Johnson (user_id 1) lives in New York and is registered for "Tech Innovators Meetup" (event_id 1) which is in New York and has status 'upcoming'.

| user_id | user_name | user_city | event_id | event_title | event_start_date |
|---|---|---|---|---|---|
| 1 | Alice Johnson | New York | 1 | Tech Innovators Meetup | 2025-06-10 10:00:00 |
