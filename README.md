# Staff Spring Training

## Day 1: Event ticket booking (moderate)

Topic: dependency injection, layering, entity exposure, validation, Optional handling, money types, transactions.

### Feature
- `POST /events/{eventId}/bookings` books one seat for a customer email.
- `DELETE /bookings/{bookingId}` cancels a booking and gives the seat back. **Not written yet.**
- Errors: 404 when the event is missing, 409 when sold out, 400 when the request is invalid.
- Ticket prices are in INR, shown with 2 decimal places.

Stack: Java 21, Spring Boot 3.x, Spring Web, Spring Data JPA, Bean Validation.

### Your task
1. Explain the flow in 5 bullets max: request to database, where the transaction starts and ends, what gets saved.
2. Review it like a PR. For each issue: severity (blocker, major, nit), file and line, what fails at runtime and why, and a one-line fix.
3. Fix the issues you found. Add a `@RestControllerAdvice` so the 404, 409, and 400 cases are returned.
4. Implement `cancelBooking`: `DELETE /bookings/{bookingId}` returns 404 if the booking doesn't exist, 409 if already cancelled, 204 on success, and the seat goes back to the event.
5. Write two tests: sold-out returns 409; cancelling restores a seat.
6. Send 2 or 3 questions before you start coding.

Time budget: about 2 hours. Make the smallest correct change for each issue, and explain each change in the PR description. Don't rewrite the whole module.
