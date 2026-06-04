/**
 * main.js
 * Implementation of all 14 JavaScript Exercises for the "Local Community Event Portal".
 */

// ==========================================================================
// TASK 13 & DEV LAB: CONSOLE HIJACKING (For onscreen logging)
// ==========================================================================
const originalConsoleLog = console.log;
const originalConsoleError = console.error;
const originalConsoleWarn = console.warn;

function formatLogTimestamp() {
  const now = new Date();
  return now.toTimeString().split(' ')[0] + '.' + String(now.getMilliseconds()).padStart(3, '0');
}

function writeToOnscreenConsole(type, message) {
  const display = document.getElementById('console-logs-display');
  if (!display) return;
  
  const line = document.createElement('div');
  line.className = 'console-line';
  
  const timestamp = document.createElement('span');
  timestamp.className = 'console-timestamp';
  timestamp.textContent = `[${formatLogTimestamp()}]`;
  
  const text = document.createElement('span');
  text.className = `console-log-text console-log-${type}`;
  text.textContent = message;
  
  line.appendChild(timestamp);
  line.appendChild(text);
  display.appendChild(line);
  
  // Auto Scroll
  display.scrollTop = display.scrollHeight;
}

console.log = function (...args) {
  originalConsoleLog.apply(console, args);
  writeToOnscreenConsole('info', args.map(arg => typeof arg === 'object' ? JSON.stringify(arg, null, 2) : arg).join(' '));
};

console.error = function (...args) {
  originalConsoleError.apply(console, args);
  writeToOnscreenConsole('error', args.map(arg => typeof arg === 'object' ? JSON.stringify(arg, null, 2) : arg).join(' '));
};

console.warn = function (...args) {
  originalConsoleWarn.apply(console, args);
  writeToOnscreenConsole('warn', args.map(arg => typeof arg === 'object' ? JSON.stringify(arg, null, 2) : arg).join(' '));
};


// ==========================================================================
// TASK 1: JAVASCRIPT BASICS & SETUP
// ==========================================================================
// Log "Welcome to the Community Portal" using console.log() immediately on file parse
console.log("Welcome to the Community Portal");

// Use an alert to notify when the page is fully loaded
window.addEventListener('load', () => {
  // Dev Lab init
  initDevLabDrawer();
  
  console.log("[Setup] Triggering load notification alert...");
  alert("Welcome to the Community Portal! The page has fully loaded successfully.");
  console.log("[Setup] Page loaded notification alert dismissed.");
  
  // Load database events
  loadEventsWorkflow();
});


// ==========================================================================
// TASK 5: OBJECTS & PROTOTYPES (Defining Constructor & Prototype)
// ==========================================================================
/**
 * Event Constructor
 * Sets event properties (Task 2: const name, date, let seats)
 */
function CommunityEvent(id, name, date, category, location, seats, price, description, image) {
  this.id = id;
  this.name = name;      // Under prototype model, these can be set inside constructor
  this.date = date;
  this.category = category;
  this.location = location;
  this.seats = seats;    // Available seats
  this.price = price;
  this.description = description;
  this.image = image;
}

// Add checkAvailability method to prototype
CommunityEvent.prototype.checkAvailability = function () {
  return this.seats > 0;
};


// ==========================================================================
// TASK 4: FUNCTIONS, SCOPE, CLOSURES & HIGHER-ORDER FUNCTIONS
// ==========================================================================

// Closure to track registrations for a specific category
function createCategoryTracker(categoryName) {
  let registrationsCount = 0; // Encapsulated private scope variable
  
  return function (action = "get") {
    if (action === "increment") {
      registrationsCount++;
      console.log(`[Closure Tracker] Category "${categoryName}" count incremented to: ${registrationsCount}`);
    } else if (action === "decrement") {
      if (registrationsCount > 0) registrationsCount--;
      console.log(`[Closure Tracker] Category "${categoryName}" count decremented to: ${registrationsCount}`);
    }
    return registrationsCount;
  };
}

// Instantiate closure tracker for 'Music' category
const musicRegTracker = createCategoryTracker("Music");

// Higher-order function: accepts a filtering callback function
function filterEventsCustom(eventsArray, filterCallback) {
  // Task 10: Use spread operator to clone list before filtering
  const clonedList = [...eventsArray];
  return clonedList.filter(filterCallback);
}


