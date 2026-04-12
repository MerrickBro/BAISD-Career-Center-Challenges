# ***Northline*** - Technician/Vehicle Assigner/Dispatcher

Well, this is the final exam and *we, **Big MAC***, will be working on this (M-errick A-erial C-onnor)

![Us, Big MAC](src/AvengersHeadAhh.gif)

^ *This* is us

## NOTES

Login Defaults:

- `Username:` `admin`
- `Password:` `pass123`

## Links

- [Doc](https://docs.google.com/document/d/1yK4g0Cl6UbnnbeF6DQxckqqvDWXawCG3C-1L6iyOKBE/edit?usp=sharing)
- [Trello](https://trello.com/invite/b/69a58cbbac56e0012ff98fc4/ATTIa798e375e6a51cb61b9d65b96f3d065d10D52D35/java-final-project)

## Requirements *formatted*

### Authentication & Access

- A login prompt at launch.
- A way for an Admin to reset the password.

### Technician Records

- Employee ID, Name, Status, Pay Rate, Phone Number, Emergency Contact Name, Emergency Contact Number
- CRUD
- Data Must Be Saveable

### Service Vehicles

- Vehicle Name, Fuel Capacity, Assigned Technicians
- CRUD
- Assign Technicians To Vehicles
- Prevent dispatch if no one is assigned

### Persistent Storage

- Technicians And Vehicles Must Save And Load Between Runs
- Data Must Not Be Saved As Easy-To-Read/Edit Plain Text
- Must Include Information On How Data Is Saved & Loaded

### Confirmations & Input Safety

- Confirmations for high-impact operations
  - Removing Technician/Vehicle
  - Resetting Passwords
  - Starting Dispatch Simulation
- The Console Must Handle Bad Input Cleanly
- The Console Should Never Crash Because Of Missing Files Or Bad Input

## Rules of the road

- Countdown Runs From 10 → 0
- Tick Updates Every ~1 Second
- Fuel Decreases Each Tick
- On-Site Work Lasts 30 Seconds
- Unsafe Speed While Far From Completion Triggers An Incident
- Approach Mode Slows Vehicle to 0 Near Completion

### Live Metrics

During A Dispatch The Following Information Should Show On Screen:

- Speed
- Distance Remaining
- Fuel Remaining
- Status

### Outcomes

- Dispatch Complete (Safely Completes)
- Incident Reported (Something Goes Wrong)

## Dispatch Specification

Detailed assessment criteria for the project submission

### Dispatch Overview

Dispatching a vehicle simulates a real job run: the vehicle leaves the shop, travels to a job site, technicians work on-site, and the vehicle returns safely. The simulation must include a countdown, timed output, math-based updates, and clear failure and success conditions.

### Step 1 - Dispatch

Confirm the selected vehicle exists, has at least one assigned technician, and has enough fuel capacity to attempt dispatch. Initialize starting values such as:
Speed = 0,
Progress = 100,000 (distance remaining),
Fuel Remaining = vehicle capacity,
Job Status = In Progress.

### Step 2 - Countdown

Print a countdown from 10 to 0, then start the dispatch loop.

### Step 3 - Outbound

Each tick must:
increase speed by a calculated amount based on remaining fuel (your formula),
decrease progress by speed,
decrease fuel by a burn amount,
print updates (speed/progress/fuel),
and pause briefly (e.g., Thread.sleep(1000)).

**Required checkpoint**: When Progress
reaches 70,000 or less, the vehicle
arrives at the job site.

### Step 4 - On-Site Work

After arriving, run a 30-second timer that displays time remaining (or progress). After 30 seconds, continue to the return trip.

### Step 5 - Return Trip

Continue tick-based updates similar to outbound, but enforce safety constraints as fuel drops. The vehicle must slow down and return safely.

**Incident condition** (failure rule): If Speed exceeds a safe threshold while still far from the shop, dispatch fails. Example:
if Speed > 65 while Progress >= 70,000 -> INCIDENT:
operated unsafely. Dispatch failed.

**Approach mode**: When Progress <= 10,000, reduce speed gradually each tick until it reaches 0 and print approach updates.

## Low-Level Requirements

Data Specification /•/ Validation Rules /•/ Storage Requirements

### Requirements Overview

These pages define the exact data rules Northline expects the Dispatch Console to
follow. These requirements will be used for acceptance testing.

### Technician Data

#### Required Technician Fields

- First Name (required)
- Last Name (required)
- Employee ID (required; should be unique)
- Status (Available / On Job)
- Pay Rate (double; >= 0)
- Phone Number (required; stored consistently; displayed formatted)
- Emergency Contact Name (required)
- Emergency Contact Phone (required; stored consistently; displayed formatted)

#### Technician Field Rules

- No required field may be blank.
- Pay Rate must be numeric and non- negative.
- Status must always be one of the approved values.
- Technician data must remain consistent across saves/loads. Technician Data

### Vehicle Data

#### Required Vehicle Fields

- Vehicle Name (required; should be unique)
- Fuel Capacity (integer; > 0)
- Assigned Technicians (0..* technicians)

#### Vehicle Field Rules

- Vehicle Name cannot be blank.
- Fuel Capacity must be numeric and greater than 0.
- Assigned Technician entries must reference valid Technicians.

### Phone Numbers

#### Display Format

- (XXX) XXX-XXXX

#### Normalization Requirement

- Input may include spaces, dashes, or parentheses.
- System must normalize and store phone values consistently, and always output in the display format above.
- Stripping non-digits is allowed.

### Input Safety

#### Menu & Input Handling

- Invalid menu selections must not crash the program.
- Non-numeric input where a number is required must be handled gracefully (clear message + retry).
- Missing records (ID not found) must show a clear message and return the user safely to the prior menu.

#### Confirmation Requirements

A confirmation must appear before:

- Removing a technician
- Removing a vehicle
- Resetting the admin password
- Starting a dispatch simulation

(Y/N confirmation is acceptable.)

### Storage

#### What Northline Needs

- Technicians and vehicles must persist between program runs.
- The storage format must NOT be easily human-readable/editable plain text.

#### Storage Acceptance Criteria

- On restart, previously saved technicians and vehicles load correctly.
- Technician IDs do not reset or change after loading.
- Assigned technicians remain correctly linked to vehicles after loading.
- If a storage file is missing/corrupted, the program must fail gracefully (message + safe recovery path).

#### Documentation Requirement

Include a short explanation of the storage approach in the documentation deliverable

### Dispatch Readiness

Dispatch may only begin if:

- The selected vehicle exists
- The vehicle has at least one assigned technician
- Fuel Capacity / Fuel Remaining is sufficient to start the run (your logic, but must be checked)
- All required records involved in the dispatch are valid

If a check fails, the system must explain
why and return to the Dispatch menu.

## User Manual Specification

Northline requires a short user manual that a new dispatcher could use to operate the system without assistance. This manual will be reviewed as part of acceptance.

### Format

You’re allowed to design your user manual however you see fit. Your manual must be written in a professional tone. You are required to include screenshots throughout.

### Overview

- What the dispatch console is for
- What problems it solves for Northline

### Setup Requirements

- How to start your program
- Any required files/folders
- Where data is stored on the system
- First-time startup expectations

### Login & Access

- How the login system works
- How admin password reset works

### Main Menu

- Short explanation of each option
- What the user should expect after selecting an option.

### Technician Management

- How to CRUD technicians
- Explain phone number expectations

### Vehicle Management

- How to CRUD vehicles
- How to assign technicians
- Dispatch readiness requirements

### Dispatch Simulation

- What the dispatch simulation represents
- Explain all phases at a high level
- Define expected outcomes
- Explain metrics shown during the run

### Data Saving & Loading

- When data is saved
- Where data is stored

### Troubleshooting

- What to do when things go wrong
- How to fix common issues

## Optional Enhancements

Northline is satisfied with the v1 console deliverable, but is open to additional features that could be considered for a future version. The following enhancements are optional and may earn extra credit if implemented cleanly and reliably.

### GUI Option

**Goal**: Replace the console menus with a graphical interface.

#### Minimum GUI expectations

- Login screen + main navigation
- Technician and Vehicle management screens
- Dispatch simulation view (live updates)

#### GUI Notes

- Must remain stable and intuitive (no dead ends / confusing flow).

### Database Storage

**Goal**: Persist data using a database rather than a local file.

#### Minimum Database expectations

- Technicians and Vehicles stored in database tables
- All CRUD actions update the database
- Data loads correctly on startup

#### Database Notes

- SQLite / MySQL / PostgreSQL are all acceptable (choose one).

### Expanded Incident System

**Goal**: Add more realistic failure conditions beyond a single speed threshold.

#### Minimum Incident expectations

- Clear messaging explaining why the dispatch failed
- System returns safely to menu after outcome

#### Incident Examples

- Out of fuel
- Over-speed incident
- Critical warning phase before failure
- Random job complications (flat tire, road closure, etc.)
- Multiple severity levels (Warning → Critical → Incident)

## That's all for the *README*

d2tsdiBkdnZsanFwaHF3IGx2IGpybHFqIHdyIE5MT08gcGggZXV4ayBscCB6dWx3bHFqIGxxIHZoZnVodyBmcmdoIHZoaCBsaSBicnggZmRxIGdoZnJnaCB3a2x2fiBkcWcgYnJ4b28gamh3IGQgdWh6ZHVnfn5+
