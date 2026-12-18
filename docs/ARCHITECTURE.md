# Architecture notes

Browser requests are routed to annotated Servlets. Servlets validate request data and call DAO methods. DAO classes own SQL and map ResultSets into JavaBeans. JSPs render request/session attributes using JSTL. AuthFilter protects `/customer/*` and `/admin/*`; it also checks the session role for the requested area.

Booking transaction:
1. Open JDBC connection and disable auto-commit.
2. Lock the bike row with `SELECT ... FOR UPDATE`.
3. Verify the bike's global availability state.
4. Query active pending/confirmed reservations for date overlap.
5. Calculate inclusive duration × trusted database daily rate.
6. Insert PENDING booking and commit. Any SQL error rolls back.

The bike row lock serializes booking attempts for the same bike so two concurrent transactions cannot both pass the overlap check.

Startup listener: `BootstrapListener` checks for the demo admin and inserts it with a BCrypt hash when missing. Database configuration must be valid at startup for this bootstrap to succeed.
