🅿️ Parking Lot – LLD + Concurrency (SDE-3 Level)
⏱ Time

90 minutes

🎯 Objective

Design and implement a thread-safe Parking Lot system that supports concurrent parking and unparking operations while ensuring data consistency and no double-allocation of slots.

📌 Functional Requirements (Core)
1. Parking Lot Structure

- Parking lot has multiple floors

- Each floor has multiple parking slots

- Each slot has a type:

  - BIKE_SLOT

   - CAR_SLOT

   - TRUCK_SLOT

2. Vehicle Types

 - BIKE

 - CAR

- TRUCK

Each vehicle:

- Registration number

- Vehicle type

3. Parking Rules

- A vehicle can be parked only in a compatible slot

- Allocate:
  - Lowest floor

  - Lowest numbered available slot

- If no slot is available → return failure

4. Ticketing

- On successful parking:
   - Generate Parking Ticket:
      - ticketId
      - vehicle details 
      - floor number 
      - slot number
      - entry timestamp

5. Unparking Rules

- Vehicle exits using ticketId

- Slot becomes available

- Generate Receipt:
   - ticketId 
   - entry time 
   - exit time 
   - total fee

6. Pricing Rules
   
- Vehicle	Rate (per hour)
   - BIKE	₹10
   - CAR	₹20
   - TRUCK	₹30

- Partial hour → full hour

🔒 Concurrency Requirements (IMPORTANT)
What is Expected (Must Have)

- The system must correctly handle multiple threads performing:

   - parkVehicle()
   - unparkVehicle(ticketId)

- Guarantees required:
   - No two vehicles get the same slot
   - No lost updates on slot availability
   - No double-unparking using same ticket

