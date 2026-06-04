# Exercise 3: Inactive Users

## Problem Statement
Retrieve users who have not registered for any events in the last 90 days.

## Query Logic
1. We query the `Users` table.
2. We use a correlated subquery with `NOT EXISTS` to exclude any users who have at least one registration in the `Registrations` table where `registration_date` is greater than or equal to 90 days ago.
3. In MySQL, the date arithmetic is handled using `DATE_SUB(CURDATE(), INTERVAL 90 DAY)`.
4. This ensures that users who have never registered, or whose registration was more than 90 days ago, are included.

## SQL Query
```sql
SELECT 
    u.user_id,
    u.full_name,
    u.email,
    u.registration_date AS user_registration_date
FROM Users u
WHERE NOT EXISTS (
    SELECT 1 
    FROM Registrations r 
    WHERE r.user_id = u.user_id 
      AND r.registration_date >= DATE_SUB(CURDATE(), INTERVAL 90 DAY)
);
```

## Sample Expected Output
On the sample dataset (as of the current date in 2026), all users registered back in late 2024 / early 2025, and all registrations were in 2025. Thus, everyone is inactive (having no registrations in the last 90 days). All five users will be returned.