// ==========================================================================
// STATE VARIABLES & MEMORY DATABASE (Task 6: Array CRUD)
// ==========================================================================
let allEvents = [];          // Master array of events
let userRegisteredIds = [];  // IDs of events user is registered for

// ==========================================================================
// TASK 4: ADD EVENT, REGISTER USER, FILTER CATEGORIES
// ==========================================================================

/**
 * Add a new event to the portal
 * Task 6: Add new events using .push()
 */
function addEvent(eventObj) {
  if (!(eventObj instanceof CommunityEvent)) {
    console.error("Invalid event object. Must be an instance of CommunityEvent.");
    return;
  }
  allEvents.push(eventObj);
  console.log(`[Database] Event "${eventObj.name}" added successfully. Total events: ${allEvents.length}`);
  updateDevLabArrayViews();
}

/**
 * Register a user for an event
 * Task 3: Wrap registration logic in try-catch to handle errors
 */
function registerUser(eventId, userName, userEmail) {
  try {
    console.log(`[Register User] Initiating registration workflow for event ID: ${eventId}`);
    
    // Find the event
    const event = allEvents.find(e => e.id === Number(eventId));
    if (!event) {
      throw new Error(`Registration failed: Event with ID ${eventId} does not exist.`);
    }

    // Task 5 prototype availability method call
    if (!event.checkAvailability()) {
      throw new Error(`Registration failed: "${event.name}" is sold out!`);
    }

    // Register user details (Task 2 template literals)
    const registrationDetails = `User "${userName}" (${userEmail}) registered for "${event.name}" on ${event.date}.`;
    console.log(`[Register User] Success payload details: ${registrationDetails}`);

    // Task 2: Decrement seats count on registration
    event.seats--;
    console.log(`[Register User] Seats count decremented for "${event.name}". Seats remaining: ${event.seats}`);

    // Update user registered array
    if (!userRegisteredIds.includes(event.id)) {
      userRegisteredIds.push(event.id);
    }

    // Closure operation if category is Music
    if (event.category === "Music") {
      musicRegTracker("increment");
    }

    // Refresh display
    renderEventsDOM();
    updatePortalStats();
    updateDevLabArrayViews();
    updateDevLabClosureView();
    updateDevLabPrototypeView(event);

    return { success: true, message: `Successfully registered for "${event.name}"!` };

  } catch (error) {
    console.error(`[Register User Error] Caught in try-catch: ${error.message}`);
    throw error; // Re-throw to be handled by UI form alert
  }
}

/**
 * Cancel user registration
 * Demonstrates incrementing seats back
 */
function cancelRegistration(eventId) {
  try {
    console.log(`[Cancel Registration] Initiating cancellation for event ID: ${eventId}`);
    const event = allEvents.find(e => e.id === Number(eventId));
    if (!event) throw new Error("Event not found.");

    // Increment seat count
    event.seats++;
    console.log(`[Cancel Registration] Seats count incremented for "${event.name}". Seats available: ${event.seats}`);

    // Remove from user registered array
    userRegisteredIds = userRegisteredIds.filter(id => id !== event.id);

    // Closure decrement if category is Music
    if (event.category === "Music") {
      musicRegTracker("decrement");
    }

    renderEventsDOM();
    updatePortalStats();
    updateDevLabArrayViews();
    updateDevLabClosureView();
    updateDevLabPrototypeView(event);

    console.log(`[Cancel Registration] Cancelled reservation for "${event.name}".`);
  } catch (error) {
    console.error(`[Cancel Registration Error] ${error.message}`);
  }
}


// ==========================================================================
// TASK 9: ASYNC JS, PROMISES & ASYNC/AWAI- FETCH SYSTEM
// ==========================================================================

// Demonstrating Promise-based fetching (Task 9: .then() and .catch())
function fetchEventsWithPromises() {
  console.log("[Fetch Promises] Requesting events database via Promise chain...");
  fetch('events.json')
    .then(response => {
      if (!response.ok) throw new Error("Network response was not OK");
      return response.json();
    })
    .then(data => {
      console.log(`[Fetch Promises] Promise resolved. Retrieved ${data.length} events (Not used for rendering).`);
    })
    .catch(error => {
      console.error("[Fetch Promises] Promise failed:", error.message);
    });
}

