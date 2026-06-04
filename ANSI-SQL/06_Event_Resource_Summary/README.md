# Exercise 6: Event Resource Summary

## Problem Statement
Generate a report showing the number of resources (PDFs, images, links) uploaded for each event.

## Query Logic
1. Start with a `LEFT JOIN` between `Events` and `Resources` to ensure that events with no uploaded resources are included in the summary report.
2. Group by the `event_id` and the `title` of the event.
3. Use conditional aggregation with `SUM(CASE WHEN ... THEN 1 ELSE 0 END)` to count occurrences of specific resource types (`pdf`, `image`, `link`).
4. Count the absolute total of resources using `COUNT(r.resource_id)`.
5. Order the output by the total number of resources in descending order.

## SQL Query
```sql
SELECT 
    e.event_id,
    e.title AS event_title,
    SUM(CASE WHEN r.resource_type = 'pdf' THEN 1 ELSE 0 END) AS pdf_count,
    SUM(CASE WHEN r.resource_type = 'image' THEN 1 ELSE 0 END) AS image_count,
    SUM(CASE WHEN r.resource_type = 'link' THEN 1 ELSE 0 END) AS link_count,
    COUNT(r.resource_id) AS total_resources
FROM Events e
LEFT JOIN Resources r ON e.event_id = r.event_id
GROUP BY e.event_id, e.title
ORDER BY total_resources DESC, e.event_id ASC;
```

## Sample Expected Output
On the sample dataset:
- Event 1 has 1 PDF resource.
- Event 2 has 1 Image resource.
- Event 3 has 1 Link resource.

| event_id | event_title | pdf_count | image_count | link_count | total_resources |
|---|---|---|---|---|---|
| 1 | Tech Innovators Meetup | 1 | 0 | 0 | 1 |
| 2 | AI & ML Conference | 0 | 1 | 0 | 1 |
| 3 | Frontend Development Bootcamp | 0 | 0 | 1 | 1 |
