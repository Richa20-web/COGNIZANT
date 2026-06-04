# Exercise 2: Top Rated Events

## Problem Statement
Identify events with the highest average rating, considering only those that have received at least 10 feedback submissions.

## Query Logic
1. Join the `Events` table with the `Feedback` table.
2. Group the results by `event_id` and `title`.
3. Use the `HAVING` clause to filter out events with fewer than 10 feedback submissions (`COUNT(feedback_id) >= 10`).
4. Calculate the average rating using `AVG(rating)`.
5. Order the results by the average rating in descending order to show the highest-rated events first.

## SQL Query
```sql
SELECT 
    e.event_id,
    e.title AS event_title,
    AVG(f.rating) AS average_rating,
    COUNT(f.feedback_id) AS feedback_count
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(f.feedback_id) >= 10
ORDER BY average_rating DESC;
```

## Sample Expected Output
On the sample dataset, no events have received at least 10 feedback submissions, so the result set will be empty. However, this query is syntactically correct and will yield results once the database scale increases.