// Rewrite using async/await and show loading spinner (Task 9)
async function loadEventsWorkflow() {
  const loader = document.getElementById('events-loader');
  const emptyState = document.getElementById('empty-state');
  const grid = document.getElementById('events-grid');
  
  // Show spinner
  loader.classList.remove('hidden');
  grid.classList.add('hidden');
  emptyState.classList.add('hidden');

  // Trigger Promise-chain representation simultaneously for Task 9 demonstration
  fetchEventsWithPromises();

  try {
    console.log("[Fetch Async] Fetching events database via async/await...");
    const response = await fetch('/api/events');
    
    if (!response.ok) {
      throw new Error(`HTTP fetch error! Status: ${response.status}`);
    }

    const rawEvents = await response.json();
    console.log(`[Fetch Async] Raw events fetched successfully. Count: ${rawEvents.length}`);

    // Map raw data into Event instances (Task 5: constructor creation)
    allEvents = [];
    rawEvents.forEach(item => {
      // Create constructor instance
      const eventObj = new CommunityEvent(
        item.id,
        item.name,
        item.date,
        item.category,
        item.location,
        item.seats,
        item.price,
        item.description,
        item.image
      );
      // Push (Task 6)
      addEvent(eventObj);
    });

    // Populate the prototype checks screen with first element
    if (allEvents.length > 0) {
      updateDevLabPrototypeView(allEvents[0]);
    }

    // Render Events in DOM
    renderEventsDOM();
    updatePortalStats();

  } catch (error) {
    console.error("[Fetch Async Error] Failed loading events:", error.message);
    emptyState.classList.remove('hidden');
    emptyState.querySelector('p').textContent = `Failed to fetch events: ${error.message}`;
  } finally {
    // Hide spinner
    loader.classList.add('hidden');
    grid.classList.remove('hidden');
    console.log("[Fetch Async] Loading spinner hidden. Fetch workflow complete.");
  }
}


// ==========================================================================
// TASK 7 & 10: DOM MANIPULATION & MODERN ES6+ RENDERING
// ==========================================================================
/**
 * Render events grid dynamically
 */
function renderEventsDOM() {
  const grid = document.getElementById('events-grid');
  const emptyState = document.getElementById('empty-state');
  
  // Clear previous DOM cards
  grid.innerHTML = '';

  // Get search criteria
  const searchQuery = document.getElementById('search-input').value.trim().toLowerCase();
  const selectedCategory = document.getElementById('category-select').value;

  console.log(`[DOM Render] Filtering list for UI. Search: "${searchQuery}", Category: "${selectedCategory}"`);

  // HOF Callback filter (Task 4: Dynamic searching callbacks, Task 10: spread operator inside filterEventsCustom)
  const filtered = filterEventsCustom(allEvents, (event) => {
    // Search matching (Task 10: Destructuring)
    const { name, category } = event;
    const matchesSearch = name.toLowerCase().includes(searchQuery);
    const matchesCategory = selectedCategory === "All" || category === selectedCategory;
    
    return matchesSearch && matchesCategory;
  });

  // Task 3: Use if-else to hide past or full events
  // User Story: As a user, I want only upcoming events with seats to be displayed.
  const displayEvents = [];
  const todayStr = new Date().toISOString().split('T')[0]; // Format: 2026-06-04

  // Task 3: Loop and apply condition check
  filtered.forEach(event => {
    // Check if event is past OR event has no seats
    if (event.date < todayStr) {
      console.log(`[DOM Condition] Hiding past event: "${event.name}" (${event.date})`);
    } else if (event.seats <= 0) {
      console.log(`[DOM Condition] Hiding full event: "${event.name}" (Seats: ${event.seats})`);
    } else {
      // Upcoming and has seats!
      displayEvents.push(event);
    }
  });

  // Update active event count stats
  document.getElementById('stat-active-events').textContent = displayEvents.length;

  if (displayEvents.length === 0) {
    emptyState.classList.remove('hidden');
    return;
  }
  emptyState.classList.add('hidden');

  // DOM creation (Task 7 & Task 10: Default parameters function)
  createAndAppendEventCards(displayEvents);
}

/**
 * Creates DOM elements for events (Task 7)
 */
