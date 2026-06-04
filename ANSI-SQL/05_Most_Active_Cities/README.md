# Exercise 5: Most Active Cities

## Problem Statement
List the top 5 cities with the highest number of distinct user registrations.

## Query Logic
1. Join the `Events` table with the `Registrations` table.
2. Group the records by `Events.city` (the location of the events being registered for).
3. Count the unique users using `COUNT(DISTINCT r.user_id)` to measure distinct user engagement per city.
4. Order the records in descending order of distinct registrations and limit the result to the top 5 rows.

## SQL Query
```sql
SELECT 
    e.city AS event_city,
    COUNT(DISTINCT r.user_id) AS distinct_registrations_count
FROM Events e
JOIN Registrations r ON e.event_id = r.event_id
GROUP BY e.city
ORDER BY distinct_registrations_count DESC
LIMIT 5;
```

## Sample Expected Output
On the sample dataset:
- New York (event 1): registered users 1, 2 (2 distinct users)
- Chicago (event 2): registered users 3, 4 (2 distinct users)
- Los Angeles (event 3): registered user 5 (1 distinct user)

| event_city | distinct_registrations_count |
|---|---|
| New York | 2 |
| Chicago | 2 |
| Los Angeles | 1 |
