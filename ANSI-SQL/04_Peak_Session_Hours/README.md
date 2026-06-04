# Exercise 4: Peak Session Hours

## Problem Statement
Count how many sessions are scheduled between 10 AM to 12 PM for each event.

## Query Logic
1. Perform a `LEFT JOIN` from `Events` to `Sessions` so that events with zero sessions in this timeframe are still displayed in the output.
2. In the join condition `ON`, specify `e.event_id = s.event_id` and filter the session start times.
3. Use the MySQL `TIME()` function to extract the time component from `start_time` and ensure it is between `10:00:00` and `12:00:00` (inclusive).
4. Group by `event_id` and `title`.
5. Aggregate the sessions count using `COUNT(s.session_id)` to count only matched sessions.

## SQL Query
```sql
SELECT 
    e.event_id,
    e.title AS event_title,
    COUNT(s.session_id) AS peak_sessions_count
FROM Events e
LEFT JOIN Sessions s ON e.event_id = s.event_id 
  AND TIME(s.start_time) >= '10:00:00' 
  AND TIME(s.start_time) <= '12:00:00'
GROUP BY e.event_id, e.title
ORDER BY peak_sessions_count DESC, e.event_id ASC;
```

## Sample Expected Output
On the sample dataset:
- **Tech Innovators Meetup** (event_id 1): has 2 sessions:
  - Session 1 (Opening Keynote): Starts at 10:00:00 (Matches)
  - Session 2 (Future of Web Dev): Starts at 11:15:00 (Matches)
  - Total count: 2
- **AI & ML Conference** (event_id 2): has 1 session:
  - Session 3 (AI in Healthcare): Starts at 09:30:00 (Does not match)
  - Total count: 0
- **Frontend Development Bootcamp** (event_id 3): has 1 session:
  - Session 4 (Intro to HTML5): Starts at 10:00:00 (Matches)
  - Total count: 1

| event_id | event_title | peak_sessions_count |
|---|---|---|
| 1 | Tech Innovators Meetup | 2 |
| 3 | Frontend Development Bootcamp | 1 |
| 2 | AI & ML Conference | 0 |
