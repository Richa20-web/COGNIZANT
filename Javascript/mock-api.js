/**
 * mock-api.js
 * Simulates a backend server by overriding window.fetch.
 * This guarantees the application works properly even when opened directly via the file:// protocol.
 */

(function () {
  const originalFetch = window.fetch;

  // Static event copy inside memory to track changes (like registering/reducing seats)
  let eventsDatabase = [
    {
      "id": 1,
      "name": "Grand Music Festival",
      "date": "2026-07-15",
      "category": "Music",
      "location": "Downtown Park",
      "seats": 50,
      "price": 15,
      "description": "An evening of live performances from local bands, food trucks, and family activities.",
      "image": "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?auto=format&fit=crop&w=400&q=80"
    },
    {
      "id": 2,
      "name": "Workshop on Baking",
      "date": "2026-08-10",
      "category": "Food",
      "location": "Community Kitchen",
      "seats": 12,
      "price": 25,
      "description": "Learn the secrets of sourdough bread and French pastries from Master Chef Arthur.",
      "image": "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&w=400&q=80"
    },
    {
      "id": 3,
      "name": "Intro to Web Development",
      "date": "2026-06-30",
      "category": "Technology",
      "location": "Community Tech Hub",
      "seats": 20,
      "price": 0,
      "description": "Get started with HTML, CSS, and JavaScript in this hands-on evening workshop.",
      "image": "https://images.unsplash.com/photo-1531403009284-440f080d1e12?auto=format&fit=crop&w=400&q=80"
    },
    {
      "id": 4,
      "name": "Sunset Yoga Session",
      "date": "2026-06-25",
      "category": "Health",
      "location": "West Lake Meadows",
      "seats": 1,
      "price": 5,
      "description": "Rejuvenate your body and mind with a guided vinyasa yoga flow during sunset.",
      "image": "https://images.unsplash.com/photo-1544367567-0f2fcb009e0b?auto=format&fit=crop&w=400&q=80"
    },
    {
      "id": 5,
      "name": "Charity Marathon",
      "date": "2026-05-01",
      "category": "Sports",
      "location": "Main Boulevard",
      "seats": 100,
      "price": 10,
      "description": "Annual 5k charity run to raise funds for the local children's hospital. (PAST EVENT)",
      "image": "https://images.unsplash.com/photo-1476480862126-209bfaa8edc8?auto=format&fit=crop&w=400&q=80"
    },
    {
      "id": 6,
      "name": "Intimate Jazz Night",
      "date": "2026-07-20",
      "category": "Music",
      "location": "Blue Note Lounge",
      "seats": 0,
      "price": 30,
      "description": "A cozy evening featuring the local jazz quartet. Very limited seating. (FULL EVENT)",
      "image": "https://images.unsplash.com/photo-1511192336575-5a79af67a629?auto=format&fit=crop&w=400&q=80"
    }
  ];

  // Helper to create Response object
  function createResponse(data, status = 200, statusText = "OK") {
    return new Response(JSON.stringify(data), {
      status: status,
      statusText: statusText,
      headers: { 'Content-Type': 'application/json' }
    });
  }

  // Intercept fetch
  window.fetch = function (input, init) {
    let url = typeof input === 'string' ? input : input.url;

    // Normalize URLs
    if (url.endsWith('events.json') || url.includes('/api/events')) {
      return new Promise((resolve) => {
        // Simulate a small network delay
        setTimeout(() => {
          console.log("[Mock API] GET /api/events called - Returning events database");
          resolve(createResponse(eventsDatabase));
        }, 800);
      });
    }

    if (url.includes('/api/register')) {
      return new Promise((resolve) => {
        // Simulate network delay (Task 12: setTimeout)
        setTimeout(() => {
          try {
            const payload = JSON.parse(init.body);
            console.log("[Mock API] POST /api/register - Received payload:", payload);

            // Validation checks
            if (!payload.name || !payload.email || !payload.eventId) {
              return resolve(createResponse({ error: "Missing required fields." }, 400, "Bad Request"));
            }

            if (payload.email.includes("fail")) {
              return resolve(createResponse({ error: "Simulated registration failure on server." }, 500, "Internal Server Error"));
            }

            // Find event and decrement seats
            const event = eventsDatabase.find(e => e.id === Number(payload.eventId));
            if (!event) {
              return resolve(createResponse({ error: "Event not found." }, 404, "Not Found"));
            }

            if (event.seats <= 0) {
              return resolve(createResponse({ error: "No seats available for this event." }, 400, "Bad Request"));
            }

            // Update database state (decrement seats)
            event.seats--;

            console.log(`[Mock API] Registration successful. Decremented seat count for ${event.name}. Seats remaining: ${event.seats}`);

            resolve(createResponse({
              success: true,
              message: `Successfully registered for "${event.name}"!`,
              registrationId: Math.floor(Math.random() * 100000) + 1000,
              updatedSeats: event.seats
            }));
          } catch (err) {
            console.error("[Mock API] Error parsing JSON body in request:", err);
            resolve(createResponse({ error: "Invalid JSON body." }, 400, "Bad Request"));
          }
        }, 1200); // 1.2 second latency
      });
    }

    // Pass through to original fetch if it doesn't match our API patterns
    return originalFetch.apply(this, arguments);
  };
})();