function createAndAppendEventCards(eventsList = []) {
  const grid = document.getElementById('events-grid');

  eventsList.forEach(event => {
    // Destructuring (Task 10)
    const { id, name, date, category, location, seats, price, description, image } = event;
    
    // Create card container
    const card = document.createElement('div');
    card.className = `event-card event-card-id-${id}`;
    // Initially hide elements if we want to run jQuery fadeIn on insertion
    card.style.display = 'none';

    // Formatted date string
    const formattedDate = new Date(date).toLocaleDateString('en-US', {
      weekday: 'short',
      year: 'numeric',
      month: 'short',
      day: 'numeric'
    });

    const isUserRegistered = userRegisteredIds.includes(id);

    // Build inner HTML structure
    card.innerHTML = `
      <div class="card-img-wrapper">
        <img src="${image}" alt="${name}">
        <span class="badge-tag tag-${category.toLowerCase()}">${category}</span>
        <span class="status-indicator status-available">Available</span>
      </div>
      <div class="card-body">
        <div class="card-date">
          <i class="fa-regular fa-calendar"></i> ${formattedDate}
        </div>
        <h3 class="card-title">${name}</h3>
        <p class="card-desc">${description}</p>
        
        <div class="card-meta">
          <div class="meta-item">
            <i class="fa-solid fa-location-dot"></i>
            <span>${location}</span>
          </div>
          <div class="meta-item">
            <i class="fa-solid fa-chair"></i>
            <span class="${seats <= 3 ? 'meta-seats-warning' : ''}">${seats} seats left</span>
          </div>
        </div>
        
        ${isUserRegistered 
          ? `<button class="btn btn-secondary cancel-booking-btn" data-id="${id}">
              <i class="fa-solid fa-xmark"></i> Cancel Booking
             </button>`
          : `<button class="btn btn-primary register-trigger-btn" data-id="${id}" onclick="openRegistrationModal(${id})">
              <i class="fa-solid fa-arrow-right-to-bracket"></i> Register Now
             </button>`
        }
      </div>
    `;

    // Append to grid (Task 7)
    grid.appendChild(card);

    // Task 14: jQuery .fadeIn() to animate elements card insertion
    $(`.event-card-id-${id}`).fadeIn(500);
  });

  // Attach cancel events handlers via querySelectorAll
  document.querySelectorAll('.cancel-booking-btn').forEach(btn => {
    btn.addEventListener('click', (e) => {
      const eventId = Number(e.currentTarget.getAttribute('data-id'));
      
      // Task 14: jQuery animation fadeOut card before trigger cancellation
      $(`.event-card-id-${eventId}`).fadeOut(400, () => {
        cancelRegistration(eventId);
      });
    });
  });
}


// ==========================================================================
// TASK 8: EVENT HANDLING (Click, Change, Keydown)
// ==========================================================================

// Task 8: Filter events by category (onchange)
document.getElementById('category-select').addEventListener('change', (event) => {
  console.log(`[Event: Change] Category selected: ${event.target.value}`);
  renderEventsDOM();
});

// Task 8: Quick search by name (keydown on search box)
document.getElementById('search-input').addEventListener('keydown', (event) => {
  console.log(`[Event: Keydown] Pressed key: "${event.key}" - Input value: "${event.target.value}"`);
  
  // Use setTimeout or run rendering instantly. Let's filter instantly on input keydown
  // To capture latest input value, we can run on keyup or input, but the exercise specifically asks for keydown.
  // We trigger rendering on keydown, using a micro delay so character register in input buffer first
  setTimeout(() => {
    renderEventsDOM();
  }, 10);
});

// Modal Toggles (onclick click handlers)
function openRegistrationModal(eventId) {
  const event = allEvents.find(e => e.id === eventId);
  if (!event) return;

  console.log(`[Modal] Opening registration modal for event: "${event.name}"`);
  
  document.getElementById('form-event-id').value = eventId;
  document.getElementById('modal-event-title').textContent = `Register for ${event.name}`;
  document.getElementById('modal-event-subtitle').textContent = `${event.category} Event • ${event.location}`;
  
  // Clear previous form inputs and errors
  document.getElementById('registration-form').reset();
  document.getElementById('error-name').textContent = '';
  document.getElementById('error-email').textContent = '';
  
  // Show Modal
  document.getElementById('register-modal').classList.remove('hidden');
}

// Close modal trigger
document.getElementById('close-modal-btn').addEventListener('click', closeModal);
document.getElementById('cancel-registration-btn').addEventListener('click', closeModal);

function closeModal() {
  document.getElementById('register-modal').classList.add('hidden');
  console.log("[Modal] Registration modal closed.");
}


