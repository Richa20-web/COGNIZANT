# ANSI SQL using MySQL Exercises

This repository contains solutions to 25 database queries using ANSI SQL compliant syntax on MySQL. The queries are designed around a **Tech Event Management System** schema.

## Database Schema

```mermaid
erDiagram
    Users ||--o{ Events : "organizes"
    Users ||--o{ Registrations : "registers"
    Users ||--o{ Feedback : "provides"
    Events ||--o{ Sessions : "has"
    Events ||--o{ Registrations : "has"
    Events ||--o{ Feedback : "receives"
    Events ||--o{ Resources : "has"
    
    Users {
        int user_id PK
        varchar full_name
        varchar email UK
        varchar city
        date registration_date
    }
    Events {
        int event_id PK
        varchar title
        text description
        varchar city
        datetime start_date
        datetime end_date
        enum status
        int organizer_id FK
    }
    Sessions {
        int session_id PK
        int event_id FK
        varchar title
        varchar speaker_name
        datetime start_time
        datetime end_time
    }
    Registrations {
        int registration_id PK
        int user_id FK
        int event_id FK
        date registration_date
    }
    Feedback {
        int feedback_id PK
        int user_id FK
        int event_id FK
        int rating
        text comments
        date feedback_date
    }
    Resources {
        int resource_id PK
        int event_id FK
        enum resource_type
        varchar resource_url
        datetime uploaded_at
    }
```

### Table Definitions

1. **Users**: Stores registered accounts details (id, name, email, city, registration date).
2. **Events**: Lists tech meetups/conferences, their dates, status (upcoming, completed, cancelled), and the organizer ID.
3. **Sessions**: Details specific time blocks (talks, keynotes) inside events, speaker names, and start/end times.
4. **Registrations**: Logs which users have registered for which events, and the date they signed up.
5. **Feedback**: Contains user ratings (1 to 5) and textual reviews for events they attended.
6. **Resources**: Links reference URLs (pdfs, images, links) uploaded for each event.

---

## Exercise Index

Click on the links below to view the query code and explanations for each program.

| # | Exercise Folder | Goal Description |
|---|-----------------|------------------|
| 1 | [01_User_Upcoming_Events](./01_User_Upcoming_Events) | Show upcoming events user registered for in their city. |
| 2 | [02_Top_Rated_Events](./02_Top_Rated_Events) | Events with highest average rating (min 10 feedbacks). |
| 3 | [03_Inactive_Users](./03_Inactive_Users) | Retrieve users who didn't register for any event in last 90 days. |
| 4 | [04_Peak_Session_Hours](./04_Peak_Session_Hours) | Count sessions scheduled between 10 AM to 12 PM per event. |
| 5 | [05_Most_Active_Cities](./05_Most_Active_Cities) | Top 5 cities with highest distinct user registrations. |
| 6 | [06_Event_Resource_Summary](./06_Event_Resource_Summary) | PDF, Image, and Link counts uploaded per event. |
| 7 | [07_Low_Feedback_Alerts](./07_Low_Feedback_Alerts) | Feedbacks with ratings below 3 with user details and comments. |
| 8 | [08_Sessions_per_Upcoming_Event](./08_Sessions_per_Upcoming_Event) | Upcoming events paired with their scheduled session count. |
| 9 | [09_Organizer_Event_Summary](./09_Organizer_Event_Summary) | Summary of events (upcoming/completed/cancelled) per organizer. |
| 10 | [10_Feedback_Gap](./10_Feedback_Gap) | Find events with registrations but zero feedback entries. |
| 11 | [11_Daily_New_User_Count](./11_Daily_New_User_Count) | Group user signups per day over the last 7 days. |
| 12 | [12_Event_with_Maximum_Sessions](./12_Event_with_Maximum_Sessions) | Find the event(s) with the highest number of sessions. |
| 13 | [13_Average_Rating_per_City](./13_Average_Rating_per_City) | Average rating of events conducted in each city. |
| 14 | [14_Most_Registered_Events](./14_Most_Registered_Events) | Top 3 events based on total number of registrations. |
| 15 | [15_Event_Session_Time_Conflict](./15_Event_Session_Time_Conflict) | Identify overlapping sessions within the same event. |
| 16 | [16_Unregistered_Active_Users](./16_Unregistered_Active_Users) | Users registered in the last 30 days but without registrations. |
| 17 | [17_Multi_Session_Speakers](./17_Multi_Session_Speakers) | Speakers presenting more than once across all events. |
| 18 | [18_Resource_Availability_Check](./18_Resource_Availability_Check) | Find events that do not have any resource uploads. |
| 19 | [19_Completed_Events_with_Feedback_Summary](./19_Completed_Events_with_Feedback_Summary) | Completed events summary showing registrations and avg rating. |
| 20 | [20_User_Engagement_Index](./20_User_Engagement_Index) | Number of events registered and feedbacks submitted per user. |
| 21 | [21_Top_Feedback_Providers](./21_Top_Feedback_Providers) | Top 5 users with highest feedback count. |
| 22 | [22_Duplicate_Registrations_Check](./22_Duplicate_Registrations_Check) | Verify if any user registered multiple times for the same event. |
| 23 | [23_Registration_Trends](./23_Registration_Trends) | Month-wise registration count trend over the past 12 months. |
| 24 | [24_Average_Session_Duration_per_Event](./24_Average_Session_Duration_per_Event) | Compute average duration (in minutes) of sessions in each event. |
| 25 | [25_Events_Without_Sessions](./25_Events_Without_Sessions) | Identify events with zero scheduled sessions. |

---

## How to Set Up and Run

1. Open a MySQL terminal or client connection.
2. Run the initialization script to set up database and insert sample records:
   ```sql
   SOURCE schema.sql;
   ```
3. Navigate to any exercise folder and run its `query.sql` to execute the query against the database.
