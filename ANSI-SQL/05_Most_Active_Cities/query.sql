-- 5. Most Active Cities
-- List the top 5 cities with the highest number of distinct user registrations.
-- (Grouping by the city where the events are hosted)

SELECT 
    e.city AS event_city,
    COUNT(DISTINCT r.user_id) AS distinct_registrations_count
FROM Events e
JOIN Registrations r ON e.event_id = r.event_id
GROUP BY e.city
ORDER BY distinct_registrations_count DESC
LIMIT 5;