// ==========================================================================
// TASK 11 & 12: FORM SUBMISSION, VALIDATION & AJAX FETCH POST
// ==========================================================================

// Task 14: Use $('#registerBtn') style jQuery click handler to submit the registration form
$('#registration-form').on('submit', async function (event) {
  // Task 11: Prevent default form behavior
  event.preventDefault();
  
  console.log("[Form Submission] Intercepted submit event. Initiating form validation...");

  // Task 11: Capture elements using form.elements
  const form = event.currentTarget;
  const eventId = form.elements['eventId'].value;
  const nameInput = form.elements['name'];
  const emailInput = form.elements['email'];
  
  const nameVal = nameInput.value.trim();
  const emailVal = emailInput.value.trim();

  // Reset errors
  document.getElementById('error-name').textContent = '';
  document.getElementById('error-email').textContent = '';
  nameInput.classList.remove('invalid-input');
  emailInput.classList.remove('invalid-input');

  let hasErrors = false;

  // Validate Name (inline errors)
  if (nameVal === "") {
    document.getElementById('error-name').textContent = "Full name is required.";
    nameInput.classList.add('invalid-input');
    hasErrors = true;
  } else if (nameVal.length < 3) {
    document.getElementById('error-name').textContent = "Name must be at least 3 characters long.";
    nameInput.classList.add('invalid-input');
    hasErrors = true;
  }

  // Validate Email (inline errors)
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  if (emailVal === "") {
    document.getElementById('error-email').textContent = "Email address is required.";
    emailInput.classList.add('invalid-input');
    hasErrors = true;
  } else if (!emailRegex.test(emailVal) && emailVal !== "fail") {
    document.getElementById('error-email').textContent = "Please enter a valid email address.";
    emailInput.classList.add('invalid-input');
    hasErrors = true;
  }

  if (hasErrors) {
    console.warn("[Form Submission] Validation failed. Submission halted.");
    return;
  }

  console.log("[Form Submission] Validation passed. Requesting API registration...");

  // Disable submit button & show form spinner
  const submitBtn = document.getElementById('submit-registration-btn');
  const btnText = submitBtn.querySelector('.btn-text');
  const btnSpinner = submitBtn.querySelector('.btn-spinner');
  
  submitBtn.disabled = true;
  btnText.textContent = "Processing ticket...";
  btnSpinner.classList.remove('hidden');

  // Prepare payload (Task 13 payload printout)
  const postPayload = {
    eventId: eventId,
    name: nameVal,
    email: emailVal
  };

  // Log AJAX Details to Dev Lab (Task 13 log payloads)
  document.getElementById('ajax-request-payload').textContent = JSON.stringify(postPayload, null, 2);
  document.getElementById('ajax-response-payload').textContent = "Waiting for server response (1.2s delay simulations)...";

  try {
    // Task 12: Use fetch() to POST user data to a mock API (intercepted by mock-api.js)
    console.log("[AJAX fetch] Dispatching POST /api/register request payload:", postPayload);
    const response = await fetch('/api/register', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(postPayload)
    });

    const result = await response.json();
    
    // Log Response details to Dev Lab
    document.getElementById('ajax-response-payload').textContent = `HTTP Status: ${response.status}\nPayload:\n${JSON.stringify(result, null, 2)}`;

    if (!response.ok) {
      throw new Error(result.error || "Server registration failed.");
    }

    // Success flow (inside try block)
    console.log("[AJAX fetch] Success response received from server:", result);
    
    // Register details in client database (Task 3 try-catch wraps registration logic)
    // This decreases seat locally and handles updates
    const registerResponse = registerUser(eventId, nameVal, emailVal);
    
    alert(`Success: ${result.message}\nTicket Code: HUB-${result.registrationId}`);
    
    closeModal();

  } catch (error) {
    console.error("[AJAX fetch Error] Registration submission failed:", error.message);
    alert(`Registration Error: ${error.message}`);
    document.getElementById('ajax-response-payload').textContent += `\n\n[ERROR TRIGGERED]: ${error.message}`;
  } finally {
    // Restore button
    submitBtn.disabled = false;
    btnText.textContent = "Confirm Registration";
    btnSpinner.classList.add('hidden');
  }
});


// ==========================================================================
// STATISTICS & PORTAL METRICS DISPLAY
// ==========================================================================
function updatePortalStats() {
  document.getElementById('stat-user-regs').textContent = userRegisteredIds.length;
  // Closure query: Call tracker with "get" to render
  document.getElementById('stat-music-regs').textContent = musicRegTracker("get");
}


// ==========================================================================
// INTERACTIVE DEV LAB INSPECTOR VIEW LOGIC (Task 5, 6, 13 Visualisers)
// ==========================================================================

function initDevLabDrawer() {
  const panel = document.querySelector('.dev-lab-panel');
  const toggle = document.getElementById('dev-lab-toggle');
  const chevron = document.getElementById('dev-lab-chevron');
  
  toggle.addEventListener('click', () => {
    panel.classList.toggle('expanded');
    chevron.classList.toggle('rotated');
    console.log(`[Dev Lab Panel] Panel state toggled. Expanded: ${panel.classList.contains('expanded')}`);
  });

  // Set up manual tab switcher
  const tabs = document.querySelectorAll('.tab-btn');
  tabs.forEach(tab => {
    tab.addEventListener('click', (e) => {
      // Deactivate all
      tabs.forEach(t => t.classList.remove('active'));
      document.querySelectorAll('.tab-content').forEach(c => c.classList.remove('active'));
      
      // Activate clicked
      tab.classList.add('active');
      const contentId = tab.getAttribute('data-tab');
      document.getElementById(contentId).classList.add('active');
      
      console.log(`[Dev Lab Tabs] Switched to tab: ${contentId}`);
    });
  });

  // Manual closure increment trigger
  document.getElementById('btn-force-closure-inc').addEventListener('click', () => {
    const newVal = musicRegTracker("increment");
    updateDevLabClosureView();
    updatePortalStats();
    console.log(`[Dev Lab Action] Manually incremented Music registration closure variable. New closure value: ${newVal}`);
  });
}

/**
 * Task 5: Objects & Prototypes visualiser
 */
function updateDevLabPrototypeView(eventObj) {
  const prototypeResult = document.getElementById('obj-prototype-result');
  const entriesResult = document.getElementById('obj-entries-result');

  if (!eventObj) return;

  // Form check code string
  const checkCode = `
// Instantiate:
const event = new CommunityEvent("${eventObj.name}");

// Check constructor relationship:
event instanceof CommunityEvent => ${eventObj instanceof CommunityEvent}

// Verify checkAvailability prototype mapping:
event.checkAvailability === CommunityEvent.prototype.checkAvailability => ${eventObj.checkAvailability === CommunityEvent.prototype.checkAvailability}

// Execute checkAvailability() prototype method:
event.checkAvailability() => ${eventObj.checkAvailability()} (Seats: ${eventObj.seats})
`;
  prototypeResult.textContent = checkCode;

  // Task 5: List object keys and values using Object.entries()
  const entries = Object.entries(eventObj);
  let entriesCode = `// Object.entries(eventObj) Output:\n[\n`;
  entries.forEach(([key, val]) => {
    entriesCode += `  ["${key}", ${typeof val === 'string' ? `"${val}"` : JSON.stringify(val)}],\n`;
  });
  entriesCode += `]`;
  entriesResult.textContent = entriesCode;
}

/**
 * Task 6: Array methods visualer (.filter() music and .map() labels)
 */
function updateDevLabArrayViews() {
  const filterOutput = document.getElementById('array-filter-result');
  const mapOutput = document.getElementById('array-map-result');

  // Task 6: Filter only music events
  const musicEventsOnly = allEvents.filter(e => e.category === "Music");
  
  // Format filter outputs
  let filterStr = `// allEvents.filter(e => e.category === "Music")\n[\n`;
  musicEventsOnly.forEach(item => {
    filterStr += `  {\n    name: "${item.name}",\n    category: "${item.category}",\n    seats: ${item.seats}\n  },\n`;
  });
  filterStr += `]`;
  filterOutput.textContent = filterStr;

  // Task 6: Map to format display labels (e.g. "Workshop on Baking")
  const displayLabels = generateEventLabels(allEvents);
  
  let mapStr = `// allEvents.map(event => event.name + " (" + event.category + ")...")\n[\n`;
  displayLabels.forEach(label => {
    mapStr += `  "${label}",\n`;
  });
  mapStr += `]`;
  mapOutput.textContent = mapStr;
}

/**
 * Closure variables visualer
 */
function updateDevLabClosureView() {
  const val = musicRegTracker("get");
  document.getElementById('closure-counter-val').textContent = val;
}
